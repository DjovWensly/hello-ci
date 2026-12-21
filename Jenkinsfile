// Bonus : la même chaîne CI sous forme de pipeline déclaratif.
// Les noms 'JDK21' et 'Maven3' doivent correspondre EXACTEMENT aux noms
// déclarés dans « Administrer Jenkins > Outils » (Configuration globale des outils).
pipeline {
    agent any

    tools {
        jdk   'JDK21'
        maven 'Maven3'
    }

    // Poll SCM : Jenkins regarde le dépôt toutes les 2 minutes environ
    triggers {
        pollSCM('H/2 * * * *')
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                echo "Branche : ${env.GIT_BRANCH} - Commit : ${env.GIT_COMMIT}"
            }
        }
        stage('Compilation') {
            steps {
                sh 'mvn -B clean compile'          // sous Windows : bat 'mvn -B clean compile'
            }
        }
        stage('Tests') {
            steps {
                sh 'mvn -B test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Package') {
            steps {
                sh 'mvn -B -DskipTests package'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }

    post {
        success { echo 'Build OK : feedback positif pour l equipe.' }
        failure { echo 'Build en echec : lire la console et le rapport de tests.' }
    }
}
