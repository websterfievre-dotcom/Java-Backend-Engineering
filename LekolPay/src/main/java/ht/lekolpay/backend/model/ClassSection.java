package ht.lekolpay.backend.model;

import ht.lekolpay.backend.enums.GradeLevel;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "class_section", uniqueConstraints = {
        @UniqueConstraint(name = "unique_class_section_year_grade_name",
                columnNames = {"academic_year_id", "grade_level", "name"})
})
@SequenceGenerator(name = "seq_class_section", sequenceName = "seq_class_section",
        allocationSize = 1, initialValue = 1)
public class ClassSection {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_class_section")
    private Long id;

    @NotNull(message = "Academic year is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "academic_year_id", nullable = false,
            foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT,
                    name = "class_section_academic_year_fk"))
    private AcademicYear academicYear;

    @NotNull(message = "Grade level is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "grade_level", nullable = false)
    private GradeLevel gradeLevel;

    @NotBlank(message = "Class name is required")
    @NotEmpty(message = "Class name cannot be empty")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Capacity is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    @Column(nullable = false)
    private Integer capacity;
}
