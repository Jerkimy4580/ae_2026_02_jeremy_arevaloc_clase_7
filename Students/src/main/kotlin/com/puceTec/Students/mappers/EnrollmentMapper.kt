package com.puceTec.Students.mappers

import com.puceTec.Students.dto.EnrollmentResponse
import com.puceTec.Students.entities.Enrollment
import java.time.LocalDateTime

fun Enrollment.toResponse(): EnrollmentResponse {
    return EnrollmentResponse(
        id = this.id,
        createdAt = LocalDateTime.now(), // Asigna la fecha actual para el JSON de respuesta
        status = this.status,
        student = this.student.toResponse(), // Transforma el estudiante completo a DTO
        subject = this.subject.toResponse()   // Transforma la materia completa a DTO
    )
}
