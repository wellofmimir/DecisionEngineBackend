package org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto

import org.json.JSONObject
import org.json.JSONArray

object QuizTextEvaluationJsonSchema {

    private fun stringSchema() = JSONObject().apply {
        put("type", "string")
    }

    private fun integerSchema(
        min: Int? = null,
        max: Int? = null
    ) = JSONObject().apply {
        put("type", "integer")
        min?.let { put("minimum", it) }
        max?.let { put("maximum", it) }
    }

    private fun arraySchema(
        itemSchema: JSONObject,
        minItems: Int? = null,
        maxItems: Int? = null
    ) = JSONObject().apply {
        put("type", "array")
        put("items", itemSchema)
        minItems?.let { put("minItems", it) }
        maxItems?.let { put("maxItems", it) }
    }

    private fun objectSchema(
        properties: JSONObject,
        vararg required: String
    ) = JSONObject().apply {
        put("type", "object")
        put("properties", properties)
        put("required", JSONArray(required))
        put("additionalProperties", false)
    }

    // --------------------------------------------------
    // EVALUATION
    // --------------------------------------------------

    private val evaluationSchema = objectSchema(
        JSONObject().apply {
            put("criterionId", stringSchema())
            put("delta", integerSchema(-2, 2))
        },
        "criterionId",
        "delta"
    )

    // --------------------------------------------------
    // EVALUATIONS
    // --------------------------------------------------

    private val evaluationsSchema = arraySchema(
        evaluationSchema,
        minItems = 1
    )

    // --------------------------------------------------
    // ROOT SCHEMA
    // --------------------------------------------------

    val schema = objectSchema(
        JSONObject().apply {
            put("evaluations", evaluationsSchema)
        },
        "evaluations"
    )
}
