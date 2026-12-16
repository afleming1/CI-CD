/*
    A Jenkinsfile is a declarative way of providing Jenkins with instructions for your pipeline. It uses Groovy syntax
    and because it lives within your workspace, it can be managed like any other code source file.
*/

// First declaration is to create the pipeline itself
pipeline {
    // Now we tell Jenkins what "agent" runs the job
    agent any

    // Now we can specify the stages of work for the job
    stages {
        // We can organize our work into "stages". These are logical groupings of actions that need to happen together
        stage('Clone') {
            // Steps is where you declare the actions assocaited with the stage
            steps {
                // "sh" tells Jenkins to run a shell command. Here we are chaning removing the old repo space and cloning a fresh version
                sh '''
                    rm -rf Job-Site
                    git clone https://github.com/afleming1/CI-CD.git Job-Site
                '''
            }
        }

        // Once we have access to the repo, we need to "build" our test resources
        stage('Build') {
            steps {
                // We can tell Jenkins where to run our commands
                dir('Job-Site') {
                    /*
                        Note: we could combine this with the test command, but by separating it into Build and then later
                        a "Test" step, it helps to narrow down, if needed, where a job failed
                    */
                    sh 'mvn compile'
                }
            }
        }

        // If the Build succeeds, we move on to testing
        stage('Test') {
            steps {
                dir('Job-Site') {
                    // For Java, this could be combined with the Build, keeping them separate will fine-grade reporting purposes
                    sh 'mvn test'
                }
            }

            // Here we specify we want to generate a surfire test report, whether or not any tests failed
            post {
                always {
                    dir('Job-Site') {
                        sh 'mvn surefire-report:report-only'
                    }
                }
            }
        }

        // Our application compiled, tests passed, here we create the packaged version of the app
        stage('Package') {
            steps {
                dir('Job-Sute') {
                    // Note: we are skipping the testing here, since it was already done
                    sh 'mvn package -DskipTests'
                }
            }
        }

        /*
            Once the steps are completed, we can tell Jenkins what build artifacts to save. On successfully completing the job,
            we want to save the newly created Jar file. Whether or not the job succeeded, we always want to save the test report
        */
        post {
            success {
                archiveArtifacts artifacts: 'Job-Site/target/CI-CD*.jar', fingerprint: true
            }

            always {
                archiveArtifacts artifacts: 'Job-Site/target/reports/**', fingerprint: true
            }
        }
    }
}