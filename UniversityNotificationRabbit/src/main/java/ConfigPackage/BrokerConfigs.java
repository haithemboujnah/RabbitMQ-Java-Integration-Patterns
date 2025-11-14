package ConfigPackage;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class BrokerConfigs {
    public static void main(String[] args) throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.exchangeDeclare("universityExchange", "direct");

        channel.queueDeclare("studentQueue", false, false, false, null);
        channel.queueBind("studentQueue", "universityExchange", "student");

        channel.queueDeclare("professorQueue", false, false, false, null);
        channel.queueBind("professorQueue", "universityExchange", "teacher");

        channel.queueDeclare("adminQueue", false, false, false, null);
        channel.queueBind("adminQueue", "universityExchange", "admin");

        System.out.println("queues configured");

        channel.close();
        connection.close();
    }
}