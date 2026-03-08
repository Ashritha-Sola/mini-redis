MiniRedis

MiniRedis is a lightweight Redis-inspired in-memory database server implemented in Java. It supports concurrent client connections over TCP, command-based interaction, key expiration, pub/sub messaging, persistence snapshots, and basic replication.

The project demonstrates core backend systems concepts such as networking, concurrency, storage engines, and distributed system fundamentals.


Overview

MiniRedis is designed as a simplified version of Redis to explore how high-performance in-memory databases work internally.

It implements:

    • a TCP server that accepts multiple concurrent clients

    • a command-based architecture similar to Redis

    • an in-memory key-value store

    • key expiration (TTL)

    • publish–subscribe messaging

    • snapshot persistence

    • master–replica replication

    • benchmarking tools

The goal of this project is educational: to understand how real-world databases manage networking, concurrency, and data storage.


Architecture

The system is organized into modular components that separate networking, command execution, and data storage.

    Client
        ↓
    TCP Server
        ↓
    Thread Pool
        ↓
    Connection Handler
        ↓
    Command Registry
        ↓
    Command Modules
        ↓
    Storage Engine
        ↓
    Subsystems
    • TTL Engine
    • Persistence
    • Pub/Sub
    • Replication


Component Responsibilities

Server Layer
Handles networking and client connections.

    • RedisServer – TCP server and connection acceptor
    • ConnectionHandler – processes client commands

Command Layer
Implements the command architecture.

    • Command – command interface
    • CommandParser – command registry and lookup
    • Command implementations (SET, GET, DEL, etc.)

Storage Layer
Manages in-memory data and expiration logic.

    • KeyValueStore – main in-memory storage
    • TTL handling for key expiration


Subsystems

PersistenceManager
Periodically saves database snapshots to disk.

PubSubManager
Handles channel subscriptions and message distribution.

ReplicationManager
Replicates write operations to replica nodes.


Features

Networking
    • TCP server for client communication
    • multi-client support using a thread pool
    • command-based request processing

Data Storage
    • in-memory key-value database
    • thread-safe storage using ConcurrentHashMap

Expiration
    • TTL-based key expiration
    • automatic cleanup during access

Persistence
    •periodic database snapshots
    • stored in a local dump file

Pub/Sub Messaging
    • channel subscription
    • message publishing
    • event-driven message delivery

Replication
    • master → replica synchronization
    • write commands replicated across nodes

Benchmarking
    • performance testing client
    • measures requests per second


Supported Commands

PING
SET key value
SET key value EX seconds
GET key
DEL key
SUBSCRIBE channel
PUBLISH channel message
REPLICAOF

Example usage

SET name ash
GET name
SET temp value EX 5
DEL name
SUBSCRIBE news
PUBLISH news hello

Project Structure
kvstore
 ├ Main.java
 ├ config
 │   └ ServerConfig.java
 ├ server
 │   ├ RedisServer.java
 │   └ ConnectionHandler.java
 ├ commands
 │   ├ Command.java
 │   ├ CommandParser.java
 │   ├ PingCommand.java
 │   ├ SetCommand.java
 │   ├ GetCommand.java
 │   ├ DelCommand.java
 │   ├ PublishCommand.java
 │   ├ SubscribeCommand.java
 │   └ ReplicaOfCommand.java
 ├ storage
 │   ├ KeyValueStore.java
 │   ├ PersistenceManager.java
 │   └ PubSubManager.java
 ├ replication
 │   └ ReplicationManager.java
 ├ client
 │   └ BenchmarkClient.java
 └ util
     └ Logger.java


Running the Server

Compile the project:
javac -d out (Get-ChildItem -Recurse -Filter *.java src\main\java | ForEach-Object { $_.FullName })

Start the server:
java -cp out kvstore.Main


Running the Benchmark

Run the benchmark client to measure performance:
java -cp out kvstore.client.BenchmarkClient

Example output:
Requests: 10000
Time(ms): 420
Requests/sec: 23809


Replication

MiniRedis supports simple master–replica replication.
Replica servers register with the master and receive all write operations.

Example workflow

1. Start master server
2. Start replica server
3. Register replica using the REPLICAOF command

All SET and DEL commands executed on the master are replicated to the replica.


Design Goals

This project focuses on learning key backend engineering concepts:

    • TCP networking
    • concurrent request handling
    • modular command architecture
    • in-memory storage engines
    • message distribution systems
    • persistence strategies
    • distributed system replication


Future Improvements

Potential enhancements include:

    • full RESP protocol support
    • additional Redis data structures (lists, sets)
    • clustering support
    • transaction support
    • asynchronous replication
    • better persistence strategies


Technologies Used

Java
TCP networking
ExecutorService (thread pools)
ConcurrentHashMap
Object serialization for persistence