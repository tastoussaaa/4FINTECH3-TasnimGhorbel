pipeline {
    agent any

    triggers {
        githubPush()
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
        FRONTEND_IMAGE = 'tastoussaaa/tasnimghorbel-4fintech3-frontend'
        IMAGE_TAG = "build-${BUILD_NUMBER}"
        FRONTEND_TAG = "build-${BUILD_NUMBER}"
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
                archiveArtifacts artifacts: 'backend/target/*.jar,backend/target/site/jacoco/**',
                                 fingerprint: true
            }
        }

        stage('Docker Build Backend') {
            steps {
                sh '''
                    docker build -t "$DOCKER_IMAGE:$IMAGE_TAG" ./backend
                '''
            }
        }

        stage('Docker Build Frontend') {
            steps {
                sh '''
                    docker build -t "$FRONTEND_IMAGE:$FRONTEND_TAG" ./frontend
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
                        docker push "$FRONTEND_IMAGE:$FRONTEND_TAG"

                        docker logout
                    '''
                }
            }
        }

        stage('Deploy Full Stack') {
            steps {
                withCredentials([
                    string(credentialsId: 'mysql-password',
                           variable: 'DB_PASSWORD')
                ]) {
                    sh '''
                        docker compose config --quiet
                        docker compose up -d --pull never
                        docker compose restart frontend
                        docker compose ps
                    '''
                }
            }
        }

        stage('Backend Smoke Test') {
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

        stage('Frontend Smoke Test') {
            steps {
                sh '''
                    curl --fail --silent --show-error \
                         --retry 15 \
                         --retry-delay 5 \
                         --retry-all-errors \
                         --max-time 10 \
                         http://127.0.0.1:4200/ \
                         -o /dev/null

                    curl --fail --silent --show-error \
                         --retry 15 \
                         --retry-delay 5 \
                         --retry-all-errors \
                         --max-time 10 \
                         http://127.0.0.1:4200/api/entreprise/all

                    echo
                    echo "Frontend Smoke Test successful!"
                '''
            }
        }
    }

    post {
        success {
            echo 'Pipeline Full Stack CI/CD completed successfully!'
        }
        failure {
            echo 'Pipeline Full Stack CI/CD failed!'
        }
        always {
            echo 'Pipeline execution finished.'
            script {
                try {
                    emailext(
                        to: '$DEFAULT_RECIPIENTS',
                        subject: "Full Stack CI/CD - ${env.JOB_NAME} #${env.BUILD_NUMBER} - ${currentBuild.currentResult}",
                        mimeType: 'text/html',
                        body: """
                        <h2>Jenkins Full Stack CI/CD Notification</h2>
                        <p><b>Project:</b> ${env.JOB_NAME}</p>
                        <p><b>Build:</b> #${env.BUILD_NUMBER}</p>
                        <p><b>Status:</b> ${currentBuild.currentResult}</p>
                        <p><b>Duration:</b> ${currentBuild.durationString}</p>
                        <p><b>Backend image tag:</b> ${env.IMAGE_TAG}</p>
                        <p><b>Frontend image tag:</b> ${env.FRONTEND_TAG}</p>
                        <p><a href="${env.BUILD_URL}">View Jenkins Build</a></p>
                        <p><a href="http://192.168.33.11:4200/">Open Full Stack Application</a></p>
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
