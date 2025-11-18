public class Main {
    public static void main(String[] args) {
        BaseMessage msg = new PlainMessage("Modulna kontrolna robota 1");
        System.out.println("Original: " + msg.getText());

        msg = new MinifiedMessage(msg);
        System.out.println("After compression: " + msg.getText());

        msg = new CipherMessage(msg);
        System.out.println("After encryption: " + msg.getText());

        msg = new DatedMessage(msg);
        System.out.println("After adding timestamp: " + msg.getText());

        msg = new AuthorTaggedMessage(msg);
        System.out.println("After adding author: " + msg.getText());
    }
}
