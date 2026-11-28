# TP7 - Asynchronous messaging with JMS and ActiveMQ

This Maven project demonstrates asynchronous message exchange using JMS and an
embedded Apache ActiveMQ broker.

## Requirements

- JDK 17 or newer
- Maven
- An IDE with Maven support (for example, VS Code with the Java extensions)

Maven downloads the ActiveMQ dependencies listed in `pom.xml`; a separate
ActiveMQ installation is not needed to run the embedded broker.

## Project classes

- `com.example.EmbeddedActiveMQ`: starts an embedded broker listening on port
  `61616`. Persistence is disabled.
- `com.example.JMSConsumer`: asynchronously subscribes to the `TP7_TOPIC` Topic
  and prints received text messages.
- `com.example.JMSProducer`: publishes a non-persistent text message to the same
  Topic. The default sender name is `Chahin Ellami`.

## Build

Open a terminal in the folder containing `pom.xml`, then run:

```powershell
mvn clean package
```

## Run and test

Run each class from the IDE in a separate terminal/run session, in this order:

1. Run `EmbeddedActiveMQ` once. Wait for `ActiveMQ broker started on port 61616.`
   Keep it running.
2. Run `JMSConsumer`. Wait for `JMS consumer is listening on topic TP7_TOPIC.`
3. Run `JMSProducer`.
4. Confirm the consumer prints the message sent by the producer.

Expected output includes:

```text
Message sent: Hello World! From: Chahin Ellami
Message received: Hello World! From: Chahin Ellami
```

The broker must only be started once at a time. If port `61616` is already in
use, a broker is likely already running; use that instance instead of launching
another one. Stop a running broker or consumer with `Ctrl+C` in its terminal.

The producer and consumer must use the same broker URL and Topic name. Since
this is a non-persistent Topic, start the consumer before sending a message.

## Screenshots and submission

Add screenshots of the running broker, producer, and consumer to this project
before submitting. Publish the project repository to GitHub and submit its link
through the ENT platform, as requested by the assignment.
