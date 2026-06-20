package com.puceTec.Students.mappers

import com.puceTec.Students.dto.ProfessorRequest
import com.puceTec.Students.dto.ProfessorResponse
import com.puceTec.Students.entities.Professor

fun ProfessorRequest.toEntity(): Professor {
    return Professor(
        name = name,
        email = email
    )
}

fun Professor.toResponse(): ProfessorResponse {
    return ProfessorResponse(
        id = id,
        name = name,
        email = email
    )
}
