# Prime Number Factorization (Recursion)

**Author:** Dan Quackenbush  

This program takes a user-input integer and calculates its **prime factors in ascending order** using recursion.


## How It Works
The program implements a recursive method `getFactors' that builds the list of prime factors.
The method uses the algorithim below:

1. **Base Case:**  
   - If `n == 1`, the recursion stops.

2. **Even Numbers:**  
   - If `n` is divisible by 2, add `2` to the factor list and recurse with `n / 2`.

3. **Odd Divisors:**  
   - If `n` is not divisible by 2, the algorithm checks odd numbers starting with 3.  
   - When a divisor is found, it is added to the factor list and recursion continues with `n / divisor`.

This guarantees the factors are found in **ascending order**, since smaller prime factors are always checked first.

---

## Requirements
- Java JDK 8 or higher
- `PrimeNumberRecursion.java`

---

## To Run
1. Compile the program:
   ```bash
   javac PrimeNumberRecursion.java
