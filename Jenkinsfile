pipeline {
    agent any

    environment {
        // Replace 'your-dockerhub-username' with your actual Docker Hub ID
        DOCKER_IMAGE = "your-dockerhub-username/interest-calculator"
        // Must match the Credential ID you create in Jenkins
        DOCKER_CREDENTIALS_ID = "dockerhub-credentials"
    }

    stages {
        stage('1. Pull from GitHub') {
            steps {
                // Checks out the code from the GitHub repo configured in the Jenkins job
                checkout scm
            }
        }

        stage('2. Maven Build & JUnit Test') {
            steps {
                // Compiles code, runs JUnit tests, and creates target/interest-calculator-1.0-SNAPSHOT.jar
                bat 'mvn clean package'
            }
            post {
                always {
                    // Publishes test results to the Jenkins build dashboard
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('3. Build Docker Image') {
            steps {
                // Builds the Docker image using your root Dockerfile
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
                    // Logs into Docker Hub, pushes both tags, and logs out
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
            // Removes local build images from your PC to save disk space
            bat "docker rmi %DOCKER_IMAGE%:%BUILD_NUMBER% %DOCKER_IMAGE%:latest || exit /b 0"
        }
    }
}
