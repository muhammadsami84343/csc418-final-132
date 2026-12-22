pipeline {
    agent any

    triggers { pollSCM('H/2 * * * *') }

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    environment {
        REG_NO = 'FA23-BSE-132'
        APP    = 'shopcalc-132'
        PORT   = '8132'
    }

    stages {
        stage('Build') {
            steps { sh 'mvn -B clean compile' }
        }
        stage('Test') {
            steps { sh 'mvn -B test' }
            post { always { junit 'target/surefire-reports/*.xml' } }
        }
        stage('Package') {
            steps {
                sh 'mvn -B package -DskipTests'
                archiveArtifacts artifacts: 'target/shopcalc.jar', fingerprint: true
            }
        }
        stage('Docker Image') {
            steps { sh 'docker build -t $APP:$BUILD_NUMBER .' }
        }
        stage('Approval') {
            options { timeout(time: 10, unit: 'MINUTES') }
            steps { input message: "Deploy build #${BUILD_NUMBER} on port ${PORT}?", ok: 'Deploy' }
        }
        stage('Deploy') {
            steps {
                sh '''
                    docker rm -f $APP 2>/dev/null || true
                    docker run -d --name $APP --restart unless-stopped \
                        -e REG_NO=$REG_NO -p $PORT:8080 $APP:$BUILD_NUMBER
                '''
            }
        }
        stage('Smoke Test') {
            steps {
                sh '''
                    for i in $(seq 1 15); do
                        curl -fs http://localhost:$PORT/health && break
                        sleep 2
                    done
                    test "$(curl -fs "http://localhost:$PORT/score?x=5")" = "42"
                    test "$(curl -fs "http://localhost:$PORT/score?x=10")" = "82"
                    echo "score(5)=42 and score(10)=82 verified"
                '''
            }
        }
    }

    post {
        success { echo "SUCCESS: ${APP} build #${BUILD_NUMBER} is live on port ${PORT}" }
        failure { echo "FAILURE: build #${BUILD_NUMBER} failed - see the first red stage" }
        cleanup { sh 'docker image prune -af' }
    }
}
