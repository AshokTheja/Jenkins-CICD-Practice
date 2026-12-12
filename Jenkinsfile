
pipeline {

    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Starting source code checkout'
            }
        }

        stage('Build') {
            steps {
                echo 'Building Java application using Maven'
                bat 'mvn clean package'
            }
        }

        stage('Test') {
            steps {
                echo 'Test stage completed'
            }
        }

        stage('Package') {
            steps {
                echo 'Java application packaged successfully'
            }
        }

	stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar',
                                 fingerprint: true
            }
        }

    }

    post {
        success {
            echo 'PIPELINE COMPLETED SUCCESSFULLY!'
        }

        failure {
            echo 'PIPELINE FAILED!'
        }

        always {
            echo 'Pipeline execution finished.'
        }
    }
}
