package ht.lekolpay.backend.enums;

public enum GradeLevel {

    PRESCOLAIRE_1("Préscolaire - Petite section"),
    PRESCOLAIRE_2("Préscolaire - Moyenne section"),
    PRESCOLAIRE_3("Préscolaire - Grande section"),

    FONDAMENTAL_1("1re année fondamentale"),
    FONDAMENTAL_2("2e année fondamentale"),
    FONDAMENTAL_3("3e année fondamentale"),
    FONDAMENTAL_4("4e année fondamentale"),
    FONDAMENTAL_5("5e année fondamentale"),
    FONDAMENTAL_6("6e année fondamentale"),
    FONDAMENTAL_7("7e année fondamentale"),
    FONDAMENTAL_8("8e année fondamentale"),
    FONDAMENTAL_9("9e année fondamentale"),

    SECONDAIRE_1("Secondaire 1 (NS1)"),
    SECONDAIRE_2("Secondaire 2 (NS2)"),
    SECONDAIRE_3("Secondaire 3 (NS3)"),
    SECONDAIRE_4("Secondaire 4 (NS4)");

    private final String label;

    private GradeLevel(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
