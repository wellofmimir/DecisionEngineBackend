package org.molokosoft.decisionengine.routes.api.v1.quiz.model.dto

import org.json.JSONObject
import org.json.JSONArray

object QuizJsonSchema {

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

    private fun enumSchema(vararg values: String) =
        JSONObject().apply {
            put("type", "string")
            put("enum", JSONArray(values))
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
    // IMPACT RULES
    // --------------------------------------------------

    private val deltaSchema = integerSchema(-2, 2)

    private val sliderImpactRules = arraySchema(
        objectSchema(
            JSONObject().apply {
                put(
                    "condition",
                    objectSchema(
                        JSONObject().apply {
                            put("min", integerSchema())
                            put("max", integerSchema())
                        },
                        "min",
                        "max"
                    )
                )
                put("delta", deltaSchema)
            },
            "condition",
            "delta"
        )
    )

    private val yesNoImpactRules = arraySchema(
        objectSchema(
            JSONObject().apply {
                put("answer", enumSchema("yes", "no"))
                put("delta", deltaSchema)
            },
            "answer",
            "delta"
        )
    )

    private val multipleChoiceImpactRules = arraySchema(
        objectSchema(
            JSONObject().apply {
                put("answer", stringSchema())
                put("delta", deltaSchema)
            },
            "answer",
            "delta"
        )
    )

    private val arrangeImpactRules = arraySchema(
        objectSchema(
            JSONObject().apply {
                put("rank", integerSchema(1, 5))
                put("delta", deltaSchema)
            },
            "rank",
            "delta"
        )
    )

    private val textInputImpactRules = objectSchema(
        JSONObject().apply {
            put("evaluationMode", enumSchema("AI_EVALUATED"))
            put("positiveSignals", arraySchema(stringSchema()))
            put("negativeSignals", arraySchema(stringSchema()))
            put(
                "allowedDelta",
                objectSchema(
                    JSONObject().apply {
                        put("min", integerSchema(-2, 2))
                        put("max", integerSchema(-2, 2))
                    },
                    "min",
                    "max"
                )
            )
        },
        "evaluationMode",
        "positiveSignals",
        "negativeSignals",
        "allowedDelta"
    )

    // --------------------------------------------------
    // QUESTION CRITERIA
    // --------------------------------------------------

    // Only criterionId and impactRules.
    // Criterion metadata is defined globally exactly once.

    private fun criterionImpactSchema(
        impactRules: JSONObject
    ) = objectSchema(
        JSONObject().apply {
            put("criterionId", stringSchema())
            put("impactRules", impactRules)
        },
        "criterionId",
        "impactRules"
    )

    private fun questionCriteriaSchema(
        impactRules: JSONObject
    ) = arraySchema(
        criterionImpactSchema(impactRules)
    )

    // --------------------------------------------------
    // QUESTION CONFIGS
    // --------------------------------------------------

    private val sliderConfig = objectSchema(
        JSONObject().apply {
            put("min", integerSchema())
            put("max", integerSchema())
            put("step", integerSchema())
            put("minLabel", stringSchema())
            put("maxLabel", stringSchema())
        },
        "min",
        "max",
        "step",
        "minLabel",
        "maxLabel"
    )

    private val yesNoConfig = objectSchema(
        JSONObject().apply {
            put("yesLabel", stringSchema())
            put("noLabel", stringSchema())
        },
        "yesLabel",
        "noLabel"
    )

    private val multipleChoiceConfig = objectSchema(
        JSONObject().apply {
            put("selectionMode", enumSchema("SINGLE"))
            put(
                "answers",
                arraySchema(
                    objectSchema(
                        JSONObject().apply {
                            put("id", stringSchema())
                            put("label", stringSchema())
                        },
                        "id",
                        "label"
                    ),
                    minItems = 3,
                    maxItems = 5
                )
            )
        },
        "selectionMode",
        "answers"
    )

    private val arrangeConfig = objectSchema(
        JSONObject().apply {
            put("rankingMode", enumSchema("ALL_ITEMS"))
            put(
                "items",
                arraySchema(
                    objectSchema(
                        JSONObject().apply {
                            put("id", stringSchema())
                            put("label", stringSchema())
                            put("criterionId", stringSchema())
                        },
                        "id",
                        "label",
                        "criterionId"
                    ),
                    minItems = 3,
                    maxItems = 5
                )
            )
        },
        "rankingMode",
        "items"
    )

    private val textInputConfig = objectSchema(
        JSONObject().apply {
            put("placeholder", stringSchema())
            put("minLength", integerSchema())
            put("maxLength", integerSchema())
        },
        "placeholder",
        "minLength",
        "maxLength"
    )

    // --------------------------------------------------
    // QUESTION TYPES
    // --------------------------------------------------

    private fun questionSchema(
        type: String,
        config: JSONObject,
        impactRules: JSONObject
    ) = objectSchema(
        JSONObject().apply {
            put("id", stringSchema())
            put("type", enumSchema(type))
            put("title", stringSchema())
            put("question", stringSchema())
            put("criteria", questionCriteriaSchema(impactRules))
            put("config", config)
        },
        "id",
        "type",
        "title",
        "question",
        "criteria",
        "config"
    )

    private val sliderQuestionSchema = questionSchema(
        "SLIDER",
        sliderConfig,
        sliderImpactRules
    )

    private val yesNoQuestionSchema = questionSchema(
        "YES_NO",
        yesNoConfig,
        yesNoImpactRules
    )

    private val multipleChoiceQuestionSchema = questionSchema(
        "MULTIPLE_CHOICE",
        multipleChoiceConfig,
        multipleChoiceImpactRules
    )

    private val arrangeQuestionSchema = questionSchema(
        "ARRANGE",
        arrangeConfig,
        arrangeImpactRules
    )

    private val textInputQuestionSchema = questionSchema(
        "TEXT_INPUT",
        textInputConfig,
        textInputImpactRules
    )

    private val questionsSchema = arraySchema(
        JSONObject().apply {
            put(
                "anyOf",
                JSONArray().apply {
                    put(sliderQuestionSchema)
                    put(yesNoQuestionSchema)
                    put(multipleChoiceQuestionSchema)
                    put(arrangeQuestionSchema)
                    put(textInputQuestionSchema)
                }
            )
        },
        minItems = 12,
        maxItems = 15
    )

    // --------------------------------------------------
    // GLOBAL CRITERIA
    // --------------------------------------------------

    private val globalCriteriaSchema = arraySchema(
        objectSchema(
            JSONObject().apply {
                put("id", stringSchema())
                put("name", stringSchema())
                put("description", stringSchema())
                put("initialWeight", integerSchema(5, 5))
            },
            "id",
            "name",
            "description",
            "initialWeight"
        ),
        minItems = 5,
        maxItems = 8
    )

    // --------------------------------------------------
    // ROOT SCHEMA
    // --------------------------------------------------

    val schema = objectSchema(
        JSONObject().apply {
            put("quizId", stringSchema())
            put("decisionId", stringSchema())
            put("title", stringSchema())
            put("description", stringSchema())
            put("criteria", globalCriteriaSchema)
            put("questions", questionsSchema)
        },
        "quizId",
        "decisionId",
        "title",
        "description",
        "criteria",
        "questions"
    )
}
