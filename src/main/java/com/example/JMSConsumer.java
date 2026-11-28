package com.example;

import org.apache.activemq.ActiveMQConnectionFactory;

import javax.jms.Connection;
import javax.jms.MessageConsumer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;
import java.util.concurrent.CountDownLatch;

public class JMSConsumer {
    private static final String BROKER_URL = "tcp://localhost:61616";
    private static final String TOPIC_NAME = "TP7_TOPIC";

    public static void main(String[] args) throws Exception {
        ActiveMQConnectionFactory connectionFactory =
                new ActiveMQConnectionFactory(BROKER_URL);

        try (Connection connection = connectionFactory.createConnection()) {
            Session session = connection.createSession(
                    false, Session.AUTO_ACKNOWLEDGE);
            Topic topic = session.createTopic(TOPIC_NAME);
            MessageConsumer consumer = session.createConsumer(topic);
            CountDownLatch keepRunning = new CountDownLatch(1);

            consumer.setMessageListener(message -> {
                try {
                    if (message instanceof TextMessage) {
                        TextMessage textMessage = (TextMessage) message;
                        System.out.println("Message received: " + textMessage.getText());
                    } else {
                        System.out.println("Received a message that is not text.");
                    }
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
            });

            connection.start();
            System.out.println("JMS consumer is listening on topic " + TOPIC_NAME + ".");
            keepRunning.await();
        }
    }
}
