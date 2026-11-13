package org.molokosoft.decisionengine.routes.api.v1.quiz.model.response

import kotlinx.serialization.Serializable
import org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto.QuizResult

@Serializable
data class QuizResponse(
    val result: QuizResult
)
