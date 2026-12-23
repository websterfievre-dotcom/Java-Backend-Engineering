package ht.lekolpay.backend.model;

import ht.lekolpay.backend.enums.AccessStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "school_user", uniqueConstraints =
        @UniqueConstraint(name = "unique_school_user_account",
                columnNames = {"school_id", "user_account_id"}))
@SequenceGenerator(name = "seq_school_user", sequenceName = "seq_school_user",
        allocationSize = 1, initialValue = 1)
public class SchoolUser {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_school_user")
    private Long id;

    @NotNull(message = "School is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_id", nullable = false,
            foreignKey = @ForeignKey(name = "school_user_school_fk"))
    private School school;

    @NotNull(message = "User account is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_account_id", nullable = false,
            foreignKey = @ForeignKey(name = "school_user_account_fk"))
    private UserAccount userAccount;

    @NotNull(message = "School user status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccessStatus status = AccessStatus.ACTIVE;
}
