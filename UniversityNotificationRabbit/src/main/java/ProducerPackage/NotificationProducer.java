package ProducerPackage;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class NotificationProducer {
    public static void main(String[] args) throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        String exchangeName = "universityExchange";

        String[] rout = {"student", "teacher", "admin"};
        String[] messages = new String[]{"examens","réunions","inscriptions"};

        for (int i = 0; i < rout.length; i++) {
            channel.basicPublish(exchangeName, rout[i], null, messages[i].getBytes());
        }

        System.out.println("Messages Sent");

        channel.close();
        connection.close();
    }
}