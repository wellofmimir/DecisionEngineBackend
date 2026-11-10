package org.molokosoft.decisionengine.services.fileservices

import java.io.File


class PkiValidationFileService(
    private val pkiValidationDirectory: String = "C:/DecisionEngine/pki/"
) {
    fun getValidationFile(): String {
        val directory =
            File(pkiValidationDirectory)

        val validationFile =
            File(directory, "01a078e6-7595-7ad0-91ee-3153e714764e.txt")

        return validationFile.readText()
    }
}