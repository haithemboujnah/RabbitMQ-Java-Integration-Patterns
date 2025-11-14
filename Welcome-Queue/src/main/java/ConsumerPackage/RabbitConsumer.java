package ConsumerPackage;

import com.rabbitmq.client.*;
import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class RabbitConsumer {
    public static void main(String[] args) throws IOException, TimeoutException {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("I'm waiting for new messages...\n");

        String queue_name = "Welcome-Queue";
        channel.basicConsume(queue_name, true, (consumerTag, message) -> {
            String receivedMessage = new String(message.getBody());
            System.out.println("A message has been received: \n" + receivedMessage + "\n");
        }, consumerTag -> {/* nothing */});
    }
}