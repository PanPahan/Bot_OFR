package org.ofr.domain.enums

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.JsonNames

@OptIn(ExperimentalSerializationApi::class)
enum class StaffTier {
    @JsonNames("none") NONE,

}