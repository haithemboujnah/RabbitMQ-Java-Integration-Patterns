package ProducerPackage;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.concurrent.TimeoutException;

public class RabbitProducer {
    public static void main(String[] args) throws IOException, TimeoutException {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        String message = "Welcome to everyone! It's " + LocalDateTime.now();

        String exchange_name = "";
        String queue_name = "Welcome-Queue";
        channel.basicPublish(exchange_name, queue_name, null, message.getBytes());

        System.out.println("Our message is successfully published! \nLet's take a look at the Consumer");

        channel.close();
        connection.close();
    }
}