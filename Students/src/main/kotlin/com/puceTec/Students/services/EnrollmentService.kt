package com.puceTec.Students.services

import com.puceTec.Students.dto.EnrollmentRequest
import com.puceTec.Students.dto.EnrollmentResponse
import com.puceTec.Students.entities.Enrollment
import com.puceTec.Students.exceptions.EnrollmentNotFoundException
import com.puceTec.Students.exceptions.StudentNotFoundException
import com.puceTec.Students.exceptions.SubjectNotFoundException
import com.puceTec.Students.mappers.toResponse
import com.puceTec.Students.repositories.EnrollmentRepository
import com.puceTec.Students.repositories.StudentRepository
import com.puceTec.Students.repositories.SubjectRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class EnrollmentService(
    private val enrollmentRepository: EnrollmentRepository,
    private val studentRepository: StudentRepository,
    private val subjectRepository: SubjectRepository
) {

    private val logger = LoggerFactory.getLogger(EnrollmentService::class.java)

    fun createEnrollment(request: EnrollmentRequest): EnrollmentResponse {
        val studentId = request.studentId ?: throw IllegalArgumentException("El id del estudiante es obligatorio")
        val subjectId = request.subjectId ?: throw IllegalArgumentException("El id de la materia es obligatorio")

        val student = studentRepository.findById(studentId)
            .orElseThrow {
                StudentNotFoundException("Estudiante no encontrado con id: $studentId")
            }

        val subject = subjectRepository.findById(subjectId)
            .orElseThrow {
                SubjectNotFoundException("Materia no encontrada con id: $subjectId")
            }

        logger.info("Creando enrollment para estudiante: ${student.name}")

        // Creamos la matrÃ­cula con el estado inicial "INSCRITO" exigido por la rÃºbrica
        val enrollment = Enrollment(
            student = student,
            subject = subject,
            status = "INSCRITO"
        )

        val savedEnrollment = enrollmentRepository.save(enrollment)
        return savedEnrollment.toResponse()
    }

    fun getAllEnrollments(): List<EnrollmentResponse> {
        logger.info("Obteniendo todos los enrollments")
        return enrollmentRepository.findAll().map {
            it.toResponse()
        }
    }

    fun getEnrollmentById(id: Long): EnrollmentResponse {
        val enrollment = enrollmentRepository.findById(id)
            .orElseThrow {
                EnrollmentNotFoundException("Enrollment no encontrado con id: $id")
            }
        return enrollment.toResponse()
    }

    fun updateEnrollment(
        id: Long,
        request: EnrollmentRequest
    ): EnrollmentResponse {
        // 1. Verificar si la matrÃ­cula existe
        val enrollment = enrollmentRepository.findById(id)
            .orElseThrow {
                EnrollmentNotFoundException("Enrollment no encontrado con id: $id")
            }

        logger.info("Actualizando enrollment con id: $id")

        // 2. Determinar nuevo estado (si viene nulo en el JSON, conserva el actual)
        val nuevoEstado = request.status ?: enrollment.status

        // 3. Determinar estudiante (si viene nulo o 0, conserva el actual; si viene un ID nuevo, lo busca)
        val estudianteActualizado = if (request.studentId != null && request.studentId != 0L) {
            studentRepository.findById(request.studentId)
                .orElseThrow { StudentNotFoundException("Estudiante no encontrado con id: ${request.studentId}") }
        } else {
            enrollment.student
        }

        // 4. Determinar materia (si viene nulo o 0, conserva la actual; si viene un ID nuevo, la busca)
        val materiaActualizada = if (request.subjectId != null && request.subjectId != 0L) {
            subjectRepository.findById(request.subjectId)
                .orElseThrow { SubjectNotFoundException("Materia no encontrada con id: ${request.subjectId}") }
        } else {
            enrollment.subject
        }

        // 5. Clonamos de manera segura creando una nueva instancia para solucionar el error de 'val'
        val updatedEnrollment = Enrollment(
            id = enrollment.id,
            student = estudianteActualizado,
            subject = materiaActualizada,
            status = nuevoEstado
        )

        val savedEnrollment = enrollmentRepository.save(updatedEnrollment)
        return savedEnrollment.toResponse()
    }

    fun deleteEnrollment(id: Long) {
        val enrollment = enrollmentRepository.findById(id)
            .orElseThrow {
                EnrollmentNotFoundException("Enrollment no encontrado con id: $id")
            }
        enrollmentRepository.delete(enrollment)
    }
}
