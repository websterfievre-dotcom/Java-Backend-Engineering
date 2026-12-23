package ht.lekolpay.backend.enums;

public enum PersonType {
    STUDENT("Student"),
    STAFF("Staff"),
    GUARDIAN("Guardian"),
    TEACHER("Teacher");

    private final String label;

    private PersonType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
