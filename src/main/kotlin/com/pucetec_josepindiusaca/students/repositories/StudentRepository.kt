package com.pucetec_Josepinduisaca.students.repositories

import com.pucetec_Josepinduisaca.students.entities.Student
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository


@Repository
interface StudentRepository: JpaRepository<Student, Long>