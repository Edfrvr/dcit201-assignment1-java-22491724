**Name:** Edward Twumasi

**Student ID:** 22491724

**Repository:** https://github.com/Edfrvr/dcit201-assignment1-java-22491724

## How to run

Go into the question's folder, compile, then run its test file. For example Q1:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

| Question         | Folder             | Test program            |
| ---------------- | ------------------ | ----------------------- |
| 1: Encapsulation | `q1-encapsulation` | `java WalletTest`       |
| 2: Inheritance   | `q2-inheritance`   | `java VehicleTest`      |
| 3: Polymorphism  | `q3-polymorphism`  | `java PayrollTest`      |
| 4: Abstraction   | `q4-abstraction`   | `java NotificationTest` |

The code needs JDK 16 or latest because Q3 and Q4 use pattern matching with `instanceof`. I tested it with JDK 25.

## Question 1: Encapsulation (Mobile Money Wallet)

### Output

```
Ama Mensah (024****567): GHS 0.00
Kofi Boateng (055****890): GHS 0.00
Ama deposits GHS 8000: true
Kofi deposits GHS 1000: true
Ama deposits GHS 0 (should fail): false
Ama withdraws GHS 500 with the wrong PIN (should fail): false
Ama withdraws GHS 500: true
Ama withdraws GHS 0 (should fail): false
Kofi withdraws GHS 2000 but has GHS 1000 (should fail): false
Ama sends GHS 1000 to Kofi: true
Ama sends GHS 100 to null (should fail): false
Ama sends GHS 100 to the same wallet (should fail): false
Ama withdraws GHS 4000, today's total would be GHS 5500 (should fail): false
Kofi changes PIN with the wrong old PIN (should fail): false
Kofi changes PIN to 246 (should fail): false
Kofi changes PIN from 4321 to 2468: true
Phone 024123456 caught: Phone number must be 10 digits starting with 0
PIN 12345 caught: PIN must be exactly 4 digits
Ama Mensah | 0241234567 | GHS 6500.0 | transactions: 3
Kofi Boateng | 0551234890 | GHS 2000.0 | transactions: 2
Ama Mensah (024****567): GHS 6500.00
Kofi Boateng (055****890): GHS 2000.00
```

### Why no setBalance() and no getPin()

The balance should only change through deposit(), withdraw() and transfer(), because they check the rules first (PIN, amount, balance and daily limit). A setBalance() would let anyone skip all those checks. The PIN is a secret, so the wallet only needs to check it, not show it. A getPin() would let anyone read the PIN and use it to take money.

### What if balance was public

Anyone could just write `wallet.balance = 1000000;` and create money, or take money without the PIN, go over the daily limit or go below zero. The transaction count would also be wrong.

## Question 2: Inheritance (Transport Fares)

### Output

```
Trotro | Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
    Fare for 20 km: GHS 21.00
Taxi | Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
    Fare for 20 km: GHS 48.00
IntercityBus | Reg: AS-2468-22 | Capacity: 50 | Company: Kumasi Express
    Fare for 20 km: GHS 80.00
VipBus | Reg: GW-1357-24 | Capacity: 30 | Company: Golden Coast Travel | Wi-Fi: Yes
    Fare for 20 km: GHS 165.00
Taxi without A/C | Reg: GE-9090-24 | Capacity: 4 | A/C: No
    Fare for 20 km: GHS 40.00
Taxi capacity is always 4: 4
IntercityBus AS-2468-22 company: Kumasi Express
VipBus GW-1357-24 inherits getCompany(): Golden Coast Travel
```

### Class hierarchy

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

### Overriding getRegistrationNumber() in Taxi

I added this to Taxi:

```java
@Override
public String getRegistrationNumber() {
    return "FAKE";
}
```

Error:

```
Taxi.java:32: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

It fails because getRegistrationNumber() is final in Vehicle, and a final method can't be overridden. This stops any subclass from faking the registration number.

## Question 3: Polymorphism (Staff Payroll)

### Output

```
ID: S1001 | Name: Abena Owusu | Role: Salaried | Pay: GHS 4500.00
ID: S1002 | Name: Kwame Asare | Role: Hourly | Pay: GHS 4375.00
ID: S1003 | Name: Efua Mensah | Role: Commission | Pay: GHS 3500.00
ID: S1004 | Name: Yaw Darko | Role: Intern | Pay: GHS 1200.00
Total payroll: GHS 13575.00
Bonus for Efua Mensah at the default 10%: GHS 350.00
Bonus for Efua Mensah at 15%: GHS 525.00
Abena Owusu is on a fixed amount of GHS 4500.00
Kwame Asare worked 170.0 hours
Efua Mensah sold GHS 30000.00
Yaw Darko is on a fixed amount of GHS 1200.00
Hourly worker with no overtime | ID: S1005 | Name: Akosua Badu | Role: Hourly | Pay: GHS 3000.00
```

### Compile-time and run-time polymorphism

- Compile-time: the two calculateBonus() methods in Payroll (overloading). The compiler picks one based on the arguments.
- Run-time: calculatePay() and getRole() overridden in the subclasses (overriding). Java picks which one to run while the program is running, based on the real object.

### Why each employee prints the right role

The array is Employee[], but the objects inside are still Hourly, Commission and Intern objects. Java runs the method of the real object, not of the array type. toString() calls getRole() and calculatePay() instead of using the fields, so each subclass shows its own values.

## Question 4: Abstraction (Student Notification Service)

### Output

```
Long SMS length: 188 characters
SENT | SMS | To: 0241234567 | "Mid-semester exams start on Mo..." | Cost: GHS 0.05
SENT | SMS | To: 0201112223 | "Reminder: the DCIT 201 lecture..." | Cost: GHS 0.10
SENT | Email | To: ama.mensah@st.ug.edu.gh | "Your course registration has b..." | Cost: GHS 0.00
SENT | Push | To: tok_9f8e7d6c5b | "Your results are out." | Cost: GHS 0.00
FAILED | SMS | Invalid recipient: 024123
FAILED | Email | Invalid recipient: kofi.boateng.st.ug.edu.gh
FAILED | Push | Invalid recipient: tok_123
Total cost of valid notifications: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-05 08:00
SMS to 0201112223 scheduled for 2027-01-05 08:00
Email to ama.mensah@st.ug.edu.gh scheduled for 2027-01-05 08:00
```

### Trying new Notification(...)

I added this in main:

```java
Notification n = new Notification("0241234567", "Hello");
```

Error:

```
NotificationTest.java:13: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

Notification is abstract, so you can't create an object of it. Its abstract methods (getChannel(), isValidRecipient() and getCost()) have no body, so a plain Notification wouldn't know how to send. You can only create the subclasses.

### Why Notification is an abstract class and Schedulable is an interface

Notification is an abstract class because all notifications share the same fields (recipient and message), constructor and send() method. An interface can't have fields or a constructor. Schedulable is an interface because only some notifications can be scheduled (SMS and email, not push). A class can only extend one class but can implement many interfaces, so SMS and email extend Notification and still implement Schedulable.

## Use of AI tools

I used AI to know how i can write methods and constructors in a simple short forms, and it helped me write this README.
