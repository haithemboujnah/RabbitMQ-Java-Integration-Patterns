package ConsumerPackage;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class LoggingConsumer {
    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("loggingQueue Consumer en attente...");

        channel.basicConsume("loggingQueue", true, (consumerTag, delivery) -> {
            String message = new String(delivery.getBody());
            System.out.println("loggingQueue : " + message);
        }, consumerTag -> {});
    }
}

