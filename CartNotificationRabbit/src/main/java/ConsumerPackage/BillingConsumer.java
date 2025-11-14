package ConsumerPackage;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class BillingConsumer {
    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("billingQueue Consumer en attente...");

        channel.basicConsume("billingQueue", true, (consumerTag, delivery) -> {
            String message = new String(delivery.getBody());
            System.out.println("billingQueue : " + message);
        }, consumerTag -> {});
    }
}
