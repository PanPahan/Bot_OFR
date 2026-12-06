package org.ofr.config

import kotlinx.serialization.json.Json

object BotConfigFactory {
    fun create(
        pathEnv: String = "CONFIG_PATH",
        tokenEnv: String = "BOT_TOKEN",
    ): BotConfig {
        val path = System.getenv(pathEnv)
            ?.takeIf { it.isNotBlank() }
            ?: error("Required environment variable $pathEnv is not set or blank")

        val token = System.getenv(tokenEnv)
            ?.takeIf { it.isNotBlank() }
            ?: error("Required environment variable $tokenEnv is not set or blank")

        val payload = Json.decodeFromString<JsonConfigPayload>(
            BotConfigFactory::class.java
                .getResource(path)
                ?.readText()
                ?: error("Config file not found in resources: $path")
        )

        return BotConfig(
            token = token,
            dbUrl = payload.dbUrl,
            guildId = payload.guildId,
            channels = payload.channels,
            roles = payload.roles,
        )
    }
}