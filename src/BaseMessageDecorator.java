public abstract class BaseMessageDecorator implements BaseMessage {
    protected BaseMessage message;

    public BaseMessageDecorator(BaseMessage message) {
        this.message = message;
    }

    @Override
    public String getText() {
        return message.getText();
    }
}
