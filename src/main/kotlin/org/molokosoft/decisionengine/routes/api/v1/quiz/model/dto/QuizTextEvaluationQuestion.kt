package org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto

import kotlinx.serialization.Serializable
import org.molokosoft.decisionengine.routes.model.Validatable

@Serializable
data class QuizTextEvaluationQuestion(
    val id: String,
    val question: String,
    val additionalContext: QuizTextEvaluationContext
) : Validatable {

    override fun validate() {
        require(id.isNotBlank()) {
            "Question ID must not be blank."
        }

        require(question.isNotBlank()) {
            "Question text must not be blank."
        }

        additionalContext.validate()
    }
}