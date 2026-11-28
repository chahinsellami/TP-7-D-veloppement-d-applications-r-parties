package com.example;

import org.apache.activemq.broker.BrokerService;

public class EmbeddedActiveMQ {
    public static void main(String[] args) throws Exception {
        BrokerService broker = new BrokerService();
        broker.setPersistent(false);
        broker.addConnector("tcp://0.0.0.0:61616");
        broker.start();

        System.out.println("ActiveMQ broker started on port 61616.");
        broker.waitUntilStopped();
    }
}
