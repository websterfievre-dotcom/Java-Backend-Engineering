package ht.lekolpay.backend.model;

import ht.lekolpay.backend.enums.RoleCode;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "membership_role", uniqueConstraints =
        @UniqueConstraint(name = "unique_membership_role",
                columnNames = {"membership_id", "role_code"}))
@SequenceGenerator(name = "seq_membership_role", sequenceName = "seq_membership_role",
        allocationSize = 1, initialValue = 1)
public class MembershipRole {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_membership_role")
    private Long id;

    @NotNull(message = "School membership is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "membership_id", nullable = false,
            foreignKey = @ForeignKey(name = "membership_role_membership_fk"))
    private SchoolMembership membership;

    @NotNull(message = "Role is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "role_code", nullable = false)
    private RoleCode roleCode;
}
