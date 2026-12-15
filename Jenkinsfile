pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    environment {
        // REPLACE 'your-dockerhub-username' with your actual Docker Hub username
        DOCKER_IMAGE = "your-dockerhub-username/interest-calculator"
        DOCKER_CREDENTIALS_ID = "dockerhub-credentials"
    }

    stages {
        stage('1. Pull from GitHub') {
            steps {
                checkout scm
            }
        }

        stage('2. Maven Build & JUnit Test') {
            steps {
                bat 'mvn clean package'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('3. Build Docker Image') {
            steps {
                bat "docker build -t %DOCKER_IMAGE%:%BUILD_NUMBER% -t %DOCKER_IMAGE%:latest ."
            }
        }

        stage('4. Push Image to Docker Hub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: "${DOCKER_CREDENTIALS_ID}",
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    bat "echo %DOCKER_PASS% | docker login -u %DOCKER_USER% --password-stdin"
                    bat "docker push %DOCKER_IMAGE%:%BUILD_NUMBER%"
                    bat "docker push %DOCKER_IMAGE%:latest"
                    bat "docker logout"
                }
            }
        }
    }

    post {
        always {
            bat "docker rmi %DOCKER_IMAGE%:%BUILD_NUMBER% %DOCKER_IMAGE%:latest || exit /b 0"
        }
    }
}


