package com.github.kmu_wink.wink_official_page.domain.program.project.dto.response

import com.github.kmu_wink.wink_official_page.domain.program.project.schema.Project
import com.github.kmu_wink.wink_official_page.domain.user.dto.response.PublicUserResponse
import java.time.LocalDateTime

data class GetProjectResponse(
    val project: ProjectPayload,
) {
    constructor(project: Project) : this(ProjectPayload.from(project))
}

data class ProjectPayload(
    val id: String?,
    val title: String,
    val description: String,
    val image: String?,
    val link: String,
    val author: PublicUserResponse?,
    val createdAt: LocalDateTime?,
    val updatedAt: LocalDateTime?,
) {
    companion object {
        fun from(project: Project): ProjectPayload =
            ProjectPayload(
                id = project.id,
                title = project.title,
                description = project.description,
                image = project.image,
                link = project.link,
                author = project.author?.let(PublicUserResponse::from),
                createdAt = project.createdAt,
                updatedAt = project.updatedAt,
            )
    }
}
