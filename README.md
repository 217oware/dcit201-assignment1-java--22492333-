# dcit201-assignment1-java--22492333-
# Nana Kwame Oware Gyekye
# 22492333
# https://github.com/217oware/dcit201-assignment1-java--22492333-.git

The Momo wallet class has no setBalance() because the balance should only change through particular methods such as deposit(), withdraw(), transfer(). These methods check the wallet's rules before updating. If the balance was public other code could change it and add money or deduct money without actually physically doing so. The class also has no getPin() because pins are supposed to be secret. Exposing it could allow outsiders to make unauthorized  withdrwals. 
If the balance were public it could be directly changed from outside the class. But since it is not public it can only be read through the required getBalance() method.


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