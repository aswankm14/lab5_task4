import java.util.Scanner;

class Task4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter the first string:");
        String first = scanner.nextLine();

        System.out.println("Please enter the second string:");
        String second = scanner.nextLine();

        System.out.println("First string is: " + first);
        System.out.println("Second string is: " + second);

        String firstPlusSecond = first.concat(second);
        String secondPlusFirst = second.concat(first);

        System.out.println("First string + Second string: " + firstPlusSecond);
        System.out.println("Second string + First string: " + secondPlusFirst);

        System.out.println("Now lets compare the two concatenated strings...");

        boolean areTheSame = firstPlusSecond.equals(secondPlusFirst);

        if (areTheSame == true) {
            System.out.println("The two concatenated strings ARE the same!");
        }

        if (areTheSame == false) {
            System.out.println("The two concatenated strings are NOT the same!");
            System.out.println("This means the composition is alternating!");
        }

        scanner.close();

    }
}