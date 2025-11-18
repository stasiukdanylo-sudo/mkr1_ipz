import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DatedMessage extends BaseMessageDecorator {

    public DatedMessage(BaseMessage message) {
        super(message);
    }

    @Override
    public String getText() {
        String time = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        return "[" + time + "] " + super.getText();
    }
}
