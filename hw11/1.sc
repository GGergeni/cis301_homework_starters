// #Sireum #Logika

import org.sireum._

//updates seq so seq(pos) = newVal
//i.e. if seq was ZS(5,1,4,7), pos was 2, and newVal was 100,
//then function changes seq to: ZS(5,1,100,7)
def setPos(seq: ZS, pos: Z, newVal: Z): Unit = {
  //YOU DO THIS
  //Write the function contract (including Requires, Modifies, and Ensures)
  //When you finish, the file should be Logika verified
  Contract(
    Requires(0 <= pos, pos < seq.size),
    Modifies(seq),
    Ensures(
      seq == In(seq)(pos -> newVal)
    )
  )

  seq(pos) = newVal
}

/////////// Test code ////////////////
var test: ZS = ZS(5,1,4,7)
setPos(test, 2, 100)
println("Updated sequence: ", test)
assert(test == ZS(5,1,100,7))

test = ZS(7,11)
setPos(test, 0, -5)
println("Updated sequence: ", test)
assert(test == ZS(-5,11))

setPos(test, 1, 17)
println("Updated sequence: ", test)
assert(test == ZS(-5,17))