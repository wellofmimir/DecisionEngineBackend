package org.molokosoft.decisionengine.database.tables.purchases

data class PurchaseEntry(
    val id: Int,
    val purchaseToken: String,
    val apiKeyId: Int
)
