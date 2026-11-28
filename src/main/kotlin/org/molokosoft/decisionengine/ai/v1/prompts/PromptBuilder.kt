package org.molokosoft.decisionengine.ai.v1.prompts

import org.molokosoft.decisionengine.routes.api.v1.criteria.model.requests.CriteriaSuggestionRequest
import org.molokosoft.decisionengine.routes.api.v1.decision.model.requests.DecisionAnalysisRequest
import org.molokosoft.decisionengine.routes.api.v1.decision.model.requests.SafetyClassificationRequest
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.requests.QuizRequest
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.requests.QuizTextEvaluationRequest
import org.molokosoft.decisionengine.routes.api.v1.security.model.requests.PromptReconnaissanceRequest

interface PromptBuilder {
    val systemPromptDecisionAnalysis: String
    val systemPromptCriteriaSuggestion: String
    val systemPromptDailyArticle: String
    val systemPromptSafetyClassification: String
    val systemPromptPromptReconnaissance: String
    val systemPromptQuizGenerator: String
    val systemPromptQuizTextEvaluation: String

    fun buildAnalysisPrompt(request: DecisionAnalysisRequest): String
    fun buildCriteriaPrompt(request: CriteriaSuggestionRequest): String
    fun buildSafetyClassifier(request: SafetyClassificationRequest): String
    fun buildDailyArticlePrompt(topic: String): String
    fun buildPromptReconnaissancePrompt(request: PromptReconnaissanceRequest): String
    fun buildQuizGeneratorPrompt(request: QuizRequest): String
    fun buildQuizTextEvaluationPrompt(request: QuizTextEvaluationRequest): String
}