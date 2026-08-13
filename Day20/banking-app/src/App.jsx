import { useState } from 'react'
import './App.css'
import DashBoard from './Components/DashBoard.jsx'
function App() {
  const [count, setCount] = useState(0);
  const [name, setName] = useState("");
  function handleClick() {
    setCount(count + 1);
  }

  const list = [1, 2, 3, 4, 5, 6]
  return (
    <div>
      <h1>Banking Application</h1>
      {/* <p>useState</p>
      <h1>Count: {count}</h1>
      <button onClick={handleClick}>Click</button>
      <ul>
        {list.map((item,index)=><li key={index}>{item}</li>)}
      </ul>
      <input type="text" value={name} onChange={(e)=>{setName(e.target.value)}}></input>
      <h2>{name}</h2> */}
      <DashBoard data={"PropDrilling practise"}/>
    </div>
  )
}

export default App
