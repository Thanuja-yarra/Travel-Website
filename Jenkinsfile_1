pipeline {
    agent any

    // These names must match the tools you configure under
    // Manage Jenkins > Tools (Global Tool Configuration)
    tools {
        maven 'Maven3'
        jdk 'JDK17'
    }

    environment {
        APP_NAME       = 'travel-website'
        TOMCAT_SERVER  = 'ubuntu@172.31.18.43'
        TOMCAT_WEBAPPS = '/opt/tomcat/webapps'
        TOMCAT_SERVICE = 'tomcat10'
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
                git branch: 'main', url: 'https://github.com/Thanuja-yarra/Travel-Website.git'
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
                echo "Deploying ${APP_NAME} to ${TOMCAT_SERVER}..."
                // Uses the SSH private key stored in Jenkins under
                // Manage Jenkins > Credentials, with ID 'tomcat-ssh-key'.
                sshagent(credentials: ['tomcat-ssh-key']) {
                    sh """
                        scp -o StrictHostKeyChecking=no target/*.war ${TOMCAT_SERVER}:/tmp/${APP_NAME}.war
                        ssh -o StrictHostKeyChecking=no ${TOMCAT_SERVER} '
                            sudo cp /tmp/${APP_NAME}.war ${TOMCAT_WEBAPPS}/${APP_NAME}.war &&
                            sudo systemctl restart ${TOMCAT_SERVICE}
                        '
                    """
                }
            }
        }
    }

    post {
        success {
            echo "✅ ${APP_NAME} pipeline completed successfully! Visit http://172.31.18.43:8080/${APP_NAME}/"
        }
        failure {
            echo "❌ ${APP_NAME} pipeline failed. Check the console log above."
        }
        always {
            cleanWs()
        }
    }
}
