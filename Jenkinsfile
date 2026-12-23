pipeline {
    agent any

    // Maven installation configured in: Manage Jenkins > Tools > Maven installations (name: "Maven")
    tools {
        maven 'Maven'
    }

    options {
        // We clone in our own "Checkout" stage, so skip Jenkins' automatic checkout
        skipDefaultCheckout(true)
    }

    stages {
        stage('Checkout') {
            steps {
                // Clone/pull the repository configured in the job ("Pipeline script from SCM")
                checkout scm
            }
        }

        stage('Build') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn -B clean compile'
                    } else {
                        bat 'mvn -B clean compile'
                    }
                }
            }
        }

        stage('Test') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn -B test'
                    } else {
                        bat 'mvn -B test'
                    }
                }
            }
            post {
                always {
                    // Publish JUnit results so Jenkins shows the "Test Result" page and trend
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
    }

    post {
        success {
            echo 'Pipeline finished successfully: all tests passed.'
        }
        failure {
            echo 'Pipeline failed: check the console output and test results.'
        }
    }
}
