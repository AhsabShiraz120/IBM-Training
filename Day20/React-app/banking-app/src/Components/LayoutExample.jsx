import { useLayoutEffect } from "react";

function LayoutExample() {
  useLayoutEffect(() => {
    console.log("Runs before paint");
  }, []);

  return <h2>Hello React</h2>;
}

export default LayoutExample;