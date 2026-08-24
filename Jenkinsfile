pipeline {

    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }

    environment {
        TOMCAT_SERVER = 'ubuntu@<172.31.18.92'
        TOMCAT_WEBAPPS = '/opt/tomcat/webapps'
        APP_NAME = 'travel-website'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Travel Website...'
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running tests...'
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Creating WAR file...'
                sh 'mvn package -DskipTests'
            }
        }

        stage('Deploy') {
            steps {

                sshagent(credentials: ['tomcat-ssh-key']) {

                    sh '''
                        scp -o StrictHostKeyChecking=no \
                        target/${APP_NAME}.war \
                        ${TOMCAT_SERVER}:/tmp/${APP_NAME}.war

                        ssh -o StrictHostKeyChecking=no \
                        ${TOMCAT_SERVER} \
                        "sudo cp /tmp/${APP_NAME}.war ${TOMCAT_WEBAPPS}/"
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Travel Website deployed successfully!'
        }

        failure {
            echo 'Travel Website deployment failed!'
        }
    }
}
