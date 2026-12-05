def call(String message) {
    withCredentials([
        string(credentialsId: 'telegram-bot-token', variable: 'TOKEN'),
        string(credentialsId: 'telegram-chat-id', variable: 'CHAT_ID')
    ]) {
        withEnv(["MSG=${message}"]) {
            sh 'curl -s -X POST "https://api.telegram.org/bot${TOKEN}/sendMessage" -d chat_id="${CHAT_ID}" --data-urlencode text="${MSG}"'
        }
    }
}
