// Styling2.jsx
import React from "react";

function Styling2() {
  const myStyle = {
    color: "white",
    backgroundColor: "green",
    padding: "12px",
    borderRadius: "5px"
  };

  return (
    <div>
      <h2 style={myStyle}>Internal Styling in React</h2>
    </div>
  );
}

export default Styling2;
