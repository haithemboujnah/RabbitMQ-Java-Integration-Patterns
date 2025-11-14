package ConsumerPackage;

import com.rabbitmq.client.*;
import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class StudentConsumer {
    public static void main(String[] args) throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("Student service waiting...");

        channel.basicConsume("studentQueue", true, (consumerTag, message) -> {
            String notification = new String(message.getBody());
            System.out.println("Student Notification: " + notification);
        }, consumerTag -> {});
    }
}