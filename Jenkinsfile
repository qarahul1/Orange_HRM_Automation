pipeline {
    agent any

    tools {
        // Yeh naam wahi hone chahiye jo tumne Jenkins ke Global Tools mein diye the
        maven 'Maven-3.8'
        jdk 'JDK-17'
    }

    options {
        // Sirf last 10 builds ki history rakho taaki disk na bhare
        buildDiscarder(logRotator(numToKeepStr: '10'))
        // Agar pipeline 30 min se zyada chale toh timeout
        timeout(time: 30, unit: 'MINUTES')
    }

    stages {
        stage('Checkout Code') {
            steps {
                // GitHub se latest code pull karo
                checkout scm
            }
        }

        stage('Run Automation Tests') {
            steps {
                // Headless mode mein test run karo
                // Ensure karo config.properties mein headless=true ho
                bat 'mvn clean test'
            }
        }
    }

    post {
        always {
            // ✅ Extent Report ko Jenkins par publish karo
            publishHTML(target: [
                allowMissing: false,
                alwaysLinkToLastBuild: true,
                keepAll: true,
                reportDir: 'reports',
                reportFiles: 'ExtentReport_*.html',
                reportName: 'OrangeHRM Extent Report'
            ])
        }

        success {
            echo '✅ Pipeline succeeded! Report Jenkins dashboard par available hai.'
        }

        failure {
            echo '❌ Pipeline failed. Logs aur report check karo.'
        }
    }
}