
public class LogLine {

    private final LogLevel logLevel;
    private final String logMessage;

    public LogLine(String logLine) {

        // Extract the three-letter log level
        String abbreviation = logLine.substring(1, 4);
        // Convert abbreviation into enum
        this.logLevel = LogLevel.fromAbbreviation(abbreviation);
        // Extract the message after "]: "
        this.logMessage = logLine.substring(7);
    }

    public LogLevel getLogLevel() {
        return logLevel;
    }

    // Return shortened log format
    public String getOutputForShortLog() {
        return logLevel.getLogLevelInteger() + ":" + logMessage;
    }
}
