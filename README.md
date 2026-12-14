# COMP301 – gRPC Product Service

- Name: İrem Çelik
- Student number: 20231602034
- Course / assignment: COMP301 – gRPC Product Service Laboratory

## Prerequisites

- JDK 21
- Maven 3.9.x (check with `java -version` and `mvn -version`)
- gRPC Java `1.86.0` and Protocol Buffers `3.25.9` (already set in `pom.xml`)
- No database, Spring Boot or Docker is needed.

## Build

```bash
mvn clean compile
```

This generates the Protobuf and gRPC classes under `target/generated-sources/` and compiles the project.

## Run

Open two terminals in the project root.

**Terminal 1 – server**

```bash
mvn exec:java -Dexec.mainClass="com.example.product.server.ProductServer"
```

**Terminal 2 – client**

```bash
mvn exec:java -Dexec.mainClass="com.example.product.client.ProductClient"
```

## Host and port

The server runs on `localhost:9090`. The client connects to `localhost:9090`.

## Deadline test

The client calls `GetProduct` with a 2 second deadline. The delay is off by default. To test it, start the server like this (GetProduct waits 3 seconds):

```bash
mvn exec:java -Dexec.mainClass="com.example.product.server.ProductServer" -Ddelay=true
```

Then run the client. It prints `DEADLINE_EXCEEDED`.

## Serialization output

```text
08 96 01
Decoded productId: 150
Decoded ID is 150: true
```

## Incomplete features

None.
