package com.pucetec_Josepinduisaca.students.services

import com.pucetec_Josepinduisaca.students.dto.StudentRequest
import com.pucetec_Josepinduisaca.students.dto.StudentResponse
import com.pucetec_Josepinduisaca.students.mappers.toEntity
import com.pucetec_Josepinduisaca.students.mappers.toResponse
import com.pucetec_Josepinduisaca.students.repositories.StudentRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class StudentService(
    private val studentRepository: StudentRepository
) {
    private val logger = LoggerFactory.getLogger(StudentService::class.java)

    fun createStudent(request: StudentRequest): StudentResponse {
        logger.info("Creating Student ${request.name}")

//        val studentEntity = Student(
//            name = request.name,
//            email = request.email
//        )
        val studentToSave = request.toEntity()


        val savedStudent = studentRepository.save(studentToSave)
        logger.info("Save student with id ${savedStudent.id}")
//        return StudentResponse(
//            id = savedStudent.id,
//            name = savedStudent.name,
//            email = savedStudent.email
//        )
//    }
        return savedStudent.toResponse()

    open fun getAllStudents(): List<StudentResponse> {
        logger.info("Getting all students")


        val saveStudents= studentRepository.findAll()

        return saveStudents.map{
            StudentResponse(
                id = it.id,
                name = it.name,
                email = it.email
            )
        }
    }
}