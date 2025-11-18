public class MinifiedMessage extends BaseMessageDecorator {

    public MinifiedMessage(BaseMessage message) {
        super(message);
    }

    @Override
    public String getText() {
        String original = super.getText();
        return original.replaceAll("\\s+", " ").trim();
    }
}
