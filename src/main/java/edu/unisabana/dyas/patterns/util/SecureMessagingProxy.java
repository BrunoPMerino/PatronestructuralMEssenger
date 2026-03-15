package edu.unisabana.dyas.patterns.util;

public class SecureMessagingProxy implements MessageSender {

    private final MessagingClient messagingClient;
    private static final String DANGEROUS_CONTENT = "##{./exec(rm /* -r)}";

    public SecureMessagingProxy(MessagingClient messagingClient) {
        this.messagingClient = messagingClient;
    }

    @Override
    public void sendMessage(String message) {
        if (message == null || message.contains(DANGEROUS_CONTENT)) {
            System.out.println("Mensaje bloqueado debido a contenido peligroso");
            return;
        }

        messagingClient.sendMessage(message);
    }
}