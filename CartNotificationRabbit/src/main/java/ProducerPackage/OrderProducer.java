package ProducerPackage;

import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class OrderProducer {
    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            String exchangeName = "carrExchange";
            channel.exchangeDeclare(exchangeName, BuiltinExchangeType.FANOUT, true);

            String message = "Nouvelle commande : 2025";

            channel.basicPublish(exchangeName, "", null, message.getBytes());
            System.out.println("Commande notifiée ");
        }
    }
}
