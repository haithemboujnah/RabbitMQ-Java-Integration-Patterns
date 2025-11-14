package ConsumerPackage;

import com.rabbitmq.client.*;
import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class TeacherConsumer {
    public static void main(String[] args) throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("Teacher service waiting...");

        channel.basicConsume("professorQueue", true, (consumerTag, message) -> {
            String notification = new String(message.getBody());
            System.out.println("Teacher Notification: " + notification);
        }, consumerTag -> {});
    }
}