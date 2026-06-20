package com.puceTec.Students.mappers

import com.puceTec.Students.dto.SubjectResponse
import com.puceTec.Students.entities.Subject

fun Subject.toResponse(): SubjectResponse {
    return SubjectResponse(
        id = id,
        name = name,
        professorName = professor.name
    )
}
