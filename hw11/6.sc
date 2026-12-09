// #Sireum #Logika

import org.sireum._

/*
This file describes a simple fan:
    - Fan speeds are from 0-5
    - If the fan is on, then the speed must be at least 1
    - If the fan is off, then the speed must be 0
    - The fan can be made to rotate at speeds greater than or equal to 3
    - The fan can only change speeds one at a time (so jumps from speed 1 to 4 are not allowed)
        - Consequently, the fan speed must be 1 to turn the fan off (so it can go down by 1 to 0)
 */


/*
INSTRUCTIONS:
Complete the function contract for each function below (including Requires, Modifies, and Ensures).
For each function, only allow parameters that would not cause you to violate your global invariants.
In each set of postconditions, describe how the function changes the global variables.
When you finish, try to Logika verify your file. You should find that several lines in the "test code" at the bottom
  do NOT verify -- this is good, as they are examples of trying to make function calls that would violate global
  invariants. Make sure each of those function calls are NOT verified, and then comment them out one at a time.
When each of the marked function calls are commented out, your file should be Logika verified.
HINT: look at the function contracts for turnOn and stopRotate as examples.

*/

//these are the global variables
var fanOn: B = false
var rotateOn: B = false
var curSpeed: Z = 0

//These are the global invariants. They should be true at the beginning of each
//function call, and should still be true by the end of each function call.
@spec def inv = Invariant(
  curSpeed >= 0,
  curSpeed <= 5,
  fanOn == true __>: curSpeed > 0,
  fanOn == false __>: curSpeed == 0,
  rotateOn == true __>: curSpeed >= 3
)

def setSpeed(speed: Z): Unit = {
  //YOU DO THIS
  //Write the function contract (including Requires, Modifies, and Ensures)
  Contract(
    Requires(
      0 <= speed,
      speed <= 5,
      curSpeed - 1 <= speed,
      speed <= curSpeed + 1,
      rotateOn == T __>: speed >= 3
    ),
    Modifies(curSpeed, fanOn),
    Ensures(
      curSpeed == speed,
      speed == 0 __>: fanOn == F,
      speed > 0 __>: fanOn == T
    )
  )
  curSpeed = speed
  if (curSpeed == 0) {
    fanOn = false
  } else {
    fanOn = true
  }
}

def turnOn(): Unit = {
  //THIS FUNCTION CONTRACT IS COMPLETE
  Contract(
    Requires(fanOn == F),
    Modifies(curSpeed, fanOn),
    Ensures(
      fanOn == T,
      curSpeed == 1
    )
  )

  curSpeed = 1
  fanOn = true
}

def turnOff(): Unit = {
  //YOU DO THIS
  //Write the function contract (including Requires, Modifies, and Ensures)
  Contract(
    Requires(curSpeed == 1),
    Modifies(curSpeed, fanOn),
    Ensures(
      curSpeed == 0,
      fanOn == F
    )
  )
  curSpeed = 0
  fanOn = false
}

def makeRotate(): Unit = {
  //YOU DO THIS
  //Write the function contract (including Requires, Modifies, and Ensures)
  Contract(
    Requires(curSpeed>= 3),
    Modifies(rotateOn),
    Ensures(rotateOn == T)
  )
  rotateOn = true
}

def stopRotate(): Unit = {
  //THIS FUNCTION CONTRACT IS COMPLETE
  Contract(
    Requires( rotateOn == T ),
    Modifies(rotateOn),
    Ensures( rotateOn == F )
  )

  rotateOn = false
}

////////////////// Test code ////////////////

assert(!fanOn)
assert(curSpeed == 0)
assert(!rotateOn)

turnOn()

assert(fanOn)
assert(curSpeed == 1)

setSpeed(2)
assert(curSpeed == 2)
/*
//The line below should NOT be verified, as we can't turn off a fan with speed 2
//comment it out to skip it
turnOff()
*/

setSpeed(1)
turnOff()
assert(!fanOn)
assert(curSpeed == 0)

turnOn()
assert(fanOn)
assert(curSpeed == 1)

setSpeed(0)
assert(!fanOn)
assert(curSpeed == 0)
/*
//The line below should NOT be verified, as we can't make an off fan have speed 2
//comment it out to skip it
setSpeed(2)
*/

setSpeed(1)
assert(fanOn)
assert(curSpeed == 1)
/*
//The line below should NOT be verified, as we can't jump from speed 1 to 3
//comment it out to skip it
setSpeed(3)
*/

setSpeed(2)
assert(curSpeed == 2)

setSpeed(1)
assert(curSpeed == 1)
/*
//The line below should NOT be verified, as we can't make a fan rotate at speed 1
//comment it out to skip it
makeRotate()
*/

setSpeed(2)
assert(!rotateOn)
/*
//The line below should NOT be verified, as we can't make a fan rotate at speed 2
//comment it out to skip it
makeRotate()
*/

setSpeed(3)
makeRotate()
assert(curSpeed == 3)
assert(rotateOn)
/*
//The line below should NOT be verified, as we can't make a rotating fan have speed 2
//comment it out to skip it
setSpeed(2)
*/

stopRotate()
assert(!rotateOn)
assert(curSpeed == 3)