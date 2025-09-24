package com.pluralsight;

public class MathApp {
    static void main() {

// Question 1

    // Step 1 : Create salary variables  for Bob and Gary
    double bobSalary = 40_000;
    double garySalary = 42_000;

    // Step 2 : Find the highest salary
    double highestSalary = Math.max (bobSalary,garySalary);

    // Step 3 : Print Result
    System.out.println("The highest salary is" + " " + " $ "+ highestSalary );

// Question 2

        // Step 1 : Creating car price and truck price variables
        double carPrice = 34_200_000 ;
        double truckPrice = 54_500_00 ;

        // Step 2 : Find the lowest price
        double lowestPrice = Math.min(carPrice, truckPrice);

        // Step 3 : Print Result
        System.out.println("The cheaper vehicle is for" + " " + "$" +lowestPrice);

// Question 3

        // Step 1 : Define the Radius
        double radiusInCm = 7.25;

        // Step 2 : Calculate Area
        double area = Math.PI * radiusInCm * radiusInCm;

        // Step 3 : Print the Result
        System.out.println("The area of this circle is" + " " + area +" " + "cm2");

// Question 4

        // Step 1 : Set the variable
        double number = 5.0;

        // Step 2 : Calculate the square root
        double sqrtValue = Math.sqrt(number);

        // Step 3 : Print the Result
        System.out.println("The square root of" + number + "is" + sqrtValue);

// Question 5

        // Step 1 : Setting the variables
        int x1 = 5 ;
        int x2 = 85;
        int y1 = 10;
        int y2 = 50;

        // Step 2 : Calculating the distance
        double distance = Math.sqrt(Math.pow( x2 - x1, 2 ) + Math.pow( y2 - y1 , 2));

        // Step 3 :
        System.out.println("Distance: " + distance + " " + "cm");


// Question 6

        // Step 1 :
        double value = -3.8;

        // Step 2 :
        double absValue = Math.abs(value);

        // Step 3 :
        System.out.println("Absolute value: " + absValue);

// Question 7

        // Step 1 : Generate random number
        double randomNumber = Math.random();

        // Step 2 : Print the Result
        System.out.println("Random Number : " + randomNumber);

// Question 8

        // Step 1 : Set number of days
        int days = 24;

        // Step 2 : Convert days to hours
        int hours = days * 24;

        // Step 3 : Convert hours to minutes
        int minutes = hours * 60;

        // Step 4 : Print the Result
        System.out.println("Minutes in" + " " + days + " "+ "days" + " "+ minutes);

        // Bonus Calculation - Calculating Seconds
        long seconds = ( long ) minutes * 60;

        // Calculating Miliseconds
        long miliseconds = seconds * 1000;

        System.out.println("Milisecond in" + " "+ days + " " + "days : " + miliseconds);

    }
}
