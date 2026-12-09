// #Sireum #Logika

import org.sireum._

//isSorted returns whether nums is sorted in ascending order
//isSorted(1,3,4,4,6) -> true
//isSorted(1,3,4,3,6) -> false

def isSorted(nums: ZS): B = {
  //YOU DO THIS
  //Write the function contract (including Requires and Ensures)
  //HINT: in your postcondition, you can have something like:
    //Res[B] == T _>: (some statement describing what nums must look like for the function to return true)
    //Res[B] == F _>: (some statement describing what nums must look like for the function to return false)
  //Next, write the loop invariant below
  Contract(
    Ensures(
      Res[B] == T __>: All(0 until nums.size - 1)(j => nums(j) <= nums(j + 1)),
      Res[B] == F __>: Exists(0 until nums.size - 1)(j => nums(j) > nums(j + 1)),
    )
  )

  var sorted: B = true
  var i: Z = 0
  while (i < nums.size-1) {
    //YOU DO THIS
    //Write the loop invariant block (including Modifies and all invariants needed)
    //When you finish (and have also written the function contract), the file should be
    //Logika verified
    //HINT: you will want your invariants to look similar to your postconditions, but using "sorted"
      //instead of "Res[B]"
      Invariant(
        Modifies(sorted, i),
        0 <= i,
        i <= nums.size - 1 | i == 0,
        sorted == T __>: All(0 until i)(j => nums(j) <= nums(j + 1)),
        sorted == F __>: Exists(0 until i)(j => nums(j) > nums(j + 1)),
      )

    if (nums(i) > nums(i+1)) {
      sorted = false
    }
    i = i + 1
  }

  return sorted
}

///////// Test code ///////////
var test: ZS = ZS(1,3,4,4,6)
var sort: B = isSorted(test)
assert(sort == true)

test = ZS(1,3,4,3,6)
sort = isSorted(test)
assert(sort == false)

test = ZS(2,3)
sort = isSorted(test)
assert(sort == true)