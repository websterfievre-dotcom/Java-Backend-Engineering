package ht.lekolpay.backend.model;

import java.time.LocalDate;

import ht.lekolpay.backend.enums.PersonType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "people", uniqueConstraints = {
        @UniqueConstraint(name = "unique_people_student_number", columnNames = {"school_id", "student_number"}),
        @UniqueConstraint(name = "unique_people_staff_number", columnNames = {"school_id", "staff_number"})
})
@SequenceGenerator(name = "seq_people", sequenceName = "seq_people",
        allocationSize = 1, initialValue = 1)
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_people")
    private Long id;

    @NotNull(message = "School is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_id", nullable = false,
            foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "people_school_fk"))
    private School school;

    @NotNull(message = "Person type is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "person_type", nullable = false)
    private PersonType personType;

    @NotBlank(message = "Full name is required")
    @NotEmpty(message = "Full name cannot be empty")
    @Column(name = "full_name", nullable = false)
    private String fullName;

    @PastOrPresent(message = "Birth date cannot be in the future")
    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column
    private String phone;

    @Email(message = "Enter a valid email address")
    @Column
    private String email;

    @Column(name = "student_number")
    private String studentNumber;

    @Column(name = "staff_number")
    private String staffNumber;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_user_id", unique = true,
            foreignKey = @ForeignKey(name = "people_school_user_fk"))
    private SchoolUser schoolUser;

    @NotBlank(message = "Status is required")
    @Pattern(regexp = "ACTIVE|INACTIVE", message = "Status must be ACTIVE or INACTIVE")
    @Column(nullable = false)
    private String status = "ACTIVE";

    @AssertTrue(message = "Student number is required for a student")
    public boolean isStudentNumberValid() {
        return personType != PersonType.STUDENT ||
                (studentNumber != null && !studentNumber.isBlank());
    }

    @AssertTrue(message = "Staff number is required for staff and teachers")
    public boolean isStaffNumberValid() {
        return (personType != PersonType.STAFF && personType != PersonType.TEACHER) ||
                (staffNumber != null && !staffNumber.isBlank());
    }

    @AssertTrue(message = "Phone number is required for a guardian")
    public boolean isGuardianPhoneValid() {
        return personType != PersonType.GUARDIAN || (phone != null && !phone.isBlank());
    }

    @AssertTrue(message = "Person and school user must belong to the same school")
    public boolean isSchoolUserValid() {
        if (schoolUser == null) {
            return true;
        }
        School userSchool = schoolUser.getSchool();
        return school != null && userSchool != null &&
                (school == userSchool ||
                 (school.getId() != null && school.getId().equals(userSchool.getId())));
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public School getSchool() {
        return school;
    }

    public void setSchool(School school) {
        this.school = school;
    }

    public PersonType getPersonType() {
        return personType;
    }

    public void setPersonType(PersonType personType) {
        this.personType = personType;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = emptyToNull(studentNumber);
    }

    public String getStaffNumber() {
        return staffNumber;
    }

    public void setStaffNumber(String staffNumber) {
        this.staffNumber = emptyToNull(staffNumber);
    }

    public SchoolUser getSchoolUser() {
        return schoolUser;
    }

    public void setSchoolUser(SchoolUser schoolUser) {
        this.schoolUser = schoolUser;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    private static String emptyToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
