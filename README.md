📁 Project Structure
bank-system/
├── pom.xml
└── src/
├── main/
│   └── java/
│       └── com/bank/
│           ├── model/
│           │   ├── Account.java
│           │   ├── Customer.java
│           │   ├── Transaction.java
│           │   └── TransactionType.java
│           └── service/
│               ├── BankService.java
│               ├── SavingsBank.java
│               └── BusinessBank.java
└── test/
└── java/
└── com/bank/
├── AccountTest.java
├── CustomerTest.java
├── TransactionTest.java
└── BankServiceTest.java
💳 Step 1 — Account
model/Account.java
Fields
Field	Type
accountNumber	String
balance	double
active	boolean
Constructor
Account(String accountNumber, double initialBalance)
sets balance
sets active = true
Methods
Method	Description
accountNumber()	returns account number
balance()	returns balance
isActive()	returns status
deposit(double)	adds money
withdraw(double)	subtracts money (error if insufficient)
deactivate()	sets active false
toString()	summary
👤 Step 2 — Customer
model/Customer.java
Fields
Field	Type
customerId	int
name	String
accounts	List<Account>
Constructor
Customer(int customerId, String name)

Initialise empty account list.

Methods
Method	Description
customerId()	returns ID
name()	returns name
accounts()	returns defensive copy
addAccount(Account)	adds account
removeAccount(Account)	removes account
toString()	summary
💸 Step 3 — Transaction
model/Transaction.java
Fields
Field	Type
transactionId	int
account	Account
type	TransactionType
amount	double
status	String
TransactionType Enum
DEPOSIT
WITHDRAWAL
Constructor
Transaction(int id, Account account, TransactionType type, double amount)

Default status = "PENDING"

Methods
transactionId()
account()
type()
amount()
status()
updateStatus(String)
toString()
⚙️ Step 4 — BankService (Abstract Class)
service/BankService.java
Fields
Field	Type
bankName	String
customers	Map<Integer, Customer>
transactions	List<Transaction>
transactionCounter	int
Constructor
BankService(String bankName)

Initialise all collections.

Methods
Method	Description
addCustomer(Customer)	adds customer
getCustomer(int)	returns customer
getAllCustomers()	unmodifiable map
createTransaction(int customerId, String accountNumber, TransactionType, double amount)	creates transaction
processNextTransaction()	processes first PENDING transaction
transactions()	unmodifiable list
bankName()	returns name
Rules — createTransaction()
throw exception if:
customer not found
account not found
account inactive
increment counter BEFORE ID assignment
processNextTransaction()

Steps:

find first PENDING transaction
set status to "PROCESSING"
call:
executeTransaction(Transaction txn);
perform account operation:
DEPOSIT → add money
WITHDRAWAL → subtract money
set status = "COMPLETED"
return transaction
return null if none
Abstract Method
protected abstract void executeTransaction(Transaction txn);
🏦 Step 5 — SavingsBank
service/SavingsBank.java
Behaviour
System.out.println("[SavingsBank] processing " + txn.type() + " for account " + txn.account().accountNumber());
🏢 Step 6 — BusinessBank
service/BusinessBank.java
Behaviour
System.out.println("[BusinessBank] high-value transaction: " + txn.amount());