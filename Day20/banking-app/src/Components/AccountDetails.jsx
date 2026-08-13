import { useState } from "react";

function AccountDetails() {
  const [balance, setBalance] = useState(1000);
  const [amount, setAmount] = useState(0);
  const [error, setError] = useState(false);

  function Credit() {
    setBalance(balance + amount);
    setError(false);
  }

  function Debit() {
    if (balance - amount >= 0) {
      setBalance(balance - amount);
      setError(false);
    } else {
      setError(true);
    }
  }

  return (
    <div>
      <h2>Account</h2>

      <p style={{ color: balance > 100 ? "green" : "red" }}>Balance: {balance}</p>

      <input
        type="number"
        value={amount}
        onChange={(e) => setAmount(Number(e.target.value))}
      />

      <br /><br />

      <button onClick={Credit}>Credit</button>
      <button onClick={Debit}>Debit</button>

      {error && (
        <p style={{ color: "red" }}>Cannot Debit</p>
      )}
    </div>
  );
}

export default AccountDetails;