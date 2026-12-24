
## Part 2: Warm-ups

### A1. Electricity bill

**1. Why can't we multiply all 350 units by Rs 4.50?**

Each slab has a different rate. The code calculates
the charges separately for each slab so that no unit
is charged twice.

**2. Why is returning the amount more useful than printing it?**

Returning the amount allows us to reuse it for further
calculations, such as adding taxes or calculating the
total bill for multiple customers.

### A2. Marks analysis

**1. Why does a classmate's program print Average: 66.00?**

The most likely mistake is integer division.
Both the sum and array length are integers, so the
decimal part is lost before conversion to double.

**2. Does the second-highest logic work for {91, 91, 60}?**

Yes. The second-highest distinct mark is 60 because
91 is already the highest mark. Duplicate values
are not considered separate ranks.

**3. Why does the reversing loop stop at the middle?**

Each iteration swaps two elements from opposite ends.
If the loop continues to the end, the elements will
be swapped again, restoring the original array.
