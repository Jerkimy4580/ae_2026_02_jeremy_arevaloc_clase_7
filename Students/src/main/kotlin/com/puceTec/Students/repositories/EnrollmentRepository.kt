package com.puceTec.Students.repositories

import com.puceTec.Students.entities.Enrollment
import org.springframework.data.jpa.repository.JpaRepository

interface EnrollmentRepository : JpaRepository<Enrollment, Long>