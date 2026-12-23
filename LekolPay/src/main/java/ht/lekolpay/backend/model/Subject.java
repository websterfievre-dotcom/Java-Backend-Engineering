package ht.lekolpay.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "subject", uniqueConstraints = {
        @UniqueConstraint(name = "unique_subject_school_code",
                columnNames = {"school_id", "code"})
})
@SequenceGenerator(name = "seq_subject", sequenceName = "seq_subject",
        allocationSize = 1, initialValue = 1)
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_subject")
    private Long id;

    @NotNull(message = "School is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_id", nullable = false,
            foreignKey = @ForeignKey(value = ConstraintMode.CONSTRAINT,
                    name = "subject_school_fk"))
    private School school;

    @NotBlank(message = "Subject code is required")
    @NotEmpty(message = "Subject code cannot be empty")
    @Column(nullable = false)
    private String code;

    @NotBlank(message = "Subject name is required")
    @NotEmpty(message = "Subject name cannot be empty")
    @Column(nullable = false)
    private String name;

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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
