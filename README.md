# dcit-201-assignment1-java--22468576-# DCIT 201 – Object-Oriented Programming Assignment

## Student Information
- **Full Name:** Asamoah Kigsley Ofosu
- **Student ID:** 22468576
- **Course:** DCIT 201
- **Assignment:** Object-Oriented Programming Principles
- **GitHub Repository:** https://github.com/mrasamoah/dcit-201-assignment1-java--22468576-

---

# QUESTION 1: ENCAPSULATION

## How to Run
Open the terminal and execute:

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

## Program Output
Valid deposits:true
Invalid deposits:false
Wrong Pin withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal above balance: false
Withdrawal above daily limits: false
PIN change: true
Invalid phone caught: Phone number must be 10 digits starting with 0

--- FINAL WALLET DETAILS ---
Edwin Osei (050****412): GHS 5400.00
Kenedicta Asare (024****600): GHS 600.00

- TRANSACTION COUNTS -
Edwin transactions: 3
Kenedicta transactions: 1


### 1. Why does the class have no setBalance() and no getPin()?

The MoMoWallet class does not have a `setBalance()` method because the balance should only change through controlled transactions such as deposits and withdrawals. Allowing direct modification of the balance could lead to unauthorized changes or incorrect account balances.

The class does not have a `getPin()` method because the PIN is confidential information. Providing a getter would expose sensitive information and reduce the security of the wallet.

### 2. What could go wrong if balance were public?

If balance were public, any part of the program could directly modify it without following the wallet's rules. For example, another class could increase or decrease the balance without performing a valid deposit or withdrawal.

This could result in incorrect account balances, unauthorized transactions and security problems. Keeping balance private protects the data through encapsulation.

---

# QUESTION 2: INHERITANCE

## How to Run
Open the terminal and execute:

```bash
cd q2-inheritance
javac *.java
java VehicleTest.java
```

## Program Output
Reg: GR-1894-24 | Capacity: 18 | Route: Kasoa to Madina
Fare for 20 km: GHS 25.00

Reg: GW-4567-12 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 60.00

Reg: GT-9054-24 | Capacity: 55 | Company: STC
Fare for 20 km: GHS 70.00

Reg: AS-2374-25 | Capacity: 60 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GHS 120.00

## In Your README

### 1. Draw the class hierarchy as a simple text diagram.

The class hierarchy shows how the Taxi class inherits properties and methods from its parent class.

              Vehicle
          /      |      \     \         \
       Taxi    Bus    Trotro    VIP Bus   Intercity Bus

The `Vehicle` class is the superclass, while `Taxi` is the subclass. Taxi inherits accessible properties and methods from Vehicle and can also provide its own additional features.

### 2. Try to override getRegistrationNumber() in Taxi.

When I attempted to override `getRegistrationNumber()` in the Taxi class, the compiler produced an error because the method in the parent class was declared `final`.

**Compiler Error:**

error: Invalid filename: *.java
Usage: javac <options> <source files>
use --help for a list of possible options

The expected error indicates that `getRegistrationNumber()` cannot be overridden because the original method is final.

A final method cannot be overridden by a subclass. This protects the original implementation and ensures that subclasses cannot change its behaviour.

---

# QUESTION 3: POLYMORPHISM

## How to Run
Open the terminal and execute:

```bash
cd q3-polymorphism
javac *.java
java PayrollTest.java
```

## Program Output
===== EMPLOYEE PAYROLL =====
Staff ID: CA001 | Name: Kelvin Odum | Role: Salaried | Pay: GHS 9000.00
Kelvin Odum is on a fixed amount.

Staff ID: CA002 | Name: Prince Asare | Role: Hourly | Pay: GHS 4750.00
Prince Asare worked 180.0 hours.

Staff ID: CA003 | Name: Dennis Kumi | Role: Commission | Pay: GHS 2500.00
Dennis Kumi made sales of GHS 10000.00

Staff ID: CA004 | Name: Henry Boateng | Role: Intern | Pay: GHS 1200.00
Henry Boateng is on a fixed amount.

Total Payroll: GHS 17450.00

10% Bonus for Kelvin: GHS 900.00
15% Bonus for Kelvin: GHS 1350.00


### 1. Which parts of your code show compile-time polymorphism and which show run-time polymorphism?

**Compile-time polymorphism:**

Compile-time polymorphism is demonstrated through method overloading. This happens when multiple methods have the same name but different parameter lists.

The compiler determines which overloaded method to execute based on the arguments supplied during the method call.

**Run-time polymorphism:**

Run-time polymorphism is demonstrated through method overriding. This happens when a subclass provides its own implementation of a method inherited from its superclass.

The actual method executed is determined at runtime based on the object's actual class.

### 2. Why does each employee print the correct role even though the array type is Employee[]?

Each employee prints the correct role because of run-time polymorphism.

Although the array is declared as `Employee[]`, it can store objects belonging to subclasses of Employee.

When an overridden method is called on an element of the array, Java executes the version belonging to the actual object rather than simply using the reference type.

This is known as dynamic method dispatch. It allows different employee objects to display their respective roles using the same Employee reference type.

---

# QUESTION 4: ABSTRACTION

## How to Run
Open the terminal and execute:

```bash
cd q4-abstraction
javac *.java
java NotificationTest.java
```

## Program Output
== SENDING NOTIFICATIONS ==
Channel: SMS | Recipient: 0509785412 | Message: Your registration has been suc... | Cost: GHS 0.05
Channel: Email | Recipient: student@gmail.com | Message: Your examination timetable is ... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_1234567890 | Message: You have received a new facult... | Cost: GHS 0.00
Failed: Invalid recipient - 123456789
Channel: SMS | Recipient: 0248344600 | Message: This is a very long SMS messag... | Cost: GHS 0.10

Total Notification Cost: GHS 0.15

== SCHEDULING NOTIFICATIONS ==
SMS scheduled for 2026-12-27 13:00 to 0509785412
Email scheduled for 2026-12-27 13:00 to student@gmail.com
SMS scheduled for 2026-12-27 13:00 to 0248344600


### 1. Try new Notification(...) in main.

When I attempted to create an object directly from the Notification abstract class using `new Notification(...)`, the compiler produced an error.

**Compiler Error:**

error: Invalid filename: *.java
Usage: javac <options> <source files>
use --help for a list of possible options
Error: Could not find or load main class NotificationTest
Caused by: java.lang.ClassNotFoundException: NotificationTest

The error occurs because an abstract class cannot be instantiated directly.

An abstract class is designed to act as a parent class for other classes. Its subclasses must provide implementations for its abstract methods before they can be instantiated, provided no other abstract requirements remain.

### 2. Why is Notification an abstract class while Schedulable is an interface?

Notification is an abstract class because it represents a general notification with shared properties and behaviour.

It contains common fields such as recipient and message, a constructor, getters and an implemented send() method. It also declares abstract methods that its subclasses must implement.

Schedulable is an interface because it defines a contract that classes must follow when they need scheduling functionality.

An interface specifies the methods a class must implement without requiring the class to inherit shared instance fields or constructor behaviour from it.

Therefore, Notification is suitable as an abstract class because it contains shared state and implementation, while Schedulable is suitable as an interface because it defines a behaviour contract.

---

# AI TOOL DECLARATION

I used ChatGPT as an AI assistance tool during this assignment. It helped me understand the assignment requirements, explain object-oriented programming concepts, identify errors, and guide me through debugging and code development.

I reviewed, modified and tested my code to ensure that it meets the assignment requirements.

---

# CONCLUSION

This assignment helped me understand and apply the four main principles of Object-Oriented Programming: encapsulation, inheritance, polymorphism and abstraction.

Through the practical exercises, I gained experience in writing Java classes, protecting data, using inheritance, implementing method overloading and overriding, and working with abstract classes and interfaces.aste the actual compiler error obtained here.