import { useDispatch, useSelector } from "react-redux";
import { credit, debit } from "../features/accountSlice";

function Account() {

    const balance = useSelector(
        state => state.account.balance
    );

    const dispatch = useDispatch();

    return (
        <div>

            <h2>Account</h2>

            <h3>Balance: ₹{balance}</h3>

            <button
                onClick={() => dispatch(credit(1000))}
            >
                Credit ₹1000
            </button>

            <button
                onClick={() => dispatch(debit(500))}
            >
                Debit ₹500
            </button>

        </div>
    );
}

export default Account;