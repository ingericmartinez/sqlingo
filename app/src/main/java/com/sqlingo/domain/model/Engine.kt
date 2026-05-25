package com.sqlingo.domain.model

data class Engine(
    val abbr: String,
    val name: String,
    val subtitle: String,
    val description: String,
    val badgeLabel: String,
    val tools: List<EngineTool>
)

data class EngineTool(
    val name: String,
    val type: String,
    val description: String
)
