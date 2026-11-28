package org.molokosoft.decisionengine.services.quiz

import org.molokosoft.decisionengine.ai.v1.clients.AiClient
import org.molokosoft.decisionengine.ai.v1.prompts.PromptBuilder
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizResult
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizTextEvaluationResult
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.requests.QuizRequest
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.requests.QuizTextEvaluationRequest

class QuizService (
    private val aiClient: AiClient,
    private val promptBuilder: PromptBuilder
) {
    suspend fun generate(request: QuizRequest): QuizResult? {
        val prompt = promptBuilder.buildQuizGeneratorPrompt(request)
        return aiClient.generateQuiz(promptBuilder.systemPromptQuizGenerator, prompt)
    }

    suspend fun evaluateText(request: QuizTextEvaluationRequest): QuizTextEvaluationResult? {
        val prompt = promptBuilder.buildQuizTextEvaluationPrompt(request)
        return aiClient.evaluateQuizText(promptBuilder.systemPromptQuizTextEvaluation, prompt)
    }
}