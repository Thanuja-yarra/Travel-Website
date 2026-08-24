pipeline {
    agent any

    tools {
        maven 'Maven3'
        jdk 'JDK17'
    }

    environment {
        APP_NAME = 'travel-website'
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {

        stage('Build') {
            steps {
                echo "Building ${APP_NAME}..."
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running unit tests...'
                sh 'mvn test'
            }
            post {
                always {
                    junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging WAR file...'
                sh 'mvn package -DskipTests'
            }
        }

        stage('Verify WAR') {
            steps {
                sh 'ls -lh target/'
                sh 'jar -tf target/*.war | head -50'
            }
        }

        stage('Archive Artifact') {
            steps {
                archiveArtifacts artifacts: 'target/*.war', fingerprint: true
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploy stage will be configured after successful build.'
            }
        }
    }

    post {
        success {
            echo "✅ ${APP_NAME} pipeline completed successfully!"
        }

        failure {
            echo "❌ ${APP_NAME} pipeline failed. Check the console log above."
        }

        always {
            cleanWs()
        }
    }
}
