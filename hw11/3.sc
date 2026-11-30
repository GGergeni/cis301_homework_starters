// #Sireum #Logika

import org.sireum._

//reverse sequence

//updates a sequence to be its reverse
//e.g. if seq is (1,2,3) then it will be updated
//to be (3,2,1)
def reverseSeq(seq: ZS): Unit = {
  //YOU DO THIS
  //Write the function contract (including Requires, Modifies, and Ensures)
  //Next, write the loop invariant below


  var i: Z = 0
  while (i < seq.size/2) {
    //YOU DO THIS
    //Write the loop invariant block (including Modifies and all invariants needed)
    //When you finish (and have also written the function contract), the file should be
    //Logika verified

    var temp: Z = seq(i)
    seq(i) = seq(seq.size-i-1)
    seq(seq.size-i-1) = temp
    i = i + 1
  }
}

/////////// Test code /////////////////
var list: ZS = ZS(1,2,3)
reverseSeq(list)

assert(list == ZS(3,2,1))

list = ZS()
reverseSeq(list)
assert(list == ZS())

list = ZS(5)
reverseSeq(list)
assert(list == ZS(5))

list = ZS(5,2)
reverseSeq(list)
assert(list == ZS(2,5))