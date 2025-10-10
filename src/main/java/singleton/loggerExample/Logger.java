package singleton.loggerExample;

public class Logger {
    public static volatile Logger LOGGER_INSTANCE;
    private LogLevel currentLevel= LogLevel.INFO;
    private LoggerOutput loggerOutput;

    private Logger (LoggerOutput loggerOutput){
      this.loggerOutput= loggerOutput;
    }

    public static Logger getInstance(LoggerOutput loggerOutput){
        // with double check locking
        if(LOGGER_INSTANCE==null){
            synchronized(Logger.class) {
                if(LOGGER_INSTANCE == null){
                    LOGGER_INSTANCE = new Logger(loggerOutput);
                }
            }
        }
        return LOGGER_INSTANCE;
    }

    public void debug(String msg){
        log(LogLevel.DEBUG, msg);
    }

    public void info(String msg){
        log(LogLevel.INFO, msg);
    }

    public void error(String msg){
        log(LogLevel.ERROR, msg);
    }

    public void warn(String msg){
        log(LogLevel.WARN, msg);
    }

    private void log(LogLevel logLevel, String msg) {
        if(shouldLog(logLevel)){
            loggerOutput.write(msg);
        }
    }

    private boolean shouldLog(LogLevel logLevel) {
        return logLevel.ordinal()>=currentLevel.ordinal();
    }
    public void setLevel(LogLevel level) {
        this.currentLevel = level;
    }

    public void setOutput(LoggerOutput output) {
        this.loggerOutput = output;
    }

}
