pipeline {

    agent {
        label 'windows-docker'
    }

    tools {
        jdk 'JDK25'
        maven 'Maven'
    }

    options {
        skipDefaultCheckout(true)
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Fetching source code from GitHub'
                checkout scm
            }
        }

        stage('Verify Tools') {
            steps {
                echo 'Checking Java, Maven and Docker'
                bat 'java -version'
                bat 'mvn -version'
                bat 'docker --version'
            }
        }

        stage('Compile') {
            steps {
                echo 'Compiling Currency Converter'
                bat 'mvn clean compile'
            }
        }

        stage('Unit Testing') {
            steps {
                echo 'Executing JUnit test cases'
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Generating executable JAR'
                bat 'mvn package -DskipTests'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Performing code quality analysis'

                withSonarQubeEnv('SonarQube') {
                    bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=Currency-Converter-DevOps'
                }
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building Docker image'
                bat 'docker info'
                bat 'docker build -t currency-converter:latest .'
            }
        }

        stage('Verify Docker Image') {
            steps {
                echo 'Verifying Docker image'
                bat 'docker image inspect currency-converter:latest --format "{{.Id}}"'
            }
        }
    }

    post {

        always {
            echo 'Publishing JUnit test reports'

            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'
        }

        success {
            archiveArtifacts artifacts: 'target/*.jar',
                             fingerprint: true

            echo '==================================='
            echo 'CI PIPELINE COMPLETED SUCCESSFULLY!'
            echo '==================================='
        }

        failure {
            echo '==================================='
            echo 'PIPELINE FAILED!'
            echo 'Check Jenkins Console Output'
            echo '==================================='
        }
    }
}
