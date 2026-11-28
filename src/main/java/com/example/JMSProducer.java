package com.example;

import org.apache.activemq.ActiveMQConnectionFactory;

import javax.jms.Connection;
import javax.jms.DeliveryMode;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

public class JMSProducer {
    private static final String BROKER_URL = "tcp://localhost:61616";
    private static final String TOPIC_NAME = "TP7_TOPIC";

    public static void main(String[] args) throws Exception {
        ActiveMQConnectionFactory connectionFactory =
                new ActiveMQConnectionFactory(BROKER_URL);

        try (Connection connection = connectionFactory.createConnection()) {
            connection.start();

            try (Session session = connection.createSession(
                    true, Session.AUTO_ACKNOWLEDGE)) {
                Topic topic = session.createTopic(TOPIC_NAME);
                MessageProducer producer = session.createProducer(topic);
                producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);

                String sender = args.length == 0 ? "Chahin Ellami" : String.join(" ", args);
                TextMessage message =
                        session.createTextMessage("Hello World! From: " + sender);
                producer.send(message);
                session.commit();
                producer.close();

                System.out.println("Message sent: " + message.getText());
            }
        }
    }
}
