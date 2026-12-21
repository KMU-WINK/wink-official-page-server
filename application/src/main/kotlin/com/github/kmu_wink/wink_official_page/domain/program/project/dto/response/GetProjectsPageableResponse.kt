package com.github.kmu_wink.wink_official_page.domain.program.project.dto.response

import com.github.kmu_wink.wink_official_page.application.port.out.PageResult
import com.github.kmu_wink.wink_official_page.domain.program.project.schema.Project

data class GetProjectsPageableResponse(
    val projects: PageResult<ProjectPayload>,
) {
    companion object {
        fun from(projects: PageResult<Project>): GetProjectsPageableResponse =
            GetProjectsPageableResponse(
                PageResult(
                    content = projects.content.map(ProjectPayload::from),
                    page = projects.page,
                    size = projects.size,
                    totalElements = projects.totalElements,
                ),
            )
    }
}
