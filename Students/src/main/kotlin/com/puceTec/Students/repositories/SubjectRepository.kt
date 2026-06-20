package com.puceTec.Students.repositories

import com.puceTec.Students.entities.Subject
import org.springframework.data.jpa.repository.JpaRepository

interface SubjectRepository : JpaRepository<Subject, Long>