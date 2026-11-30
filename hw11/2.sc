// #Sireum #Logika

import org.sireum._

//update a so each a(pos) = pos
//i.e. ZS(0, 1, 2, ...)
def setToPos(a: ZS): Unit = {
  //YOU DO THIS
  //Write the function contract (including Requires, Modifies, and Ensures)
  //Next, write the loop invariant below

  var pos: Z = 0
  while (pos < a.size) {
    //YOU DO THIS
    //Write the loop invariant block (including Modifies and all invariants needed)
    //When you finish (and have also written the function contract), the file should be
    //Logika verified

    a(pos) = pos
    pos = pos + 1
  }
}

/////////// Test code ////////////////
var test: ZS = ZS(2,4,6,8,10)
setToPos(test)
println("Updated sequence: ", test)
assert(test == ZS(0,1,2,3,4))

test = ZS(7,11)
setToPos(test)
println("Updated sequence: ", test)
assert(test == ZS(0,1))

test = ZS()
setToPos(test)
println("Should be an empty sequence: ", test)
assert(test == ZS())