pipeline {
    agent any

    triggers {
        pollSCM("H/5 * * * *")
    }

    options {
        skipDefaultCheckout(true)
        disableConcurrentBuilds()
        timestamps()
    }

    environment {
        MAVEN_OPTS = '-Xmx384m'
        DOCKER_IMAGE = 'tastoussaaa/tasnimghorbel-4fintech3-gestionprojets'
        IMAGE_TAG = "build-${BUILD_NUMBER}"
    }

    stages {
        stage('Checkout SCM') {
            steps {
                checkout scm
                sh 'chmod +x backend/mvnw'
            }
        }

        stage('Clean') {
            steps {
                dir('backend') {
                    sh './mvnw clean'
                }
            }
        }

        stage('Compile') {
            steps {
                dir('backend') {
                    sh './mvnw compile'
                }
            }
        }

        stage('Test') {
            steps {
                withCredentials([
                    string(credentialsId: 'mysql-password',
                           variable: 'DB_PASSWORD')
                ]) {
                    dir('backend') {
                        sh './mvnw test'
                    }
                }
            }
            post {
                always {
                    junit 'backend/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    dir('backend') {
                        sh '''
                            ./mvnw org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                            -Dsonar.projectKey=4FINTECH3-TasnimGhorbel \
                            -Dsonar.projectName=4FINTECH3-TasnimGhorbel
                        '''
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 10, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                dir('backend') {
                    sh './mvnw package -DskipTests'
                }
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'backend/target/*.jar',
                                 fingerprint: true
            }
        }

        stage('Docker Build') {
            steps {
                sh '''
                    docker build -t "$DOCKER_IMAGE:$IMAGE_TAG" ./backend
                '''
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_TOKEN'
                    )
                ]) {
                    sh '''
                        set +x
                        export DOCKER_CONFIG="$(mktemp -d)"
                        trap 'rm -rf "$DOCKER_CONFIG"' EXIT
                        printf '%s' "$DOCKER_TOKEN" | \
                            docker login -u "$DOCKER_USER" --password-stdin

                        docker push "$DOCKER_IMAGE:$IMAGE_TAG"
                        docker logout
                    '''
                }
            }
        }

        stage('Deploy') {
            steps {
                withCredentials([
                    string(credentialsId: 'mysql-password',
                           variable: 'DB_PASSWORD')
                ]) {
                    sh '''
                        docker compose config --quiet
                        docker compose up -d --pull never
                    '''
                }
            }
        }

        stage('Smoke Test') {
            steps {
                sh '''
                    curl --fail --silent --show-error \
                         --retry 15 \
                         --retry-delay 5 \
                         --retry-connrefused --retry-all-errors \
                         --max-time 10 \
                         http://127.0.0.1:8080/entreprise/all
                    echo
                '''
            }
        }
    }


    post {
        success {
            echo 'Pipeline CI/CD completed successfully!'
        }
        failure {
            echo 'Pipeline CI/CD failed!'
        }
        always {
            echo 'Pipeline execution finished.'
            script {
                try {
                    emailext(
                        to: '$DEFAULT_RECIPIENTS',
                        subject: "CI/CD - ${env.JOB_NAME} #${env.BUILD_NUMBER} - ${currentBuild.currentResult}",
                        mimeType: 'text/html',
                        body: """
                        <h2>Jenkins CI/CD Notification</h2>
                        <p><b>Project:</b> ${env.JOB_NAME}</p>
                        <p><b>Build:</b> #${env.BUILD_NUMBER}</p>
                        <p><b>Status:</b> ${currentBuild.currentResult}</p>
                        <p><b>Duration:</b> ${currentBuild.durationString}</p>
                        <p><a href="${env.BUILD_URL}">View Jenkins Build</a></p>
                        <hr>
                        <p>Automated DevOps notification</p>
                        <p>Tasnim Ghorbel - 4FINTECH3</p>
                        """
                    )
                } catch (Exception e) {
                    echo "Email notification error: ${e.message}"
                }
            }
        }
    }
}
