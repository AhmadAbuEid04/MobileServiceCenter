# Mobile Service Center

A Java-based simulation of a mobile telecom service center managing customer queues for Zain, Orange, and Umniah operators.

## Features
- Add telecom operators (Zain, Orange, Umniah)
- Add customers routed by mobile number prefix (079/077/078)
- Serve customers in queue order
- Survey showing total served customers per operator
- Zain operator collects customer satisfaction ratings

## How to Run
1. Clone the repo
2. Open in IntelliJ IDEA
3. Run `Main.java`

## Classes
- `Main` — entry point, menu-driven UI
- `Distributor` — manages operators and customer queues
- `Operator` — base class for all operators
- `Zain / Orange / Umniah` — operator subclasses with custom behavior
- `Customer` — customer data model
- `GenericQueue` — generic queue implementation using ArrayList
- `FileInput` — reads registered customers from file

## Tech
- Java 21
- IntelliJ IDEA
- javax.swing for UI dialogs
```
