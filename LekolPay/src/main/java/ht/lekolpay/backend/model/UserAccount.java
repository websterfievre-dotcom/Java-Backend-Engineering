package ht.lekolpay.backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import ht.lekolpay.backend.enums.AccessStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.Locale;

@Getter
@Setter
@Entity
@Table(name = "user_account", uniqueConstraints =
        @UniqueConstraint(name = "unique_user_account_email", columnNames = "email"))
@SequenceGenerator(name = "seq_user_account", sequenceName = "seq_user_account",
        allocationSize = 1, initialValue = 1)
public class UserAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_user_account")
    private Long id;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    @Column(nullable = false)
    private String email;

    // Store only a password hash, never the original password.
    @JsonIgnore
    @NotBlank(message = "Password hash is required")
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @NotNull(message = "Account status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccessStatus status = AccessStatus.ACTIVE;

    // Store hashes of tokens, not the original credentials.
    @JsonIgnore
    @Column(name = "session_token_hash", length = 64)
    private String sessionTokenHash;

    @JsonIgnore
    @Column(name = "refresh_token_hash", length = 64)
    private String refreshTokenHash;

    @JsonIgnore
    @NotNull(message = "Failed login attempts must be specified")
    @Min(value = 0, message = "Failed login attempts cannot be negative")
    @Column(name = "failed_login_attempts", nullable = false)
    private Integer failedLoginAttempts = 0;

    @JsonIgnore
    @Column(name = "locked_until")
    private Instant lockedUntil;

    public void setEmail(String email) {
        this.email = email == null ? null : email.strip().toLowerCase(Locale.ROOT);
    }
}
