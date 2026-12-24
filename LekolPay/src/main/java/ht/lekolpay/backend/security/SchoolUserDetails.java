package ht.lekolpay.backend.security;

import com.fasterxml.jackson.annotation.JsonIgnore;
import ht.lekolpay.backend.enums.AccessStatus;
import ht.lekolpay.backend.enums.RoleCode;
import ht.lekolpay.backend.model.SchoolUser;
import ht.lekolpay.backend.model.UserAccount;
import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Instant;
import java.util.List;

public class SchoolUserDetails implements UserDetails, CredentialsContainer {

    private static final long serialVersionUID = 1L;

    private final Long schoolId;
    private final String email;
    private transient String passwordHash;
    private final List<RoleCode> roles;
    private final boolean enabled;
    private final Instant lockedUntil;

    // The authentication service must load roles only for the selected SchoolUser.
    public SchoolUserDetails(SchoolUser schoolUser, List<RoleCode> roles) {
        UserAccount account = schoolUser.getUserAccount();
        this.schoolId = schoolUser.getSchool().getId();
        this.email = account.getEmail();
        this.passwordHash = account.getPasswordHash();
        this.roles = List.copyOf(roles);
        this.enabled = account.getStatus() == AccessStatus.ACTIVE
                && schoolUser.getStatus() == AccessStatus.ACTIVE;
        this.lockedUntil = account.getLockedUntil();
    }

    @Override
    public String getUsername() {
        return email;
    }

    @JsonIgnore
    @Override
    public String getPassword() {
        return passwordHash;
    }

    @Override
    public List<RoleCode> getAuthorities() {
        return roles;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public boolean isAccountNonLocked() {
        return lockedUntil == null || !Instant.now().isBefore(lockedUntil);
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    public boolean isAdmin() {
        return roles.contains(RoleCode.SCHOOL_ADMIN);
    }

    public Long getSchoolId() {
        return schoolId;
    }

    @Override
    public void eraseCredentials() {
        passwordHash = null;
    }
}
