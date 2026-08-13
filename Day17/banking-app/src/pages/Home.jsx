import { Link } from 'react-router-dom';

function Home() {
    return (
        <nav>
         <Link to='/'>Home </Link>
         <Link to='/About'>About </Link>
         <Link to='/Account'>Account</Link>
         <Link to='/Api'>Api</Link>
        </nav >
    )
}

export default Home;