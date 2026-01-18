package com.example.dictionaryapp.model

// retrofit converts the json response into kotlin object using this data classes
data class DictionaryData(
    val word: String,
    val phonetic: String?,
    val meanings: List<Meaning>
)

data class Meaning(
    val partOfSpeech: String,
    val definitions: List<Definition>,
    val synonyms: List<String>?,
    val antonyms: List<String>?
)

data class Definition(
    val definition: String,
    val example: String?
)
