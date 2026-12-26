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
