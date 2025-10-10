package singleton.loggerExample;

public class ConsoleOutput implements LoggerOutput{
    @Override
    public void write(String msg) {
        System.out.println(msg);
    }
}
