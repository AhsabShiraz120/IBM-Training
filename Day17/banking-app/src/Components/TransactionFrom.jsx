import { useState } from "react";

function TransactionForm({data}) {
  const [name, setName] = useState("");
  const [amount, setAmount] = useState("");
  const [type, setType] = useState("Credit");
  const [transactions, setTransactions] = useState([]);
  function handleSubmit(e) {
    e.preventDefault();

    alert(
      `Transaction Successful!
      
Name: ${name}
Amount: ${amount}
Type: ${type}`
    );

    // Clear the form
    setName("");
    setAmount("");
    setType("Credit");
  }

  function TransactionHistory() {
    setTransactions((prevTransactions) => [
      ...prevTransactions,
      { name, amount, type },
    ]);
  }
  return (
    <div>
      <h2>Transaction Form</h2>
       <p>{data}</p>
      <form onSubmit={handleSubmit}>

        <div>
          <label>Customer Name:</label><br />
          <input
            type="text"
            value={name}
            onChange={(e) => setName(e.target.value)}
            required
          />
        </div>

        <br />

        <div>
          <label>Amount:</label><br />
          <input
            type="number"
            value={amount}
            onChange={(e) => setAmount(e.target.value)}
            required
          />
        </div>

        <br />

        <div>
          <label>Transaction Type:</label><br />
          <select
            value={type}
            onChange={(e) => setType(e.target.value)}
          >
            <option>Credit</option>
            <option>Debit</option>
          </select>
        </div>

        <br />

        <button type="submit" onClick={TransactionHistory}>
          Submit
        </button>
      </form>
      <div>
        <h3>Transaction History</h3>
        <ul>
          {transactions.length>0 && transactions.map((transaction, index) => (
            <li key={index}>
              {transaction.name} - {transaction.amount} - {transaction.type}
            </li>
          ))}
        </ul>
      </div>
    </div>
  );
}

export default TransactionForm;