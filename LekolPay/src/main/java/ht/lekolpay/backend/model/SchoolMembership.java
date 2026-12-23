package ht.lekolpay.backend.model;

import ht.lekolpay.backend.enums.AccessStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "school_membership", uniqueConstraints =
        @UniqueConstraint(name = "unique_membership_school_account",
                columnNames = {"school_id", "user_account_id"}))
@SequenceGenerator(name = "seq_school_membership", sequenceName = "seq_school_membership",
        allocationSize = 1, initialValue = 1)
public class SchoolMembership {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_school_membership")
    private Long id;

    @NotNull(message = "School is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_id", nullable = false,
            foreignKey = @ForeignKey(name = "school_membership_school_fk"))
    private School school;

    @NotNull(message = "User account is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_account_id", nullable = false,
            foreignKey = @ForeignKey(name = "school_membership_account_fk"))
    private UserAccount userAccount;

    @NotNull(message = "Membership status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccessStatus status = AccessStatus.ACTIVE;
}
