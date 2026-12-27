# dcit201-assignment1-java-<22451786>
# DCIT 201 Assignment 1

Name: Asare Herbert Henry
Student ID: 22451786
Repository:Repository: https://github.com/herbertasare23-code/dcit201-assignment1-java-22451786

## Question 1

Run: cd q1-encapsulation, then javac *.java, then java WalletTest

Output:
```
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Good withdrawal: true
Ama Mensah (024****567): GHS 900.00
Kofi Boateng (020****543): GHS 0.00
Transfer: true
Above balance: false
Over daily limit: false
PIN change: true
Caught: Invalid phone number
Ama Mensah (024****567): GHS 10700.00
Kofi Boateng (020****543): GHS 200.0
```

Why there is no setBalance() or getPin():
There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules first. A setter would let someone skip those checks.

There is no getPin() because the PIN is secret. Anyone who could read it could use it to withdraw or transfer money.

If balance were public, any code could write ama.balance = 1000000; or make it negative, without a deposit, PIN check or transaction count.
## Question 2

Compiler error:
```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
PS C:\Users\HP\Documents\GitHub\dcit201-assignment1-java--22451786-\q2-inheritance> 
```
The error happens because getRegistrationNumber() is declared final in Vehicle, so subclasses like Taxi cannot override it.

Class hierarchy:
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Run: cd q2-inheritance, then javac *.java, then java VehicleTest

Output:
```
Reg: GE-1111-21 | Capacity: 5
Fare for 20 km: GHS 38.00
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-1357-25 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```
## Question 3

Run: cd q3-polymorphism, then javac *.java, then java PayrollTest

Output:
```
S001 | Ama Mensah | Salaried | GHS 3000.00
H002 | Kofi Boateng | Hourly | GHS 3500.00
C003 | Esi Owusu | Commission | GHS 2000.00
I004 | Yaw Darko | Intern | GHS 1200.00
Total payroll: 9700.0
10% bonus: 350.0
15% bonus: 525.0
Ama Mensah is on a fixed amount
Kofi Boateng worked 170.0 hours
Esi Owusu sold GHS 10000.0
Yaw Darko is on a fixed amount
```

Compile-time polymorphism: the two calculateBonus methods in Payroll are overloaded. Java picks one when compiling, based on the arguments.

Run-time polymorphism: the subclasses override calculatePay() and getRole(). Java picks the version while the program runs.

Each employee prints the correct role although the array is Employee[] because Java uses the actual object's method, not the array's type.
## Question 4

Run: cd q4-abstraction, then javac *.java, then java NotificationTest

Output:
```
(paste output here)
```

Compiler error:
```
## Question 4

Run: cd q4-abstraction, then javac *.java, then java NotificationTest

Output:
```
(paste output here)
```

Compiler error:
```
SMS to 0241234567: Lectures start Monday (GHS 0.05)
Email to ama@ug.edu.gh: Your results are ready for vie... (GHS 0.00)
Push to tok_abc123456: New notice posted (GHS 0.00)
Failed: invalid recipient 12345
SMS to 0209876543: Reminder: Reminder: Reminder: ... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-10 09:00
Email to ama@ug.edu.gh scheduled for 2027-01-10 09:00
SMS to 0209876543 scheduled for 2027-01-10 09:00
```

The error happens because Notification is abstract. Its methods getChannel, isValidRecipient and getCost have no body, so Java will not create a Notification object directly.

Notification is an abstract class because all notifications share fields and the send() code. Schedulable is an interface because it is only an ability that some notifications have (SMS and email, not push).
```

The error happens because Notification is abstract. Its methods getChannel, isValidRecipient and getCost have no body, so Java will not create a Notification object directly.

Notification is an abstract class because all notifications share fields and the send() code. Schedulable is an interface because it is only an ability that some notifications have (SMS and email, not push).