package org.molokosoft.decisionengine.services.quiz

import org.molokosoft.decisionengine.ai.v1.clients.AiClient
import org.molokosoft.decisionengine.ai.v1.prompts.PromptBuilder
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizResult
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.requests.QuizRequest

class QuizService (
    private val aiClient: AiClient,
    private val promptBuilder: PromptBuilder
) {
    suspend fun generate(request: QuizRequest): QuizResult? {
        val prompt = promptBuilder.buildQuizGeneratorPrompt(request)
        return aiClient.generateQuiz(promptBuilder.systemPromptQuizGenerator, prompt)
    }
}