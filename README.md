# SplitWise Application (OOPs)

A small Java console application that demonstrates how a Splitwise-like system can record shared expenses and calculate who owes money to whom.

## What it does

The sample creates three users in a **Goa Trip** group and records three expenses:

| Expense | Paid by | Split type | Resulting debts |
| --- | --- | --- | --- |
| Dinner, Rs. 900 | Harsh | Equal | Rahul owes Harsh Rs. 300; Kiran owes Harsh Rs. 300 |
| Tickets, Rs. 600 | Rahul | Exact amount | Harsh owes Rahul Rs. 250; Kiran owes Rahul Rs. 200 |
| Hotel, Rs. 1000 | Kiran | Percentage | Harsh owes Kiran Rs. 400; Rahul owes Kiran Rs. 350 |

The final balances are:

```text
Harsh balance: -50.0
Rahul balance: -200.0
Kiran balance: 250.0
```

A positive balance means the user should receive money; a negative balance means the user owes money.

## Project structure

```text
src/
  Main.java                 # Starts the example
  SplitWise.java            # Stores users/groups and totals balances
  User.java                 # A user with an ID and name
  Group.java                # Contains members, expenses, and debt records
  Expense.java              # Abstract base class for expenses
  EqualExpense.java         # Equal split implementation
  ExactAmountExpense.java   # Exact-share implementation
  PercentageExpense.java    # Percentage-share implementation
  Split.java                # One debt: debtor owes creditor an amount
```

## How the flow works

1. `Main` creates a `SplitWise` application instance.
2. It creates `User` objects and a `Group`.
3. An expense object is created with a payer and total amount.
4. `Group.addExpense()` calls `expense.calculateSplits(...)`.
5. The selected expense type produces `Split` objects, such as `Rahul owes Harsh Rs. 300`.
6. The group stores those splits.
7. `SplitWise.getOverallBalance(user)` reads every split:
   - adds the amount when the user is the creditor;
   - subtracts it when the user is the debtor.

## Expense types

All expense types inherit from the abstract `Expense` class and implement `calculateSplits(...)`. This is an example of **inheritance** and **runtime polymorphism**: `Group` works with the `Expense` type, while Java calls the correct implementation for the actual object.

### Equal expense

`EqualExpense` divides the total by the number of participants.

```text
Rs. 900 / 3 participants = Rs. 300 each
```

The payer's own share is not saved as a debt because they have already paid it.

### Exact amount expense

`ExactAmountExpense` uses the supplied amount at the same index as each participant.

```java
participants = [Harsh, Rahul, Kiran]
values       = [250.0, 150.0, 200.0]
```

The participant and value order must match.

### Percentage expense

`PercentageExpense` converts each supplied percentage into an amount.

```text
share = totalAmount * percentage / 100
```

For a Rs. 1000 bill split as `40%, 35%, 25%`, the shares are Rs. 400, Rs. 350, and Rs. 250.

## Run the project

Prerequisite: JDK 9 or newer (`List.of(...)` is used in `Main`).

From the project root:

```powershell
javac -d out src\*.java
java -cp out Main
```

## Current scope

This is an in-memory learning project. It does not yet validate that exact shares add up to the total, percentage values add up to 100, or that every participant belongs to the group. It also does not persist data or simplify debts into a minimal set of payments.
