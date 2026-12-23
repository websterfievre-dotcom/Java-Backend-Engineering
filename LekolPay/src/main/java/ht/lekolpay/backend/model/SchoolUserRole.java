package ht.lekolpay.backend.model;

import ht.lekolpay.backend.enums.RoleCode;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "school_user_role", uniqueConstraints =
        @UniqueConstraint(name = "unique_school_user_role",
                columnNames = {"school_user_id", "role_code"}))
@SequenceGenerator(name = "seq_school_user_role", sequenceName = "seq_school_user_role",
        allocationSize = 1, initialValue = 1)
public class SchoolUserRole {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_school_user_role")
    private Long id;

    @NotNull(message = "School user is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_user_id", nullable = false,
            foreignKey = @ForeignKey(name = "school_user_role_school_user_fk"))
    private SchoolUser schoolUser;

    @NotNull(message = "Role is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "role_code", nullable = false)
    private RoleCode roleCode;
}
