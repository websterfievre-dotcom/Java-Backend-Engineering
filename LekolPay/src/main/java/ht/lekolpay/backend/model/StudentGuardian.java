package ht.lekolpay.backend.model;

import java.util.Objects;

import ht.lekolpay.backend.enums.PersonType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "student_guardian", uniqueConstraints = {
        @UniqueConstraint(name = "unique_student_guardian", columnNames = {"student_id", "guardian_id"})
})
@SequenceGenerator(name = "seq_student_guardian", sequenceName = "seq_student_guardian",
        allocationSize = 1, initialValue = 1)
public class StudentGuardian {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_student_guardian")
    private Long id;

    @NotNull(message = "Student is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false,
            foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "student_guardian_student_fk"))
    private Person student;

    @NotNull(message = "Guardian is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "guardian_id", nullable = false,
            foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT, name = "student_guardian_guardian_fk"))
    private Person guardian;

    @NotBlank(message = "Relationship is required")
    @NotEmpty(message = "Relationship cannot be empty")
    @Column(nullable = false)
    private String relationship;

    @AssertTrue(message = "Select a student and a different guardian from the same school")
    public boolean isStudentGuardianValid() {
        if (student == null || guardian == null) {
            return true; // @NotNull validates missing people.
        }
        PersonType guardianType = guardian.getPersonType();
        if (student.getPersonType() != PersonType.STUDENT ||
                (guardianType != PersonType.GUARDIAN &&
                 guardianType != PersonType.STAFF && guardianType != PersonType.TEACHER)) {
            return false;
        }
        if (student == guardian ||
                (student.getId() != null && student.getId().equals(guardian.getId()))) {
            return false;
        }
        School studentSchool = student.getSchool();
        School guardianSchool = guardian.getSchool();
        return studentSchool != null && guardianSchool != null &&
                (studentSchool == guardianSchool ||
                 (studentSchool.getId() != null && Objects.equals(studentSchool.getId(), guardianSchool.getId())));
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Person getStudent() {
        return student;
    }

    public void setStudent(Person student) {
        this.student = student;
    }

    public Person getGuardian() {
        return guardian;
    }

    public void setGuardian(Person guardian) {
        this.guardian = guardian;
    }

    public String getRelationship() {
        return relationship;
    }

    public void setRelationship(String relationship) {
        this.relationship = relationship;
    }
}
