# Stock Exchange Matching Engine

A high-performance, multi-threaded stock market order matching engine built using Java.

## Features
- Producer–Consumer architecture
- Thread-safe order book
- Price-Time priority matching
- Concurrent order ingestion
- Real-time trade execution

## Tech Stack
- Java 17
- ExecutorService
- BlockingQueue
- ReentrantReadWriteLock
- Maven

## Architecture
Traders → BlockingQueue → MatchingEngine → OrderBook → Trades

## How to Run
```bash
mvn clean install
java -cp target/stock-exchange-simulator-1.0-SNAPSHOT.jar
