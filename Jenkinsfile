pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
        disableConcurrentBuilds()
        timestamps()
    }

    environment {
        MAVEN_OPTS = '-Xmx384m'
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
    }

    post {
        success {
            echo 'Pipeline CI completed successfully!'
        }
        failure {
            echo 'Pipeline CI failed!'
        }
        always {
            echo 'Pipeline execution finished.'
        }
    }
}
