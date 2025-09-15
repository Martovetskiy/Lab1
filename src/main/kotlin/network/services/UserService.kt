package network.services

import network.sources.GitHubApi

class UserService(
    val api: GitHubApi,
) {
    fun getUserByLogin(login: String) = api.getUserByLogin(login)
}