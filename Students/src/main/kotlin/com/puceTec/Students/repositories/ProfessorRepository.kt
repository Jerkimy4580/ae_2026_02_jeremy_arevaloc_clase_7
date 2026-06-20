package com.puceTec.Students.repositories

import com.puceTec.Students.entities.Professor
import org.springframework.data.jpa.repository.JpaRepository

interface ProfessorRepository : JpaRepository<Professor, Long>
