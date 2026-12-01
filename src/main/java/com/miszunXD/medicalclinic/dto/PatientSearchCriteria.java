package com.miszunXD.medicalclinic.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record PatientSearchCriteria(String email, String idCardNo, String firstName, String lastName, String phoneNumber,
                                    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate birthday ) {
}
