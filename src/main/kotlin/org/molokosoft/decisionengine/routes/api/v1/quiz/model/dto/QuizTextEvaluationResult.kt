package org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto

import kotlinx.serialization.Serializable

@Serializable
data class QuizTextEvaluationResult(
    val evaluations: List<QuizTextEvaluation>
)