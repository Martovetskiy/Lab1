package network.sources

import network.dto.UserDTO
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface GitHubApi {
    @GET("users/{login}")
    fun getUserByLogin(@Path("login") login: String = "octocat"): Call<UserDTO>
}