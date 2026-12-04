pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo 'Compilando el código fuente...'
                sh 'mkdir -p build'
                sh 'javac -d build src/HelloWorld.java'
                sh 'jar cfe build/app.jar HelloWorld -C build HelloWorld.class'
            }
        }

        stage('Test') {
            steps {
                echo 'Ejecutando pruebas unitarias...'
                sh 'javac -cp build -d build test/HelloWorldTest.java'
                sh 'java -cp build HelloWorldTest'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Desplegando en entorno de prueba...'
                sh 'mkdir -p $JENKINS_HOME/deploy-test'
                sh 'cp build/app.jar $JENKINS_HOME/deploy-test/app.jar'
                sh 'java -jar $JENKINS_HOME/deploy-test/app.jar'
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'build/app.jar'
            echo 'Pipeline finalizado con éxito'
        }
        failure {
            echo 'El pipeline falló'
        }
    }
}