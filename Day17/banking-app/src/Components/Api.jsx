import { useState, useEffect } from "react";

function Api() {
    const [count, setCount] = useState(0);
    const [users, setUsers] = useState([]);

    useEffect(() => {
        async function fetchUsers() {
            try {
                const response = await fetch('https://jsonplaceholder.typicode.com/users');
                const data = await response.json();
                setUsers(data);
                console.log(data);
            } catch (error) {
                console.log(error);
            }
        }

        fetchUsers();
    }, [count]);

    return (
        <div>
            <h2>{count}</h2>
            <button onClick={() => setCount(count + 1)}>
                Increment
            </button>
            <ol>
                {users.map((user) => (
                    <li key={user.id}>
                        {user.name} - {user.email}
                    </li>
                ))}
            </ol>
        </div>
    );
}

export default Api;