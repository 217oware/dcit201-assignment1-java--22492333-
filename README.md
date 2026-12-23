# dcit201-assignment1-java--22492333-
# Nana Kwame Oware Gyekye
# 22492333
# https://github.com/217oware/dcit201-assignment1-java--22492333-.git


Q1
ENCAPSULATION
The Momo wallet class has no setBalance() because the balance should only change through particular methods such as deposit(), withdraw(), transfer(). These methods check the wallet's rules before updating. If the balance was public other code could change it and add money or deduct money without actually physically doing so. The class also has no getPin() because pins are supposed to be secret. Exposing it could allow outsiders to make unauthorized  withdrwals. 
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
