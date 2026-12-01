import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // 1.Write a program to find all of the longest word in a given dictionary.
        System.out.println("Q1: ");

        String arrayDictionary[] = {"cat","dog","red","is","am"};
        int stringLenght = arrayDictionary[0].length();
        for(int i = 0;i<arrayDictionary.length;i++){
            if (stringLenght <= arrayDictionary[i].length()) {
                System.out.print("\"" + arrayDictionary[i] + "\",");
            }
        }
        System.out.println();



        // 2.Write a program that displays the number of occurrences of an element in the array.
        System.out.println("Q2: ");

        int arrayNummbers []={1,1,1,3,3,5};

        int numberToSearch = 1;
        do {

            System.out.println("Please Enter number to search (enter 0 to exit)");
            numberToSearch = input.nextInt();
            int count = 0;
            for(int n : arrayNummbers){
                if(numberToSearch == n ){
                    count++;
                }
            }
            System.out.println(numberToSearch+" occurs "+count);

        }while (numberToSearch != 0);



        // 3.Write a program to find the k largest elements in a given array. Elements in the array can be in any order.
        System.out.println("Q3: ");

        int arrayLargeNumbers []= {1,4,17,7,25,3,100};
        System.out.println("Please Enter how many Largest number to find: ");
        int userLarge = input.nextInt();
        if (userLarge> arrayLargeNumbers.length){
            System.out.println("Invalid index");
        }else{
            Arrays.sort(arrayLargeNumbers); // 1, 3 , 4 , 7 , 17, 25, 100
            System.out.println(userLarge +" largest elements of the said array are: ");
            for(int i = 1; i<=userLarge;i++){
                System.out.print(arrayLargeNumbers[arrayLargeNumbers.length -i]+", ");
            }
            System.out.println();
        }



        // 4.Create a method to reverse an array of integers. Implement the method without creating a new array.
        System.out.println("Q4: ");

        ArrayList<Integer> arrayIntegers = new ArrayList<>();

        arrayIntegers.add(5);
        arrayIntegers.add(4);
        arrayIntegers.add(3);
        arrayIntegers.add(2);
        arrayIntegers.add(1);

        System.out.println("The Original Array: ");
        System.out.println(arrayIntegers);

        System.out.println("The Reversed Array: ");
        System.out.println(getReversedArray(arrayIntegers));




        // 5.Write a menu driven Java program with following option:
        System.out.println("Q5: ");

        int userChoose = 0;

        ArrayList<Integer> arrayElements = new ArrayList<>();
        do{

            //  the size of the array should be entered by the user.
            System.out.println("1. Accept elements of an array\n" +
                    "2. Display elements of an array\n" +
                    "3. Search the element within array\n" +
                    "4. Sort the array\n"+
                    "5. To Stop.");
            userChoose = input.nextInt();


            switch (userChoose){
                case 1:
                    System.out.println("Please Enter the size of the Array: ");
                    int userSizeArray = input.nextInt();
                    for(int i =0;i<userSizeArray;i++){
                        System.out.println("Please Enter Number to the Array:");
                        int arrayUserNumbers  = input.nextInt();
                        arrayElements.add(arrayUserNumbers);
                    }
                    break;

                case 2:
                    System.out.println("The Element in the Array is: ");
                    System.out.println(arrayElements);
                    break;

                case 3:

                    System.out.println("Enter the Element to Search: ");
                    int userSearch = input.nextInt();
                    for(int i : arrayElements){
                        if (i == userSearch){
                            System.out.println("it is found at index "+arrayElements.get(i));
                        }else{
                            System.out.println("it is NOT found.");
                        }
                    }

                    break;

                case 4 :
                    Collections.sort(arrayElements);
                    System.out.println("Array after sorting: ");
                    System.out.println(arrayElements);
                    break;

                case 5:
                    break;

                default:
                    System.out.println("invalid number");
            }

        }while (userChoose !=5);

        System.out.println("Program is END.");





        // 6.Create a method that generates a random number within a given range. Allow the user to specify the range and call the method to display random numbers.
        System.out.println("Q6: ");

        System.out.println("Enter the minimum value of the range: ");
        int miniRange = input.nextInt();
        System.out.println("Enter the maximum value of the range: ");
        int maxRange = input.nextInt();
        System.out.println("Enter the number of random numbers to generate: ");
        int generateNumber = input.nextInt();
        System.out.println(generateNumber+ " Random Numbers within the specified range: ");
        getRandomNumber(maxRange,miniRange,generateNumber);


        // 7.Write a program that checks the strength of a password. Create a method that evaluates a password based on criteria like length, inclusion of special characters, and uppercase/lowercase letters.
        System.out.println("Q7: ");

        System.out.println("Enter a Password: ");
        String userPassword = input.nextLine();

        int totalScorre = 0;
        totalScorre = (checkLength(userPassword))+(checkSpecialCharacters(userPassword))+(checkUpperCaseLowerCase(userPassword));

        if (totalScorre >= 8){
            System.out.println("Password is Strong");
        }else if (totalScorre >= 5){
            System.out.println("Password is Moderately Strong");
        }else{
            System.out.println("Password is Weak");
        }


        // 8.Create a method that generates the Fibonacci sequence up to a specified number of terms.
        System.out.println("Q8: ");

        System.out.println("Enter the number of Fibonacci terms to generate: ");
        int  userFibon = input.nextInt();

        getFibonacci(userFibon);






    }

    // Method for  Q4 to Reverse an array
    public static ArrayList<Integer> getReversedArray ( ArrayList<Integer> arr){

        for(int i = arr.size()-1;i>= 0;i--){

            arr.add(arr.get(i));
            arr.remove(i);

        }

        return arr;

    }


    // Method for Q6 to generates a random number
    public static void getRandomNumber (int max, int min,  int num ){
        int range  = max - min + 1;
        for(int i = 0; i<num;i++){
            int randomNumber = (int)(Math.random() * range) + min;
            System.out.print(randomNumber+", ");
        }
        System.out.println();
    }

    // Method for Q7
    public static int checkLength  (String pas){

        int score1 = 0;
        if (pas.length() >= 8){
            return score1 = 3;
        }else if(pas.length() >= 6){
            return score1 = 2;
        }else{
            return score1 = 0;
        }

    }

    // Method for Q7
    public static int checkSpecialCharacters  (String pas){

        int score2 = 0;
        if ( pas.contains("@") || pas.contains("#") || pas.contains("$") || pas.contains("_") || pas.contains("&") ){
            return score2 = 2;
        }else{
            return score2 = 0;
        }

    }

    // Method for Q7
    public static int checkUpperCaseLowerCase ( String pas ){

        int score3 = 0;
        boolean lower = false;
        boolean upper = false;

        for (char c :pas.toCharArray()){
            if (Character.isLowerCase(c)) {
                lower = true;
            } else if(Character.isUpperCase(c)){
                upper = true;
            }
        }

        if (lower && upper){
            return score3 = 3;
        }else{
            return score3 = 0;
        }

    }


    // Method for Q8
    public static void getFibonacci (int f){

        int first = 0;
        int second = 1;

        for (int i = 0; i < f; i++){

            System.out.print(first + ", ");

            int next = first + second;

            first = second;
            second = next;
        }


    }








}