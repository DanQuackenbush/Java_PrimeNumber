/* Dan Quackenbush CISS  111 Program 6
This program takes a user inputted integer and gives us the prime factors in ascending order

 */
//import array list and scanner
import java.util.ArrayList;
import java.util.Scanner;

public class PrimeNumberRecursion {

    /*Method getFactors is designed to step through a prime factor finding algorithm in ascending order.
    This is done by repeating 3 steps until all prime factors are added to an array list. The list starts with user inputted n and a blank array list as params
    Step 1(BASE CASE) evaluate if n is equal to 1. When the problem eventually gets to here this stops the method
    Step 2 if n is divisible by 2 add 2 to the factorList after adding 2 to the list we restart the algorithm with n/2 and the current factor list passed as params
    Step 3 for all numbers not 1 or divisible by 2 we start trying to divide by incrementing odd # starting with 3 and once we reach a number divisible by an odd #...
    S3 CON'T-That # is then added to the factor list and n is divided by it. the algorithm then starts again with n/x and the current factor list being passed to it.

    Please not this algorithm is designed to look in ascending order for primes by checking the lowest possible prime factors first

    @param int n: user inputted number...modified each time it's called via step 2 or 3
    @param ArrayList(Integer) factorList: current factor list, starts blank and adds prime numbers via step 2 or 3

     */
    private static void getFactors(int n, ArrayList<Integer> factorList) {
        if (n == 1)
        {
            return; // Base case: when n = 1, algorithm stops.
        }
        if (n % 2 == 0) {
            factorList.add(2);
            getFactors(n / 2, factorList);
        } else {
            //Check each prime number for factor possibility starting with 3. Note non-prime odd numbers will not be added as factors as each non-prime, prime factor has been checked and added or skipped before
            //EX: any m at this step divisible by 9 should have a 3 added, and therefore have n/3 applied, to its prime factor list BEFORE x = 9
            int x = 3;
            while (n % x != 0) {
                x += 2;
            }
            factorList.add(x);
            getFactors(n / x, factorList);
        }

    }
    //NOTE I originally put my variables into the Gaddis selection sort to start however, this algorithm should naturally list prime factors in ascending order

    /*Main method starts by asking user for integer up to 100K. Then creates an ArrayList object to pass to getFactors and hold the factor list.
      The method then runs getFactors and prints the factor listing along with n
     */

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a positive integer up to 100,000,000, please note a prime number will return itself: ");
        int number = keyboard.nextInt();
        ArrayList<Integer> primeFactorsList = new ArrayList<>();
        getFactors(number, primeFactorsList);
        //print blank line for formatting
        System.out.println();
        //Print out requested information
        System.out.print("The Prime factors of " + number + " in ascending order are: " +primeFactorsList);
        }
    }
