public class PlainMessage implements BaseMessage {
    private String text;

    public PlainMessage(String text) {
        this.text = text;
    }

    @Override
    public String getText() {
        return text;
    }
}
