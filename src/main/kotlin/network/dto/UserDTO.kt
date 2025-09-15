package network.dto

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty

@JsonIgnoreProperties(ignoreUnknown = true)
data class UserDTO(
    @JsonProperty("login") val username: String,
    @JsonProperty("email") val email: String?,
    @JsonProperty("name") val name: String?
)
