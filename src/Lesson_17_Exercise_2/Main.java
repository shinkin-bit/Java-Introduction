package Lesson_17_Exercise_2;

import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        /* EXERCISE 2a: Easy Calculator (Now with Methods)
         *
         * Use the same Calculator, we've made in Exercise 1a and remake it with methods!
         * In addition, make it so that the calculator asks if you'd like to continue, you can then say "y" if you do!
         * Think how this "infinite" loop could be made! (Hint: Lesson Loops)
         *
         * Estimated Time: 30-45 minutes
         *
         */
        Calculator();
        MiningGame();


        /* EXERCISE 2b: Basic Resource Miner Game (Now with methods)
         * We will refactor (rewrite) the Classic Resource Miner Game with Methods. This will CLEAN IT UP significantly!
         *
         * With this, change it to so the User can input how many blocks they want to harvest before the game ends!
         *
         * Estimated Time ~60+ minutes
         *
         */


    }

    // ----- Calculator Code ------ \\
    public static void Calculator() {
        System.out.println("Welcome to Shinkin's super duper calculator!");
        boolean PerformOperation = true;
        {
            while (PerformOperation) {
                String operation = getOperation();
                System.out.println("What will your first number be?: ");
                double FirstNum = getNumber();
                System.out.println("What will your second number be?: ");
                double SecondNum = getNumber();
                System.out.println("----------------");
                System.out.println("Performing calculation....");
                System.out.println("----------------");
                Calculate(FirstNum, SecondNum, operation);
                System.out.println("Would you like to perform another calculation?: (yes/no) ");
                String again = scanner.next().toLowerCase();

                while (!again.equalsIgnoreCase("yes") && !again.equalsIgnoreCase("no")) {
                    System.out.println("Invalid input. Please respond with yes / no: ");
                    again = scanner.next();
                }

                PerformOperation = again.equalsIgnoreCase("yes");
            }

        }
    }


    // ----- Calculator Methods ----- \\
    static String getOperation() {
        while (true) {
            System.out.println("What operation would you like to perform today?: ");
            String operator = scanner.next().toLowerCase();
            switch (operator) {
                case "addition", "plus", "+", "add", "adding":
                case "subtraction", "minus", "-", "subtract", "subtracting":
                case "multiplication", "times", "*", "multiply", "multiplying":
                case "division", "/", "divide", "dividing":
                    System.out.println("You have chosen... " + operator + "!");
                    return operator;
                default:
                    System.out.println("Nuh uh, you can't do that one, try again:");
                    System.out.println("------------------------");
            }

        }


    }

    static double getNumber() {
        System.out.println("Input any number you'd like: ");
        return scanner.nextDouble();

    }

    static void Calculate(double FirstNum, double SecondNum, String operation) {
        double result = 0;
        switch (operation) {
            case "addition", "plus", "+", "add", "adding":
                result = FirstNum + SecondNum;
                break;
            case "subtraction", "minus", "-", "subtract", "subtracting":
                result = FirstNum - SecondNum;
                break;
            case "multiplication", "times", "*", "multiply", "multiplying":
                result = FirstNum * SecondNum;
                break;
            case "division", "/", "divide", "dividing":
                if (SecondNum == 0) {
                    System.out.println("Bruh you can't do that!!");
                    return;
                }
                result = FirstNum / SecondNum;
                break;

        }
        System.out.println("Calculation done! Your final number is... " + result);
    }

    // ----- Mining Game Code ------ \\
    public static void MiningGame() {

        int UserAttempts = 0;
        int CorrectAttempts = 0;
        System.out.println("Welcome to the Vurp! Quarry Hole");
        System.out.println("How many blocks would you like to attempt to mine today?: ");
        int TotalAttempts = scanner.nextInt();
        System.out.println("You will be trying to mine " + TotalAttempts + " blocks today!");
        System.out.println("Lets begin! you head down into the quarry... ");
        System.out.println("---------------------");
        while (UserAttempts != TotalAttempts) {
            System.out.println("You found something...");
            if (BlockAppears()){
                    CorrectAttempts++;
            }
            UserAttempts++;
        }
        System.out.println("Your final score is... " + CorrectAttempts + "!");
    }

    // ----- Mining Game Methods ----- \\
    public static boolean BlockAppears() {
        int min = 1;
        int max = 3;
        String ToolChoice;
        int toolChoiceID = 0;
        int RandomBlock = (int) (Math.random() * (max - min + 1)) + min;
        switch (RandomBlock) {
            case 1:
                System.out.println("You found a Stone Block!");
                break;
            case 2:
                System.out.println("You found a Clay Block!");
                break;
            case 3:
                System.out.println("You found a Wood Block!");
                break;
        }

        System.out.println("What tool do you want to use to break this block?: Pickaxe, Shovel, or Axe?");
        ToolChoice = scanner.next().toLowerCase();

        switch (ToolChoice) {
            case "pickaxe":
                toolChoiceID = 1;
                break;
            case "shovel":
                toolChoiceID = 2;
                break;
            case "axe":
                toolChoiceID = 3;
                break;
            default:
                System.out.println(ToolChoice + " Is not a possible tool!");
                System.out.println("----------------------------------");
        }

        boolean CorrectMine = RandomBlock == 1 && toolChoiceID == 1 || RandomBlock == 2 && toolChoiceID == 2 || RandomBlock == 3 && toolChoiceID == 3;
        if (CorrectMine) {
            System.out.println("Correct!");
            System.out.println("----------------------------------");
        } else {
            System.out.println("Wrong tool used, you didn't collect the block!");
            System.out.println("----------------------------------");

        }

        return CorrectMine;
    }
}



