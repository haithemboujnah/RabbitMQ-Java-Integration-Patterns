package ConsumerPackage;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class MadridPOSConsumer {
    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("Madrid Consumer en attente...");

        channel.basicConsume("MadridQueue", true, (consumerTag, delivery) -> {
            String message = new String(delivery.getBody());
            System.out.println("MadridQueue : " + message);
        }, consumerTag -> {});
    }
}

