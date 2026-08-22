pipeline {
    agent any

    // These names must match the tools you configure under
    // Manage Jenkins > Tools (Global Tool Configuration)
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

        stage('Checkout') {
            steps {
                echo "Cloning ${APP_NAME} repository..."
                // If this Jenkinsfile is loaded via "Pipeline script from SCM",
                // Jenkins already checks the repo out automatically, so this
                // explicit step is only needed for a plain "Pipeline script" job.
                git branch: 'main', url: 'https://github.com/<your-username>/travel-website.git'
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling the project...'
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
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging the WAR file...'
                sh 'mvn package -DskipTests'
            }
        }

        stage('Archive Artifact') {
            steps {
                archiveArtifacts artifacts: 'target/*.war', fingerprint: true
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploy stage placeholder.'
                echo 'Example: copy the WAR into a running Tomcat server, or'
                echo 'push it to a container registry / Kubernetes cluster.'
                // sh 'cp target/*.war /opt/tomcat/webapps/travel-website.war'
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
