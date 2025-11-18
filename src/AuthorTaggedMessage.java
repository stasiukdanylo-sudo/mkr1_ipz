public class AuthorTaggedMessage extends BaseMessageDecorator {

    public AuthorTaggedMessage(BaseMessage message) {
        super(message);
    }

    @Override
    public String getText() {
        return super.getText() + " (Author: Stasiuk Danylo)";
    }
}
