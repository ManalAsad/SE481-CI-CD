// Tool names and credential IDs below must match what is configured on the Jenkins server:
//   JDK 21, Maven 3.9, github-token, gmail-smtp (email), dockerhub (Docker Hub token from Maria - added tomorrow)
pipeline {
    agent any

    tools {
        jdk   'JDK 21'
        maven 'Maven 3.9'
    }

    triggers {
        githubPush()
        pollSCM('H/5 * * * *')
    }

    environment {
        IMAGE = 'mgrassa00/se481-ci-cd'
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '20'))
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build') {
            steps { sh 'mvn -B clean compile' }
        }
        stage('Test') {
            steps { sh 'mvn -B test' }
            post {
                always { junit 'target/surefire-reports/*.xml' }
            }
        }
        stage('Package') {
            steps {
                sh 'mvn -B -DskipTests package'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
        stage('Docker Build') {
            when { expression { fileExists('Dockerfile') } }
            steps { sh 'docker build -t $IMAGE:$BUILD_NUMBER -t $IMAGE:latest .' }
        }
        stage('Docker Push') {
            when { expression { fileExists('Dockerfile') } }
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub',
                                 usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh '''
                        echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin
                        docker push $IMAGE:$BUILD_NUMBER
                        docker push $IMAGE:latest
                        docker logout
                    '''
                }
            }
        }
    }

    post {
        always {
            emailext(
                to: '$DEFAULT_RECIPIENTS',
                subject: "[Jenkins] ${env.JOB_NAME} - Build #${env.BUILD_NUMBER} - ${currentBuild.currentResult}",
                mimeType: 'text/html',
                body: """<h2>${env.JOB_NAME} build #${env.BUILD_NUMBER}: ${currentBuild.currentResult}</h2>
<p><b>JUnit:</b> \${TEST_COUNTS,var="pass"} passed, \${TEST_COUNTS,var="fail"} failed, \${TEST_COUNTS,var="total"} total</p>
<p><b>Changes:</b><br/>\${CHANGES, format="%a: %m<br/>"}</p>
<p><b>Failed tests:</b><br/><pre>\${FAILED_TESTS}</pre></p>
<p>Docker image (pushed only on SUCCESS): ${env.IMAGE}:latest</p>
<p>Console: <a href="${env.BUILD_URL}console">${env.BUILD_URL}console</a></p>"""
            )
        }
    }
}
