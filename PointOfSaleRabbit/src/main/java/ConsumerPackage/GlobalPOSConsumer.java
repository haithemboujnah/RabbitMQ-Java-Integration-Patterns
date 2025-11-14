package ConsumerPackage;

import com.rabbitmq.client.*;
import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class GlobalPOSConsumer {
    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("allQueue Consumer en attente...");

        channel.basicConsume("allQueue", true, (consumerTag, delivery) -> {
            String message = new String(delivery.getBody());
            System.out.println("allQueue : " + message);
        }, consumerTag -> {});
    }
}

