interface Message {
    void process();
}

class PlainTextMessage implements Message {
    public void process() {
System.out.println("Base message.");    }
}

abstract class MessageDecorator implements Message {
    protected Message message;

    public MessageDecorator(Message message) {
        this.message = message;
    }
}

class EncryptedMessage extends MessageDecorator {
    public EncryptedMessage(Message message) {
        super(message);
    }

    public void process() {
System.out.print("Encryption layer: ");        message.process();
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("Program started..."); // DEBUG LINE

        Message msg1 = new PlainTextMessage();
        msg1.process();

        Message msg2 = new EncryptedMessage(new PlainTextMessage());
        msg2.process();
    }

}