package com.mobiiworld.assessment.data.model

data class RepoModel(
    val id: Long,
    val name: String,
    val stars: Int,
    val isBookmarked: Boolean,
)

fun generateDummyRepos(): List<RepoModel> {
    val repos = mutableListOf<RepoModel>()
    for (i in 1..100) {
        repos.add(
            RepoModel(
                id = i.toLong(),
                name = "Repo $i",
                stars = (0..5000).random(), // random stars count
                isBookmarked = false
            )
        )
    }
    return repos
}