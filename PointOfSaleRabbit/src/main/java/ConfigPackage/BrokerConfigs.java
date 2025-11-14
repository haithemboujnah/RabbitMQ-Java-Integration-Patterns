package ConfigPackage;

import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class BrokerConfigs {
    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            channel.exchangeDeclare("POSExchange", BuiltinExchangeType.TOPIC, true, false, null);

            channel.queueDeclare("TunisiaQueue", true, false, false, null);
            channel.queueBind("TunisiaQueue", "POSExchange", "tunisia.*.sale");

            channel.queueDeclare("MadridQueue", true, false, false, null);
            channel.queueBind("MadridQueue", "POSExchange", "*.madrid.*");

            channel.queueDeclare("allQueue", true, false, false, null);
            channel.queueBind("allQueue", "POSExchange", "*.*.stock");

            System.out.println("allqueue");
        }
    }
}
