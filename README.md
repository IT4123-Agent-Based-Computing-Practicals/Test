# 🤖 JADE Multi-Agent System - Client-Server Communication

A simple JADE (Java Agent DEvelopment Framework) application demonstrating client-server communication between multiple agents using the Directory Facilitator (DF) service.

## 📋 Overview

This project implements a multi-agent system with:

- **🖥️ ServerAgent**: Provides information about movies and available seats
- **👤 ClientAgent**: Requests and receives movie information from the server

The agents communicate using FIPA ACL (Agent Communication Language) messages and discover each other through JADE's Directory Facilitator service.

## ✅ Prerequisites

- ☕ Java Development Kit (JDK) 8 or higher
- 📚 JADE library (`jade.jar`) - Download from [JADE official website](http://jade.tilab.com/)

## 📁 Project Structure

```
test3/
├── ServerAgent.java       # Server agent implementation
├── ClientAgent.java       # Client agent implementation
├── README.md             # This file
├── APDescription.txt     # JADE platform description (auto-generated)
└── MTPs-Main-Container.txt  # Message Transport Protocol info (auto-generated)
```

## 📄 File Descriptions

### 🖥️ ServerAgent.java

Implements a server agent that:

- Registers itself with the DF as a "ServerAgent" service
- Runs a cyclic behaviour to continuously listen for requests
- Responds to "Seats" requests with available seat numbers (1,2,3,4,5)
- Responds to other requests (e.g., "Movies") with movie titles (Harry Potter, SpiderMan)

### 👤 ClientAgent.java

Implements a client agent that:

- Searches for available ServerAgent instances using DF
- Sends a REQUEST message asking for "Movies"
- Receives and displays the movie list from the server
- Uses a OneShot behaviour (executes once and terminates)

## 🔨 How to Compile

Open a terminal/command prompt in the project directory and run:

```bash
javac -cp "jade.jar;." ServerAgent.java ClientAgent.java
```

**Note**: On Linux/Mac, use colon (`:`) instead of semicolon (`;`):

```bash
javac -cp "jade.jar:." ServerAgent.java ClientAgent.java
```

## 🚀 How to Run

After compilation, start the JADE platform with the agents:

```bash
java -cp "jade.jar;." jade.Boot -agents server:ServerAgent;Gimantha:ClientAgent;Nazik:ClientAgent
```

This command:

- Starts the JADE main container
- Creates one ServerAgent named "server"
- Creates two ClientAgent instances named "Gimantha" and "Nazik"

**Note**: On Linux/Mac, use colon (`:`) instead of semicolon (`;`) in classpath:

```bash
java -cp "jade.jar:." jade.Boot -agents server:ServerAgent;Gimantha:ClientAgent;Nazik:ClientAgent
```

## 📤 Expected Output

When running the application, you should see output similar to:

```
Found the server agents.
Gimantha send a request for movies.
Found the server agents.
Nazik send a request for movies.
server send the movies.
Server send the movies: Harry Potter, SpiderMan
server send the movies.
Server send the movies: Harry Potter, SpiderMan
```

## ⚙️ How It Works

1. **📝 Agent Registration**: All agents register themselves with the Directory Facilitator (DF) upon startup
2. **🔍 Service Discovery**: Client agents search the DF for agents providing "ServerAgent" service
3. **💬 Message Exchange**:
   - ClientAgent sends a REQUEST message with content "Movies"
   - ServerAgent receives the request and responds with INFORM message containing movie list
   - ClientAgent receives and displays the movie information
4. **📡 Communication Protocol**: Uses FIPA ACL message performatives (REQUEST, INFORM)

## 🔄 Agent Behaviours

- **🖥️ ServerAgent**: Uses `CyclicBehaviour` to continuously process incoming messages
- **👤 ClientAgent**: Uses `OneShotBehaviour` to execute the request-response cycle once

## 🔀 Communication Flow

```
ClientAgent                    ServerAgent
    |                               |
    |-----(DF Search)-------------->|
    |<----(Server AID)--------------|
    |                               |
    |-----(REQUEST: Movies)-------->|
    |                               |
    |<----(INFORM: Harry Potter,    |
    |       SpiderMan)--------------|
    |                               |
```

## ⚙️ Customization

### 🎬 To request seats instead of movies:

In [ClientAgent.java](ClientAgent.java#L25), change:

```java
req.setContent("Movies");
```

to:

```java
req.setContent("Seats");
```

### 🎭 To modify available movies or seats:

Update the responses in [ServerAgent.java](ServerAgent.java#L28-L35).

## 🎓 Course Information

- **📚 Course**: IT 4123 - Agent Based Computing
- **📅 Year**: 4.1
- **🔧 Framework**: JADE (Java Agent DEvelopment Framework)

## 📚 References

- 📖 [JADE Official Documentation](http://jade.tilab.com/documentation/)
- 📘 [JADE Programming Tutorial](http://jade.tilab.com/doc/tutorials/JADEProgramming-Tutorial-for-beginners.pdf)
- 📝 [FIPA ACL Message Structure Specification](http://www.fipa.org/specs/fipa00061/)
