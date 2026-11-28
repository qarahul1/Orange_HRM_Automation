pipeline {
    agent any

    tools {
        maven 'Maven-3.8'
        jdk 'JDK-17'
    }

    options {
        buildDiscarder(logRotator(numToKeepStr: '10'))
        timeout(time: 30, unit: 'MINUTES')
    }

    stages {

        stage('Checkout Code') {
            steps {
                git(
                    branch: 'master',
                    url: 'https://github.com/qarahul1/Orange_HRM_Automation.git'
                )
            }
        }

        stage('Verify Environment') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('Clean Project') {
            steps {
                bat 'mvn clean'
            }
        }

        stage('Run Automation Tests') {
            steps {
                bat 'mvn test'
            }
        }
    }

    post {

        always {

            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'

            publishHTML(target: [
                allowMissing: true,
                alwaysLinkToLastBuild: true,
                keepAll: true,
                reportDir: 'reports',
                reportFiles: 'ExtentReport.html',
                reportName: 'OrangeHRM Extent Report'
            ])

            archiveArtifacts artifacts: 'reports/**/*.*',
                             fingerprint: true,
                             allowEmptyArchive: true
        }

        success {
            echo 'SUCCESS: Automation Execution Completed Successfully.'
        }

        failure {
            echo 'FAILURE: Check Console Logs and Extent Report.'
        }
    }
}