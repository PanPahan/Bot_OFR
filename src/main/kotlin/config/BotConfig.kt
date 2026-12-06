package org.ofr.config

import dev.kord.common.entity.Snowflake
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonIgnoreUnknownKeys
import org.ofr.domain.enums.StaffTier

@Serializable
data class RoleConfig(
    val discordId: ULong,
    val code: String,
    val staffTier: StaffTier
) {
    val roleSnowflake: Snowflake
        get() = Snowflake(discordId)
}

@Serializable
data class ChannelConfig(
    val forumId: ULong
) {
    val forumSnowflake: Snowflake
        get() = Snowflake(forumId)
}

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@JsonIgnoreUnknownKeys
internal data class JsonConfigPayload(
    val guildId: ULong,
    val dbUrl: String = "jdbc:sqlite:data.db",
    val channels: ChannelConfig,
    val roles: List<RoleConfig>,
)

data class BotConfig(
    val token: String,
    val dbUrl: String,
    val guildId: ULong,
    val channels: ChannelConfig,
    val roles: List<RoleConfig>,
) {
    val guildSnowflake: Snowflake
        get() = Snowflake(guildId)
}