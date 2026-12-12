
pipeline {

    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Starting source code checkout'
            }
        }
stage('Build Information') {
    steps {
        echo "Job Name: ${env.JOB_NAME}"
        echo "Build Number: ${env.BUILD_NUMBER}"
        echo "Workspace: ${env.WORKSPACE}"

        bat 'echo Build number from Windows: %BUILD_NUMBER%'
        bat 'echo Job name from Windows: %JOB_NAME%'
    }
}

        stage('Build') {
            steps {
                echo 'Building Java application using Maven'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Test stage completed'
		bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Java application packaged successfully'
		bat 'mvn package'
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
        echo 'SUCCESS: All pipeline stages completed.'
    }

    failure {
        echo 'FAILURE: Please investigate the error.'
    }

    unstable {
        echo 'UNSTABLE: Check the test results.'
    }

    aborted {
        echo 'ABORTED: Pipeline was stopped.'
    }

        always {
            echo 'Pipeline execution finished.'
		junit 'target/surefire-reports/*.xml'
        }
    }
}
