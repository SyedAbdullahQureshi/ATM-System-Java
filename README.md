# ATM simulator · Java 17

An interactive cash dispenser for practicing transaction validation. Each run
starts with PKR 10,000 in a simulated account. Try a withdrawal of 1,500,
then a withdrawal of 9,000. The second request should leave PKR 8,500 intact.

```sh
java Atm.java
```

Use `balance`, `deposit 500`, `withdraw 1500`, `history` and `exit`.
Amounts are whole rupees. Deposits and withdrawals must be positive multiples
of 100. The withdrawal ceiling is PKR 5,000 per session. Failed operations
leave balance, withdrawal allowance and transaction history unchanged.

## Verify

```sh
javac Atm.java AtmTest.java
java AtmTest
```

The ledger uses checked integer arithmetic. State lasts for one process.
Use synthetic values only. This simulator has no card reader, PIN collection,
bank integration or persistent account storage.
