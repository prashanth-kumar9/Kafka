# Kafka Producer and Consumer

A Spring Boot application demonstrating Apache Kafka integration with producer and consumer implementations using Spring Kafka framework.

## 📋 Project Overview

This project implements a simple yet functional Kafka-based messaging system with:
- **Kafka Producer**: Sends messages to a Kafka topic
- **Kafka Consumer**: Listens and consumes messages from the Kafka topic
- **REST API**: Exposes endpoints to send messages
- **Spring Boot Integration**: Leverages Spring Boot 4.1.0 and Spring Kafka

## 🏗️ Project Structure

```
Controller/
├── src/main/java/prepare/start/Controller/
│   ├── ControllerApplication.java          # Spring Boot Main Application
│   ├── KafkaConfig.java                    # Kafka Configuration
│   ├── Entity/
│   │   └── Employee.java                   # Employee Entity Model
│   ├── Kafka/
│   │   ├── KafkaProducer.java             # Kafka Message Producer
│   │   └── KafkaConsumer.java             # Kafka Message Consumer
│   └── restctrl/
│       └── MessageController.java          # REST API Controller
├── src/main/resources/
│   └── application.properties              # Application Configuration
├── pom.xml                                 # Maven Configuration
├── mvnw                                    # Maven Wrapper Script
└── mvnw.cmd                                # Maven Wrapper Script (Windows)
```

## 🔧 Technologies & Dependencies

- **Java**: Version 21
- **Spring Boot**: 4.1.0
- **Spring Kafka**: Latest (managed by Spring Boot)
- **Spring Web MVC**: For REST endpoints
- **Maven**: Build tool
- **Apache Kafka**: Message broker

### Key Dependencies (from pom.xml)

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-webmvc</artifactId>
</dependency>

<dependency>
    <groupId>org.springframework.kafka</groupId>
    <artifactId>spring-kafka</artifactId>
</dependency>

<dependency>
    <groupId>prepare.kafka</groupId>
    <artifactId>Message</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

## 📦 Core Components

### 1. **ControllerApplication.java**
Main entry point of the Spring Boot application. Initializes the application and demonstrates basic employee data.

```java
@SpringBootApplication
public class ControllerApplication {
    public static void main(String[] args) {
        SpringApplication.run(ControllerApplication.class, args);
    }
}
```

### 2. **KafkaConfig.java**
Configuration class for Kafka Producer setup with custom serialization settings.

**Features:**
- Creates a `ProducerFactory` bean with String key-value serialization
- Configures Kafka bootstrap server (localhost:9092)
- Provides `KafkaTemplate` bean for sending messages

### 3. **KafkaProducer.java**
Service class responsible for publishing messages to Kafka topics.

**Methods:**
- `sendMessage(String message)`: Sends a message to the configured Kafka topic

**Properties:**
- Topic name: Read from `kafka.topic.name` configuration
- Uses injected `KafkaTemplate<String, String>`

### 4. **KafkaConsumer.java**
Service class that listens to Kafka messages using `@KafkaListener` annotation.

**Features:**
- Listens to the topic defined in `kafka.topic.name`
- Consumer group ID: `employee-group`
- Auto-offset-reset: `earliest`

### 5. **MessageController.java**
REST API controller for sending messages via HTTP endpoints.

**Endpoints:**
- `POST /kafka/send?message={message}` - Send a message to Kafka

**Response:**
- Returns: "Message Sent Successfully" on success

### 6. **Employee.java**
Entity class representing an Employee model.

**Fields:**
- `emp_id`: Employee ID
- `name`: Employee Name
- `department`: Employee Department

## ⚙️ Configuration

### Application Properties (application.properties)

```properties
# Server Configuration
spring.application.name=Controller
server.port=8080

# Kafka Bootstrap Server
spring.kafka.bootstrap-servers=localhost:9092
kafka.topic.name=demoTopic

# Producer Configuration
spring.kafka.producer.key-serializer=org.apache.kafka.common.serialization.StringSerializer
spring.kafka.producer.value-serializer=org.springframework.kafka.support.serializer.JsonSerializer

# Consumer Configuration
spring.kafka.consumer.group-id=employee-group
spring.kafka.consumer.auto-offset-reset=earliest
spring.kafka.consumer.key-deserializer=org.apache.kafka.common.serialization.StringDeserializer
spring.kafka.consumer.value-deserializer=org.springframework.kafka.support.serializer.JsonDeserializer
```

## 🚀 Getting Started

### Prerequisites

1. **Java 21** or higher
2. **Apache Kafka** running locally (or accessible at `localhost:9092`)
3. **Maven** (or use the included Maven wrapper)

### Setting Up Kafka

1. Download and extract Apache Kafka
2. Start Zookeeper:
   ```bash
   bin/zookeeper-server-start.sh config/zookeeper.properties
   ```

3. Start Kafka Server:
   ```bash
   bin/kafka-server-start.sh config/server.properties
   ```

4. Create the topic:
   ```bash
   bin/kafka-topics.sh --create --topic demoTopic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
   ```

### Building the Application

Using Maven wrapper:

```bash
cd Controller
./mvnw clean install
```

Or with installed Maven:

```bash
cd Controller
mvn clean install
```

### Running the Application

Using Maven wrapper:

```bash
./mvnw spring-boot:run
```

Or with installed Maven:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📡 API Usage

### Send Message to Kafka Topic

**Request:**
```bash
curl -X POST "http://localhost:8080/kafka/send?message=Hello%20Kafka"
```

**Response:**
```
Message Sent Successfully
```

### Verify Consumer Output

Check the application console to see consumed messages:
```
Received Message : Hello Kafka
```

## 📝 Example Workflow

1. **Start the application** on `localhost:8080`
2. **Send a POST request** to `/kafka/send` with a message parameter
3. **Producer** publishes the message to the `demoTopic` Kafka topic
4. **Consumer** automatically receives and processes the message
5. **Console output** displays both sent and received messages

## 🔄 Message Flow

```
HTTP Request → MessageController → KafkaProducer → Kafka Topic → KafkaConsumer → Console Output
```

## 📊 Kafka Configuration Breakdown

| Configuration | Value | Description |
|---|---|---|
| Bootstrap Server | localhost:9092 | Kafka broker address |
| Topic | demoTopic | Message topic name |
| Consumer Group | employee-group | Consumer group identifier |
| Auto Offset Reset | earliest | Consume from beginning if no offset |
| Key Serializer | StringSerializer | Serialize message keys as strings |
| Value Serializer | JsonSerializer | Serialize message values as JSON |

## 🛠️ Troubleshooting

### Issue: Connection refused at localhost:9092
**Solution:** Ensure Kafka server is running on port 9092

### Issue: Topic not found
**Solution:** Create the `demoTopic` using the Kafka CLI command provided above

### Issue: Consumer not receiving messages
**Solution:** Verify the topic name matches in both producer and configuration files (should be `demoTopic`)

## 📚 Additional Resources

- [Apache Kafka Documentation](https://kafka.apache.org/documentation/)
- [Spring Kafka Documentation](https://docs.spring.io/spring-kafka/docs/current/reference/html/)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)

## 📄 License

This project is open source and available under the MIT License.

## 👤 Author

Prashanth Kumar (prashanth-kumar9)

## 🤝 Contributing

Contributions are welcome! Please feel free to submit pull requests or open issues for bugs and feature requests.

---

**Note:** This is a demonstration project for learning Kafka integration with Spring Boot. For production use, consider adding error handling, logging, and security configurations.
