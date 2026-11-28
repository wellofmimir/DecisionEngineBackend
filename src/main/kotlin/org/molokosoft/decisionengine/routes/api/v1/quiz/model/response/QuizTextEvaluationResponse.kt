package org.molokosoft.decisionengine.routes.api.v1.quiz.model.response

import kotlinx.serialization.Serializable
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizTextEvaluationResult

@Serializable
data class QuizTextEvaluationResponse(
    val evaluations: QuizTextEvaluationResult
)
