# dcit201-assignment1-java--22492333-
# Nana Kwame Oware Gyekye
# 22492333
# https://github.com/217oware/dcit201-assignment1-java--22492333-.git

The Momo wallet class has no setBalance() because the balnce should only change through particular methods such as depoit(), withdraw(), transfer(). These methods check the wallet's rules before updating. If the balance was public other code could change it and add money or deduct money without actually physically doing so. The class also has no getPin() because pins are supposed to be secret. Exposing it could allow outsiders to make unauthorized  withdrwals. 
If the balance were public it could be directly changed from outside the class. But since it is not publiv it can only be changed through the requred getBalance() method.