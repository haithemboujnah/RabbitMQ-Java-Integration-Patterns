package ConfigPackage;

import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

public class BrokerConfigs {
    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            channel.exchangeDeclare("carrExchange", BuiltinExchangeType.FANOUT, true, false, null);

            channel.queueDeclare("emailQueue", true, false, false, null);
            channel.queueBind("emailQueue", "carrExchange", "");

            channel.queueDeclare("billingQueue", true, false, false, null);
            channel.queueBind("billingQueue", "carrExchange", "");

            channel.queueDeclare("loggingQueue", true, false, false, null);
            channel.queueBind("loggingQueue", "carrExchange", "");

            System.out.println("Configuration terminée!");
        }
    }
}