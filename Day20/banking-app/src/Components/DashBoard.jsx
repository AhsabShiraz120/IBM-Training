import Account from './Account'
import TransactionForm from './TransactionFrom.jsx'
import Api from './Api.jsx'
import Reducer from './Reducer.jsx'
import LayoutExample from './LayoutExample.jsx'
import Ref from './Ref.jsx'
import Callback from './Callback.jsx'
function DashBoard({ data }) {


    return (
        <div >
            <h1>Dashboard</h1>

            <div >

                <div >
                    <Account />
                </div>
                <div>
                    <TransactionForm data={data} />
                </div>
                <div>
                    <h2>useEffectHook</h2>
                    <Api />
                </div>
                <div>
                    <h2>useReducerHook</h2>
                    <Reducer />
                </div>
                <div>
                    <h2>useLayoutEffectHook</h2>
                    <LayoutExample />
                </div>
                <div>
                    <h2>useRef</h2>
                    <Ref />
                </div>
                <div>
                    <h2>useCallback</h2>
                    <Callback />
                </div>
            </div>
        </div>

    )
}

export default DashBoard;