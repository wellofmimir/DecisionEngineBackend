package org.molokosoft.decisionengine.database.tables.subscriptionRenewals


import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.kotlin.datetime.timestamp
import org.molokosoft.decisionengine.database.tables.apikeys.ApiKeys

object ProcessedSubscriptionRenewals : Table("ProcessedSubscriptionRenewals") {

    val orderId = varchar("orderId", 128).uniqueIndex()

    val apiKeyId =
        reference(
            name = "apiKeyId",
            refColumn = ApiKeys.id
        )

    val processedAt =
        long("processedAt")

    override val primaryKey =
        PrimaryKey(orderId)
}