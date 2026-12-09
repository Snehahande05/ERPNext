pipeline {
    agent any

    tools {
        maven 'Maven 3'
        jdk 'JDK 21'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Compile') {
            steps {
                sh 'mvn clean compile test-compile'
            }
        }

        stage('Execute Selenium Tests') {
            steps {
                sh 'mvn test'
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'test-output/**, logs/**, screenshots/**', allowEmptyArchive: true
            junit allowEmptyResults: false, testResults: 'target/surefire-reports/TEST-*.xml'
        }
        success {
            echo 'ERPNext STQA Selenium Suite completed without failures.'
        }
        failure {
            echo 'ERPNext STQA Selenium Suite encountered test failures. Check ExtentReport.html and screenshots/.'
        }
    }
}
