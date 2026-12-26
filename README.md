# DCIT 201 – Assignment 1: Object-Oriented Programming Principles in Java

## Student Information

| Field | Details |
|---|---|
| Full Name | Shaimawu Naagapugu Ibrahim |
| Student ID | 22491157 |
| Course Code | DCIT 201 |
| Course Title | Programming I |
| Assignment | Assignment 1 |
| Programming Language | Java |
| Repository Name | `dcit201-assignment1-java-22491157` |

**Public GitHub Repository:**  
```bash
   https://github.com/Shayma650/dcit201-assignment2-php-Id-22491157.git
```

---

## Project Overview

This assignment demonstrates the four fundamental principles of Object-Oriented Programming (OOP) using Java:

1. **Encapsulation** – protecting data and controlling access to an object's state.
2. **Inheritance** – reusing common properties and methods through parent and child classes.
3. **Polymorphism** – allowing different objects to respond to the same method call in their own ways.
4. **Abstraction** – defining common structures and behaviours while hiding implementation details.

Each question is implemented in its own folder and includes a separate test program. Each program can be compiled and executed independently.

## Project Structure

```text
dcit201-assignment1-java-22491157/
│
├── .gitignore
├── README.md
│
├── q1-encapsulation/
│   ├── MoMoWallet.java
│   └── WalletTest.java
│
├── q2-inheritance/
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
│
├── q3-polymorphism/
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
│
└── q4-abstraction/
    ├── Notification.java
    ├── Schedulable.java
    ├── SmsNotification.java
    ├── EmailNotification.java
    ├── PushNotification.java
    ├── NotificationService.java
    └── NotificationTest.java
```

The `.gitignore` file contains:

```gitignore
*.class
```

This prevents compiled Java class files from being tracked by Git.

---

# Question 1: Encapsulation – Mobile Money Wallet

## Objective

Develop a simple mobile money wallet system that protects sensitive information and controls how the wallet balance and PIN are accessed or modified.

## Implementation

The `MoMoWallet` class uses private fields to protect the wallet's internal data:

- `ownerName`
- `phoneNumber`
- `pin`
- `balance`
- `withdrawnToday`
- `transactionCount`

The phone number is declared `final` so it cannot be changed after the wallet is created.

The class also defines the public constant:

```java
public static final double DAILY_LIMIT = 5000.0;
```

The constructor validates the phone number and PIN before creating a wallet. It throws an `IllegalArgumentException` if either value is invalid.

The class provides the following methods:

| Method | Purpose |
|---|---|
| `deposit(double amount)` | Adds money if the amount is greater than zero. |
| `withdraw(double amount, String pin)` | Withdraws money after checking the PIN, balance and daily limit. |
| `transfer(MoMoWallet to, double amount, String pin)` | Transfers money between wallets using withdrawal and deposit methods. |
| `changePin(String oldPin, String newPin)` | Changes the PIN after validating the old and new PINs. |
| `getOwnerName()` | Returns the wallet owner's name. |
| `getPhoneNumber()` | Returns the phone number. |
| `getBalance()` | Returns the wallet balance. |
| `getTransactionCount()` | Returns the number of successful transactions. |
| `getMaskedPhone()` | Returns the phone number in masked format. |

The `toString()` method displays the owner's name, masked phone number and balance formatted to two decimal places.

## Why does the class have no `setBalance()` and no `getPin()`?

The class does not have a `setBalance()` method because allowing external code to change the balance directly would bypass the rules of the wallet.

For example, someone could set the balance to an unrealistic amount without depositing money. It would also make it possible to bypass withdrawal limits and transaction validation.

The class does not provide a `getPin()` method because the PIN is confidential authentication information. External code should not be able to retrieve it.

Instead, operations such as deposits, withdrawals, transfers and PIN changes are handled through methods that validate the relevant conditions.

## What could go wrong if `balance` were public?

If the balance were public, any code with access to a wallet object could modify it directly.

This could lead to:

- Unauthorized changes to wallet balances.
- Transactions that bypass validation.
- Incorrect financial records.
- Withdrawal limits being ignored.
- Security and integrity problems.

Keeping the balance private protects the wallet's data and ensures that changes happen through controlled methods.

## How to Run Question 1

Open a terminal in the project root and run:

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

## Test Cases

`WalletTest.java` creates two wallets and tests:

1. A valid deposit.
2. An invalid deposit.
3. A withdrawal using an incorrect PIN.
4. A successful withdrawal.
5. A successful transfer between wallets.
6. A withdrawal greater than the available balance.
7. A withdrawal that exceeds the daily limit.
8. A successful PIN change.
9. An invalid phone number caught through `IllegalArgumentException`.
10. The final wallet information.

## Test Output

The test program demonstrates successful and rejected wallet operations. The final wallet values recorded during testing were:

```text
===== MOBILE MONEY WALLET TEST =====

1. Valid deposit of GHS 8000:
Successful

2. Invalid deposit of GHS 0:
Rejected

3. Withdrawal with incorrect PIN:
Rejected

4. Successful withdrawal of GHS 1000:
Successful

5. Transfer of GHS 500 to Kojo:
Successful

6. Withdrawal exceeding available balance:
Rejected

7. Withdrawal exceeding daily limit:
Rejected

8. Change PIN:
Successful

Verifying new PIN with a withdrawal:
Successful

9. Testing invalid phone number:
Exception caught: Phone number must contain exactly 10 digits starting with 0.

===== FINAL WALLET DETAILS =====
Ama Mensah (024****567): GHS 6400.00
Kojo Asante (055****543): GHS 500.00

===== TRANSACTION COUNTS =====
Ama Mensah: 4 transactions
Kojo Asante: 1 transactions
```

---

# Question 2: Inheritance – Transport Fares

## Objective

Develop a transport fare system using inheritance so that different vehicle types can share common properties and methods while calculating fares according to their own rules.

## Implementation

The parent class is `Vehicle`. It contains the shared vehicle information:

- `registrationNumber`
- `capacity`
- `baseFare`

The registration number and capacity are private and final. The `baseFare` field is protected so subclasses can use it.

The class also defines:

```java
public static final double RATE_PER_KM = 1.50;
```

The `Vehicle` class provides:

- `getRegistrationNumber()`
- `getCapacity()`
- `calculateFare(double km)`
- `getDetails()`

The subclasses extend `Vehicle` and implement their own fare and display behaviour.

| Class | Description | Fare calculation |
|---|---|---|
| `Vehicle` | General vehicle class | `baseFare + 1.50 × km` |
| `Trotro` | Adds a route | `baseFare + 0.80 × km` |
| `Taxi` | Has a fixed capacity of 4 | Normal fare, plus 20% if air-conditioned |
| `IntercityBus` | Adds a transport company | Inherits the normal vehicle fare |
| `VipBus` | Adds Wi-Fi information | 1.5 times the intercity bus fare |

Every subclass constructor calls its parent constructor using `super(...)`.

The subclasses use `@Override` when overriding methods and do not access the private fields of `Vehicle` directly.

## Class Hierarchy

```text
                  Vehicle
                 /   |    \
                /    |     \
           Trotro   Taxi   IntercityBus
                              |
                              |
                           VipBus
```

`Trotro`, `Taxi` and `IntercityBus` inherit directly from `Vehicle`.

`VipBus` inherits from `IntercityBus`, which means it also inherits the properties and methods of `Vehicle`.

## Why is `getRegistrationNumber()` final?

The method `getRegistrationNumber()` is declared `final` in `Vehicle`.

A final method cannot be overridden by a subclass. This protects the implementation of the registration-number getter and ensures subclasses use the inherited method.

## Attempting to Override `getRegistrationNumber()` in Taxi

When an attempt was made to override `getRegistrationNumber()` inside `Taxi`, the compiler rejected the code because the original method in `Vehicle` is final.

The compiler error indicates that the overridden method is final:

```text
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
```

This demonstrates how the `final` keyword prevents subclasses from changing a method's implementation.

## How to Run Question 2

From the project root:

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

## Testing

`VehicleTest.java` creates one object of each vehicle type and stores them in a `Vehicle[]` array.

It then loops through the array and displays each vehicle's details and fare for a 20 km journey.

## Test Output

The fare calculations for the 20 km journey are:

```text
===== TRANSPORT FARE TEST =====
Journey Distance: 20.0 km

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Accra
Fare for 20.0 km: GHS 21.00
--------------------------------
Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20.0 km: GHS 48.00
--------------------------------
Reg: AS-1234-25 | Capacity: 45 | Company: VIP Jeoun
Fare for 20.0 km: GHS 50.00
--------------------------------
Reg: BA-9876-25 | Capacity: 35 | Company: STC | Wi-Fi: Yes
Fare for 20.0 km: GHS 90.00
--------------------------------
```

---

# Question 3: Polymorphism – Staff Payroll

## Objective

Develop a payroll system that handles different categories of employees through a common parent class while allowing each employee type to calculate its own pay.

## Implementation

The parent class is `Employee`.

It contains the private fields:

- `name`
- `staffId`
- `monthlySalary`

It provides the methods:

- `calculatePay()`
- `getRole()`
- `getName()`
- `getStaffId()`
- `toString()`

The subclasses are:

### 1. HourlyEmployee

This class extends `Employee` and adds:

- `hourlyRate`
- `hoursWorked`

The first 160 hours are paid at the normal hourly rate. Additional hours are paid at 1.5 times the normal rate.

Its role is `"Hourly"`.

### 2. CommissionEmployee

This class extends `Employee` and adds:

- `salesTotal`
- `commissionRate`

Its pay is calculated using the base salary plus the commission earned from sales.

Its role is `"Commission"`.

### 3. Intern

This class extends `Employee` and receives a fixed stipend of GHS 1,200.

The stipend is passed to the parent constructor, and the class overrides only `getRole()` to return `"Intern"`.

## Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class.

The class provides two methods with the same name but different parameter lists:

```java
calculateBonus(Employee e)
calculateBonus(Employee e, double percent)
```

The first method calculates a bonus of 10% of the employee's pay.

The second method calculates a bonus using a percentage supplied by the caller.

Java determines which method to call based on the arguments supplied.

## Run-Time Polymorphism

Run-time polymorphism is demonstrated through method overriding.

The subclasses override methods such as:

- `calculatePay()`
- `getRole()`

When a method is called on an object, Java executes the implementation belonging to the actual object type.

For example, an `HourlyEmployee` calculates pay using hourly rates and overtime, while a `CommissionEmployee` calculates pay using base salary and commission.

## Why does each employee print the correct role even though the array type is `Employee[]`?

The array stores references of type `Employee`, but each reference points to an actual object of a specific subclass.

When `toString()` is called, it uses `getRole()` and `calculatePay()` rather than directly accessing the parent class fields.

Java uses dynamic method dispatch to execute the overridden methods belonging to the actual object.

Therefore, each employee displays the correct role and pay even though all employees are stored in one `Employee[]` array.

## How to Run Question 3

From the project root:

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

## Testing

`PayrollTest.java` creates one employee of each type:

| Employee | Type | Pay |
|---|---|---:|
| Ama Mensah | Salaried | GHS 5,000.00 |
| Kojo Asante | Hourly | GHS 4,750.00 |
| Akua Owusu | Commission | GHS 2,500.00 |
| Yaw Boateng | Intern | GHS 1,200.00 |

The program stores all four employees in one `Employee[]` array and tests:

- Employee information and pay calculations.
- Total payroll.
- The default 10% bonus.
- The bonus method with a custom percentage.
- Employee descriptions using `instanceof` pattern matching.

## Test Output

The expected payroll calculations are:

```text
===== STAFF PAYROLL SYSTEM =====

Staff ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
Staff ID: ST002 | Name: Kojo Asante | Role: Hourly | Pay: GHS 4750.00
Staff ID: ST003 | Name: Akua Owusu | Role: Commission | Pay: GHS 2500.00
Staff ID: ST004 | Name: Yaw Boateng | Role: Intern | Pay: GHS 1200.00

===== TOTAL PAYROLL =====
Total Payroll: GHS 13450.00

===== BONUS CALCULATIONS =====
10% Bonus for Ama Mensah: GHS 500.00
15% Bonus for Akua Owusu: GHS 375.00

===== EMPLOYEE DESCRIPTIONS =====
Ama Mensah is on a fixed amount.
Kojo Asante worked 180.0 hours.
Akua Owusu made sales totalling GHS 10000.00.
Yaw Boateng is on a fixed amount.
```

---

# Question 4: Abstraction – Student Notification Service

## Objective

Develop a notification service that handles SMS, email and push notifications through a common abstract class while allowing each notification type to implement its own validation and cost rules.

## Implementation

The abstract class `Notification` contains two private final fields:

- `recipient`
- `message`

It provides a constructor and getters for both fields.

It also declares three abstract methods:

```java
String getChannel();
boolean isValidRecipient();
double getCost();
```

These methods require each concrete notification class to provide its own implementation.

The class also contains:

```java
public final String send()
```

The `send()` method checks whether the recipient is valid. If the recipient is invalid, it returns a failure message. Otherwise, it returns the notification channel, recipient, first 30 characters of the message and notification cost.

## Notification Types

### 1. SmsNotification

- Extends `Notification`.
- Implements `Schedulable`.
- Validates phone numbers containing exactly 10 digits and starting with `0`.
- Charges GHS 0.05 for every 160 characters or part thereof.

### 2. EmailNotification

- Extends `Notification`.
- Implements `Schedulable`.
- Validates an email address by checking for an `@` and a `.` somewhere after it.
- Sends notifications free of charge.

### 3. PushNotification

- Extends `Notification`.
- Does not implement `Schedulable`.
- Validates device tokens that start with `tok_` and contain at least 12 characters.
- Sends notifications free of charge.

## Why is Notification an Abstract Class?

`Notification` is an abstract class because it represents the general idea of a notification.

It contains common data and behaviour shared by all notification types, such as the recipient, message and sending process.

However, the details of the notification channel, recipient validation and cost calculation differ between SMS, email and push notifications.

Declaring the class abstract prevents direct creation of a generic notification object and requires concrete subclasses to implement the abstract methods.

## Why is Schedulable an Interface?

`Schedulable` is an interface because it defines a capability rather than a common data structure.

It declares the method:

```java
String schedule(String dateTime);
```

SMS and email notifications implement this interface because they support scheduling.

Push notifications do not implement it because scheduling is not part of their required behaviour.

Using an interface allows different classes to share a capability without requiring every notification type to support it.

## Abstract Class Instantiation Test

An attempt was made to instantiate the abstract `Notification` class directly:

```java
Notification notification = new Notification(
    "0241234567",
    "Testing abstraction"
);
```

The compiler rejected the statement:

```text
NotificationTest.java:36: error: Notification is abstract; cannot be instantiated
        Notification notification = new Notification(
                                    ^
1 error
```

This confirms that an abstract class cannot be instantiated directly. Objects must be created from concrete subclasses that implement its abstract methods.

## How to Run Question 4

From the project root:

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

## Testing

`NotificationTest.java` adds:

- A valid SMS notification with a message longer than 160 characters.
- An SMS notification with an invalid phone number.
- A valid email notification.
- A valid push notification.

The program then calls `sendAll()`, displays the total notification cost and calls `scheduleAll()`.

## Test Output

The following is the terminal output from the completed test:

```text
===== SENDING NOTIFICATIONS =====
SMS | Recipient: 0241234567 | Message: Your mobile money transaction ... | Cost: GHS 0.10
Failed: Invalid recipient for SMS.
Email | Recipient: ama@example.com | Message: Your student registration has ... | Cost: GHS 0.00
Push Notification | Recipient: tok_12345678 | Message: You have a new notification. | Cost: GHS 0.00

Total notification cost: GHS 0.10

===== SCHEDULING NOTIFICATIONS =====
SMS notification scheduled for 0241234567 at 2026-12-27 09:00.
Email notification scheduled for ama@example.com at 2026-12-27 09:00.
```

The output demonstrates that:

- Valid notifications are sent successfully.
- Invalid recipients are rejected.
- SMS messages longer than 160 characters are charged for multiple segments.
- Email and push notifications are free.
- Only valid notifications implementing `Schedulable` are scheduled.
- Push notifications are not scheduled because `PushNotification` does not implement `Schedulable`.

---

# How to Compile and Run the Assignment

Each question is independent and can be compiled and executed separately.

Make sure you are in the project root directory before running the commands.

| Question | Folder | Compile command | Run command |
|---|---|---|---|
| Q1 – Encapsulation | `q1-encapsulation` | `javac *.java` | `java WalletTest` |
| Q2 – Inheritance | `q2-inheritance` | `javac *.java` | `java VehicleTest` |
| Q3 – Polymorphism | `q3-polymorphism` | `javac *.java` | `java PayrollTest` |
| Q4 – Abstraction | `q4-abstraction` | `javac *.java` | `java NotificationTest` |

For example, to run Question 1:

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

To return to the project root:

```bash
cd ..
```

Repeat the process for the other question folders.

**Java version:** Question 3 uses pattern matching with `instanceof`, so Java 16 or later is required.

---

# Git and GitHub

The assignment is maintained in a public GitHub repository.

**Required repository name:**

```text
dcit201-assignment1-java-22491157
```

The work was organized into separate folders and committed progressively with descriptive commit messages.

Examples of suitable commit messages include:

```text
Initial commit: create assignment structure
Q1: implement encapsulated mobile money wallet
Q2: implement vehicle inheritance and fare calculations
Q3: implement polymorphic staff payroll system
Q4: implement abstract student notification service
```

The assignment requires at least five commits.

To check the commit history:

```bash
git log --oneline
```

To check the working tree:

```bash
git status
```

---

# Use of Artificial Intelligence Tools

**AI Tool Used: ChatGPT (OpenAI).**

ChatGPT was used as an assistance tool during the development of this assignment.

Its assistance included:

- Reviewing the assignment requirements.
- Assisting with the organization and structure of the project.
- Identifying potential implementation issues.
- Assisting with test case development and validation.
- Supporting the preparation and documentation of the README.
---

# Conclusion

This assignment provided practical experience implementing the four fundamental principles of Object-Oriented Programming in Java.

Through the four questions, I applied:

- **Encapsulation** to protect data and control access to object state.
- **Inheritance** to reuse common properties and methods across related classes.
- **Polymorphism** to allow different objects to provide their own implementations of shared methods.
- **Abstraction** to define common structures and behaviours while hiding implementation details.

The assignment also strengthened my understanding of Java constructors, access modifiers, method overriding, method overloading, abstract classes, interfaces, arrays, collections, exception handling and testing.

Each question was implemented independently and tested using its own test program.

---

**End of Assignment 1**

**Student:** Shaimawu Naagapugu Ibrahim  
**Student ID:** 22491157  
**Course:** DCIT 201 – Programming I  
**Institution:** University of Ghana