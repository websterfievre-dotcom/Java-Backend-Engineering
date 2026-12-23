package ht.lekolpay.backend.enums;

import org.springframework.security.core.GrantedAuthority;

public enum RoleCode implements GrantedAuthority {
    SCHOOL_ADMIN,
    SECRETARY,
    CASHIER,
    TEACHER,
    STUDENT,
    GUARDIAN;

    @Override
    public String getAuthority() {
        return "ROLE_" + name();
    }
}
