package org.molokosoft.decisionengine.ai.v1.clients

import org.molokosoft.decisionengine.routes.api.v1.articles.model.dto.DailyArticle
import org.molokosoft.decisionengine.routes.api.v1.criteria.model.dto.CriterionSuggestion
import org.molokosoft.decisionengine.routes.api.v1.decision.model.dto.DecisionAnalysisResult
import org.molokosoft.decisionengine.routes.api.v1.decision.model.dto.SafetyClassification
import org.molokosoft.decisionengine.routes.api.v1.security.model.dto.PromptReconnaissanceResult
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizResult
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizTextEvaluation
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizTextEvaluationResult

interface AiClient {
    suspend fun analyze(systemPrompt: String, prompt: String): DecisionAnalysisResult?
    suspend fun suggest(systemPrompt: String, prompt: String): List<CriterionSuggestion>?
    suspend fun dailyArticle(systemPrompt: String, prompt: String): DailyArticle?
    suspend fun safetyClassification(systemPrompt: String, prompt: String): SafetyClassification?
    suspend fun promptReconnaissance(systemPrompt: String, prompt: String): PromptReconnaissanceResult?
    suspend fun generateQuiz(systemPrompt: String, prompt: String): QuizResult?
    suspend fun evaluateQuizText(systemPrompt: String, prompt: String): QuizTextEvaluationResult?
}