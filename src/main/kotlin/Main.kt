package com.bzgnexe.koogexperimental

import ai.koog.prompt.dsl.prompt
import ai.koog.prompt.executor.clients.LLMClient
import ai.koog.prompt.executor.clients.google.GoogleLLMClient
import ai.koog.prompt.executor.clients.google.GoogleModels
import ai.koog.prompt.llm.LLModel
import ai.koog.prompt.params.LLMParams
import kotlinx.coroutines.runBlocking

fun main() = runBlocking{
    val client : LLMClient = GoogleLLMClient(System.getenv("GEMINI_API_KEY"))
    val model : LLModel = GoogleModels.Gemini2_5Pro
    val userMessage = readln()
    val prompt = prompt(
        id = "translation-request",
        params = LLMParams( temperature = 0.7 )
    ){
        user(
            "Translate this sentence to Chinese: $userMessage"
        )
    }
    val responses = client.execute(prompt, model)
    with(responses.single()){
        println("Translation : $content")
        println("Meta info: $metaInfo")
    }
}