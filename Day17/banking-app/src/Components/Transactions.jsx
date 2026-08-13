import { useState, useCallback } from "react";

function Transactions() {
  const [count, setCount] = useState(0);

  const show = useCallback(() => {
    alert("Hello");
  }, []);

  return (
    <div>
      <button onClick={show}>Show</button>

      <button onClick={() => setCount(count + 1)}>
        Count {count}
      </button>
    </div>
  );
}

export default Transactions;