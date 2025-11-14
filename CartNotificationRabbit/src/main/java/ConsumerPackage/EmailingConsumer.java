package ConsumerPackage;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class EmailingConsumer {
    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("emailQueue Consumer en attente...");

        channel.basicConsume("emailQueue", true, (consumerTag, delivery) -> {
            String message = new String(delivery.getBody());
            System.out.println("emailQueue : " + message);
        }, consumerTag -> {});
    }
}
