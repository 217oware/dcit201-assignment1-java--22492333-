# dcit201-assignment1-java--22492333-
# Nana Kwame Oware Gyekye
# 22492333
# https://github.com/217oware/dcit201-assignment1-java--22492333-.git


Q1
ENCAPSULATION
The Momo wallet class has no setBalance() because the balance should only change through particular methods such as deposit(), withdraw(), transfer(). These methods check the wallet's rules before updating. If the balance was public other code could change it and add money or deduct money without actually physically doing so. The class also has no getPin() because pins are supposed to be secret. Exposing it could allow outsiders to make unauthorized  withdrawals. 
If the balance were public it could be directly changed from outside the class. But since it is not public it can only be read through the required getBalance() method.

Q2
INHERITANCE
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus




    Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
1 error

The compiler rejects this override because Vehicle.getRegistrationNumber() is declared final. A final method can be inherited and called by subclasses, but it cannot be redefined. This keeps registration-number access consistent for all vehicle types, including Taxi.


Q3
POLYMORPHISM    
Compile-time polymorphism is shown by the two overloaded calculateBonus() methods. The compiler selects which one to call based on the arguments. Run-time polymorphism is shown by the subclasses overriding calculatePay() and getRole(). Although the array is declared as Employee[], each element refers to an object’s actual subclass. Employee.toString() calls getRole() and calculatePay(), so Java dispatches those calls to the appropriate implementation and prints each employee’s correct role and pay



Q4
ABSTRACTION

NotificationTest.java:20: error: Notification is abstract; cannot be instantiated
        Notification test = new Notification("student@example.com", "Test");
                            ^
1 error



Notification is an abstract class because all notification types share recipient and message data, getters, and the common send() implementation, while each channel supplies its own validation, channel name, and cost. It cannot be instantiated directly because its channel-specific methods are abstract. Schedulable is an interface because scheduling is a capability only some notification types support: SMS and email can be scheduled, but push notifications cannot.



HOw TO RUN EACH QUESTION AND OUTPUT COPIES
Q1 - Encapsulation

type the follwoing commands
"Set-Location .\q1-encapsulation
javac *.java
java WalletTest"

Output
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Over-balance withdrawal: false
Deposit for limit test: true
Daily limit exceeded: false
PIN changed: true
Old PIN rejected: false
New PIN accepted: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Ama Macintosh (091****678): GHS 6100.00
Kofi Ampingo (091****679): GHS 300.00


Q2 - Inheritance
"Set-Location .\q2-inheritance
javac *.java
java VehicleTest"


Output
Reg: GR-1234-24 | Capacity: 15 | Route: Accra-Kasoa
Fare for 20 km: GHS 18.00
Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-1111-24 | Capacity: 40 | Company: STC
Fare for 20 km: GHS 40.00
Reg: VIP-2222-24 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 75.00



Q3 - Polymorphism
"Set-Location .\q3-polymorphism
javac *.java
java PayrollTest"

Output
ID: E001 | Name: Ama | Role: Salaried | Pay: GHS 5000.00
ID: E002 | Name: Kofi | Role: Hourly | Pay: GHS 3500.00
ID: E003 | Name: Akua | Role: Commission | Pay: GHS 4000.00
ID: E004 | Name: Yaw | Role: Intern | Pay: GHS 1200.00
Total payroll: GHS 13700.0
Default bonus: GHS 500.0
15% bonus: GHS 750.0
Salaried employee has a fixed monthly salary.
Hourly employee worked 170.0 hours.
Commission employee sold GHS 20000.0
Intern is on a fixed amount of GHS 1200.0

Q4 - Abstraction
"Set-Location .\q4-abstraction
javac *.java
java NotificationTest"

Output
SMS to 0241234567: Hello from the faculty. (GHS 0.05)
Email to student@example.com: Faculty notice. (GHS 0.00)
Push to tok_1234567890: App notice. (GHS 0.00)
Failed: invalid recipient not-an-email
SMS to 0557654321: Long SMS test message. Long SM... (GHS 0.10)
Total notification cost: GHS 0.15
SMS to 0241234567 scheduled for 2026-12-24 09:00
Email to student@example.com scheduled for 2026-12-24 09:00
SMS to 0557654321 scheduled for 2026-12-24 09:00

Explanation of how to run
set location changes the path to the current question.
the javac *.java command checks all java files and turns them into .class files which is the format thr Java Virtual Machine can run.
the last command runs the exact program you need.






AI STATEMENT
Yes I used AI tools in this assignment. I used them to check for errors, to compile code and to check whether the it was running properly.I also used them to explain the concepts used in this assignment.