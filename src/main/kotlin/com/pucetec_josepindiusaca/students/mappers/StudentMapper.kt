package com.pucetec_Josepinduisaca.students.mappers

import com.pucetec_Josepinduisaca.students.dto.StudentRequest
import com.pucetec_Josepinduisaca.students.dto.StudentResponse
import com.pucetec_Josepinduisaca.students.entities.Student

fun StudentRequest.toEntity(): Student {

    return Student(
        name= name,
        email= email,

    )
}

fun Student.toResponse(): StudentResponse {
    return StudentResponse(
        id= id,
        name= name,
        email= email,
    )
}