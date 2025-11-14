package ProducerPackage;


import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.concurrent.TimeoutException;

public class POSProducer {
    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            String[] rout = {
                    "tunisia.sousse.sale",
                    "spain.madrid.stock",
                    "spain.madrid.stock",
                    "tunisia.mahdia.sale",
                    "spain.madrid.refund"
            };

            for (String routingKey : rout) {
                String message = "Message : " + routingKey + " - " + LocalDateTime.now();
                channel.basicPublish("POSExchange", routingKey, null, message.getBytes());
                System.out.println("Message : " + routingKey);
            }
        }
    }
}