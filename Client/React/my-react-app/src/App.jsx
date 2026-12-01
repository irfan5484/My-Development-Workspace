// import { useState } from 'react'
// import reactLogo from './assets/react.svg'
// import viteLogo from '/vite.svg'
// import './App.css'

import { Listrendering } from "./NestedComponents/Listrendering";
import Nested_components from "./NestedComponents/Nested_components"

function App() {
  // const [count, setCount] = useState(0)

  return (
    <>
      <h2>Nice to meet you Master <b style={{color:"red", background:"black"}}>Arthik</b>..!</h2>
      {/* <Nested_components/> */}
      <Listrendering/>
      <Listrendering />
      
    </>
  )
}

export default App;
