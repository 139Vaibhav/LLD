# Question
"Let's design a Vending Machine.

A customer should be able to select a product, insert money, and purchase it. The machine should dispense the product and return any remaining change.

Take your time. How would you approach this problem?"

## Step 1 - Requirement clarification
- What are the method of payments we are supporting (is it only cash or cards also)
- What kind of products are we looking for here (for example in few vending machines where they sell beverages, they have option for hot and cold, so are we kepping any such segregation)
- What will happen if a kind of product is not available or finished? - Inventory should be updated after every transaction
- What will happen if the vending machine not have enough change to return the leftover money? - transaction would be incomplete and the customer would be informed and all the money would be returned
- How much time are we waiting for before any transaction is marked cancel? Like once the money is inserted but selection is not made, or full amount is not inserted, then after what time should throw the remaining money - Expires after 2 minutes of inactivity

## Step 2 - Actors and Use Cases
- Customer
    - Selects a product
    - Makes payment
    - Collects the product
    - Collects the change
    - Cancels a transaction
    - Receives a refund if the transactions fails
- Admin
    - Adds new products
    - Add and collect cash from the machine
    - monitor machine health
    - Updates the inventory after every transaction - this should be automatic
    - Calculates the change - automatic
    - Throws errors if any exceptions (not enough change, not enough money, timeout) - automatically

## Step 3 - Functional Requirements
- Customer should be able to selet a product -> Machine validates product availability.
- Customer should be able to do the payment -> Customer can insert cash incrementally
- Machine should be able to receive the payment -> Machine maintains the current transaction balance
- Machine should be able to dispense the product -> dispencing happens only after successful payment validation
- Machine should be able to update the inventory -> Inventory decrement happens only after successful dispensing
- Machine should be able to return the change -> Machine calculates and returns the change
- Admin should be able to add the products
- Admin should be able to add cash in the machine
- Customer can cancel a transaction and receive a refund.
- Machine automatically expires inactive transactions after two minutes.
- Machine handles dispensing failures and payment/refund recovery.

### Non functional requirement
- The classes should be extensible for more products in the future
- The transactions should be threadsafe
- The codebase should be easily testable - Business logic should be decoupled from physical hardware interactions.

### Out of scope
- In this case, lets assume only cash and coins supported
- Heating/Cooling mechanism is out og scope for now

## Step 4 - Identify core entities and responsibilities
- VendingMachine - Represents the machine and coordinates its operations.
- Product - Should store details of product like productId, cost
- ProductInventory - Should store the product and count
- CashInventory - Should store the amount and denominations left
- PaymentProcessor - Handles the money inserted and payment validation
- ChangeCalculator - Determines which denominations can fulfill the change
- DispensingService - Handles dispensing a product.
- TransactionStatus - Represents the transaction lifecycle.

Classes- 

TransactionStatus
- enum
    - IN_PROGRESS
    - COMPLETED
    - FAILED
    - CANCELLED
    - EXPIRED

Product
- attributes
    - productId: int or uuid
    - name: String
    - cost: int
    - description: String
    

ProductInventory
- attributes
    - Map<ProductId, Integer> inventory;
- methods
    - isProductAvailable(productId): boolean
    - void addStock(ProductId productId, int quantity);
    - boolean reserveStock(ProductId productId);
    - void releaseStock(ProductId productId);

Denomination
- enum
    - 500
    - 100
    - ...etc

CashInventory
- attributes
    - Map<Denomination, Integer> cashInventory


PaymentProcessor
- attributes
    - amountReceived: int
- methods
    - calculateReturnAmount(int amountReceived, productInventory productId)
    - calculateChange(int amountReceived)
    - updateTransactionStatus
    - callDispenseService
    - updateProductInventory
    - updateCashInventory
    - 

ChangeCalculator
- attributes
    - CashInventory cash
- methods
    - calculateChange(int amountReceived, CashInventory cash)

Vending Machine
- attributes
    - 
- methods
    - updateTransactionStatus
    - ProductInventoryService
    - PaymentProcessorService
    - updateProductInventory
    - updateCashInventory
    - DispenseService


The userflow ->
VendingService -> updateTransactionStatus -> PaymentProcessor -> ChangeCalculator -> CashInventory -> PaymentProcessorValidation -> DispenseService -> updateCashInventory -> updateProductInventory -> updateTransactionStatus

## Step 5 Class Relationships
Relationship	Your answer	Final recommendation
VendingMachine — ProductInventory	1:1	Correct
VendingMachine — CashInventory	1:1	Correct
VendingMachine — PaymentProcessor	1:1	Correct
VendingMachine — ChangeCalculator	1:1	Correct
VendingMachine — DispensingService	1:1	Correct
VendingMachine — Transaction	1:N	Correct
ProductInventory — Product	1:N	Correct
Transaction — Product	M:N	Reconsider
Transaction — TransactionStatus	1:1	Model differently
CashInventory — Denomination	1:N	Correct