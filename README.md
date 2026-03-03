Enhanced Crypto & Stock Trading Simulator
A robust, event-driven Java application that simulates a dynamic financial market. This project models an exchange where automated trading bots buy and sell stocks and cryptocurrencies under varying market conditions (Bull, Bear, Crash, etc.).

It demonstrates advanced Object-Oriented Programming (OOP) principles, including polymorphism, inheritance, interfaces, and custom exception handling, all driven by a custom event timeline engine.

✨ Features
Dynamic Market Exchange: Simulates a live market with fluctuating prices influenced by global volatility and specific market conditions.

Diverse Asset Classes: Supports both traditional equities (Stock) and digital assets (Crypto), demonstrating hierarchical inheritance.

Pluggable Trading Strategies: Bots use the Strategy Design Pattern, allowing them to dynamically swap trading logic (e.g., ValueStrategy, MomentumStrategy, RiskTakerStrategy).

Event-Driven Engine: A customized SimulationEngine processes a queue of chronological events, including PriceChangeEvent, TradeEvent, NewsEvent, and MarketCrashEvent.

Custom Exception Handling: Robust error management using custom checked exceptions like InsufficientFundsException and MarketClosedException.

Detailed Reporting: Generates daily summaries and a final performance ranking of all trading bots.

🏗️ Architecture & OOP Concepts Demonstrated
This project is heavily structured around core software engineering principles:

Abstraction: Asset, Trader, and Event act as abstract blueprints, forcing subclasses to implement specific behaviors while hiding complex background logic.

Interfaces: The Strategy interface decouples the "Actor" (BotTrader) from the "Algorithm" (the trading logic), allowing for highly modular code.

Inclusion Polymorphism: The Exchange and SimulationEngine interact with generic Asset and Trader types, allowing the system to handle any specific subclass (Stock, Crypto, ConservativeTrader) seamlessly.

Encapsulation: All financial data (like a Trader's cash or an Asset's price) is tightly protected using private fields and controlled via getter/setter methods.

📂 Class Hierarchy Overview
Assets: Asset (Abstract) ➔ Stock, Crypto

Actors: Trader (Abstract) ➔ BotTrader, ConservativeTrader

Algorithms: Strategy (Interface) ➔ RandomStrategy, ValueStrategy, MomentumStrategy, RiskTakerStrategy

Timeline: Event (Abstract) ➔ TradeEvent, NewsEvent, MarketCrashEvent, DailySummaryEvent

🚀 Getting Started
Prerequisites
Java Development Kit (JDK) 8 or higher installed.

Installation & Execution
Clone the repository:

Bash
git clone https://github.com/YourUsername/TradingSimulator.git
Navigate to the project directory:

Bash
cd TradingSimulator
Compile the Java files:

Bash
javac *.java
Run the simulation:

Bash
java Main
⚙️ Customizing the Simulation
You can easily tweak the simulation parameters in the Main.java file using the SimulationConfiguration object:

Java
SimulationConfiguration config = new SimulationConfiguration();
config.setSimulationDays(10);                // Length of the simulation
config.setInitialCondition(MarketCondition.BEAR_MARKET);
config.setInitialVolatility(1.3);            // How wildly prices swing
config.setNewsEnabled(true);                 // Enable random news events
config.setNewsFrequency(0.4);                // 40% chance of news per day
config.setMarketCrashProbability(0.1);       // 10% chance of a market crash
📊 Sample Output
Plaintext
=== STARTING CUSTOMIZABLE SIMULATION ===

------------------------------------------------------------
                   DAY 1 TRADING
------------------------------------------------------------
Tick 1: Market prices updated (range: -2.0% to 5.0%)

 Trading Session - Tick 2
SafeBot BOUGHT $10000 worth of assets
Momentumbot BOUGHT $9000 worth of assets

 BREAKING NEWS - Tick 3: Major tech company reports earnings beat expectations!
Tick 4: Market prices updated (range: -2.0% to 6.0%)

End Of The Day 1 Summary
...
