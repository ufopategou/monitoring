package ufo.poc.monitoring.generateur_cb.service_generate_cb.model;

public enum GenerationEventCode {

    CARD_GENERATION_OK( "CARD-000",
            "SUCCESS"),
    INVALID_BIN( "CARD-001",
            "ERROR"),
    DUPLICATE_CAR(    "CARD-002",
            "WARNING"),
    GENERATION_TIMEOUT("CARD-003",
            "ERROR"
    ),
    FRAUD_SUSPECTED( "CARD-004",
            "CRITICAL");

    private final String code;
    private final String category;


    GenerationEventCode(String code,
                        String category) {

        this.code = code;
        this.category = category;
    }

    public String getCode() {
        return code;
    }

    public String getCategory() {
        return category;
    }


}
