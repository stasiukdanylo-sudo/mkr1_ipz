public class CipherMessage extends BaseMessageDecorator {

    public CipherMessage(BaseMessage message) {
        super(message);
    }

    @Override
    public String getText() {
        String original = super.getText();
        StringBuilder result = new StringBuilder();

        for (char c : original.toCharArray()) {
            result.append((char)(c + 1));
        }
        return result.toString();
    }
}
