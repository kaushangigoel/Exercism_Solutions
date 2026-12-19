
public enum LogLevel {

    // Each enum constant stores:
    // 1. Its three-letter abbreviation
    // 2. Its corresponding integer value

    TRACE("TRC", 1),
    DEBUG("DBG", 2),
    INFO("INF", 4),
    WARNING("WRN", 5),
    ERROR("ERR", 6),
    FATAL("FTL", 42),
    UNKNOWN("", 0);

    // Fields to store abbreviation and numeric value
    private final String abbreviation;
    private final int levelInteger;

    // Constructor: initializes the fields for each enum constant
    LogLevel(String abbreviation, int levelInteger) {
        this.abbreviation = abbreviation;
        this.levelInteger = levelInteger;
    }

    // Getter: returns the numeric value of the log level
    public int getLogLevelInteger() {
        return levelInteger;
    }

    // Converts a three-letter abbreviation into its enum constant
    public static LogLevel fromAbbreviation(String abbreviation) {

        // values() returns all available enum constants
        for (LogLevel logLevel : values()) {
            // Compare the given abbreviation with each enum abbreviation
            if (logLevel.abbreviation.equals(abbreviation)) 
                return logLevel;
        }

        // If no match is found, return UNKNOWN
        return UNKNOWN;
    }
}

