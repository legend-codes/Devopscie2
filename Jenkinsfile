
pipeline {

    agent any

    options {
        skipDefaultCheckout(true)
    }

    tools {
        jdk 'JDK 25'
        maven 'Maven-3'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Java application...'
                bat 'mvn clean compile'
            }
        }

        stage('Unit Tests') {
            steps {
                echo 'Running JUnit tests...'
                bat 'mvn test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Performing SonarQube analysis...'

                withSonarQubeEnv(
                    installationName: 'SonarQube-Local',
                    credentialsId: 'devopscie2-sonar-token'
                ) {
                    bat '''
                        @echo off

                        if not defined SONAR_AUTH_TOKEN (
                            echo ERROR: SonarQube token is missing.
                            exit /b 1
                        )

                        call mvn sonar:sonar -Dsonar.token=%SONAR_AUTH_TOKEN% -Dsonar.scanner.skipJreProvisioning=true
                    '''
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging Java application...'
                bat 'mvn package'
            }
        }
    }

    post {

        success {
            echo 'Build and SonarQube analysis completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Check Console Output.'
        }

        always {
            junit testResults: 'target/surefire-reports/*.xml',
                allowEmptyResults: true

            archiveArtifacts artifacts: 'target/*.jar',
                allowEmptyArchive: true
        }
    }
}
