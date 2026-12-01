package com.miszunXD.medicalclinic.specification;

import com.miszunXD.medicalclinic.dto.PatientSearchCriteria;
import com.miszunXD.medicalclinic.model.Patient;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public final class PatientSpecification {

    private PatientSpecification() {
    }

    public static Specification<Patient> fromCriteria(PatientSearchCriteria criteria) {
        return Specification.allOf(
                emailEquals(criteria.email()),
                idCardNoEquals(criteria.idCardNo()),
                firstNameContains(criteria.firstName()),
                lastNameContains(criteria.lastName()),
                phoneNumberContains(criteria.phoneNumber()),
                birthdayEquals(criteria.birthday())
                );
    }

    private static Specification<Patient> emailEquals(String email) {
        return (root, query, cb) -> email == null
                ? null
                : cb.equal(cb.lower(root.join("user").get("email")), email.toLowerCase());
    }

    private static Specification<Patient> idCardNoEquals(String idCardNo) {
        return (root, query, cb) -> idCardNo == null
                ? null
                : cb.equal(root.get("idCardNo"), idCardNo);
    }

    private static Specification<Patient> firstNameContains(String firstName) {
        return (root, query, cb) -> firstName == null
                ? null
                : cb.like(cb.lower(root.get("firstName")), "%" + firstName.toLowerCase() + "%");
    }

    private static Specification<Patient> lastNameContains(String lastName) {
        return (root, query, cb) -> lastName == null
                ? null
                : cb.like(cb.lower(root.get("lastName")), "%" + lastName.toLowerCase() + "%");
    }

    private static Specification<Patient> phoneNumberContains(String phoneNumber) {
        return (root, query, cb) -> phoneNumber == null
                ? null
                : cb.like(root.get("phoneNumber"), "%" + phoneNumber + "%");
    }

    private static Specification<Patient> birthdayEquals(LocalDate birthday) {
        return (root, query, cb) -> birthday == null
                ? null
                : cb.equal(root.get("birthday"), birthday);
    }
}
