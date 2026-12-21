package com.github.kmu_wink.wink_official_page.domain.user.dto.response

import com.github.kmu_wink.wink_official_page.domain.user.schema.User

data class UsersResponse(
    val users: List<PublicUserResponse>,
)

data class PublicUserResponse(
    val id: String?,
    val name: String?,
    val avatar: String?,
    val description: String?,
    val social: PublicSocialResponse?,
    val role: String?,
) {
    companion object {
        fun from(user: User): PublicUserResponse =
            PublicUserResponse(
                id = user.id,
                name = user.name,
                avatar = user.avatar,
                description = user.description,
                social = user.social?.let { PublicSocialResponse(it.github, it.instagram, it.blog) },
                role = user.role?.name,
            )
    }
}

data class PublicSocialResponse(
    val github: String?,
    val instagram: String?,
    val blog: String?,
)
