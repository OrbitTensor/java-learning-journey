

/*import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);

        String item;
        int quantity;
        int price;
        int total;
        char currency = '$';

        System.out.print("What do you want to buy: ");
        item = scn.nextLine();
        System.out.print("How many do you want: ");
        quantity = scn.nextInt();
        System.out.printf("How much per item cost: %c", currency);
        price = scn.nextInt();

        total = quantity * price;
        System.out.printf("So youre buying %d of %s, your total is %c%d", quantity, item, currency, total);
        scn.close();
    };
}*/
// Random class
/*
import java.util.Random;
import java.util.Scanner;
public class Main{
    public static void main(String []args){
        Scanner scn = new Scanner(System.in);
        Random random = new Random();

        double guess;

        System.out.print("Guess my number: ");
        guess = scn.nextInt();
        double number = random.nextDouble(1, 10);
            scn.close();


        if(guess == number){
            System.out.println("You guessed correct 🥳");
        }else{
            System.out.println("You failed 😓");
            System.err.printf("The correct answer was %.1f", number);
        }
    }
}*/

 /*Math class 
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        try(Scanner scn = new Scanner(System.in))
        {
        System.out.println("Find the hypotenuse of C:");

        double a;
        double b;
        System.out.print("Value of a:");
        a = scn.nextDouble();

        System.out.print("Value of b:");
        b = scn.nextDouble();

        double ans = Math.pow(a, 2) + Math.pow(b, 2);
        double fin = Math.sqrt(ans);

        System.out.printf("answer is c: %.2f", fin);
        } catch(InputMismatchException e){
            System.out.println("Pls enter a valid number");
        }
    }
}*/
 /* For loop 
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        String[] students = {"Fred", "Jerry", "Ayo"};

        for(int i = 0; i < students.length; i++){
            System.out.println(students[i]);
        }

        try(Scanner scn = new Scanner(System.in)){

            System.out.println("Your name pls");
            String name = scn.nextLine();

            System.out.printf("Your name is %s \n", name);
        } catch(InputMismatchException e){
            System.out.println("Please enter a valid name");
        }

      

        for(String stud : students){
            System.out.println(stud);
        }
    }
}*/
 /*Nested if-statement
public class Main{
    public static void main(String[] args) {
        boolean isStudent = false;
        boolean isSenior = false;
        double price = 10;

        if(isStudent){
            if (isSenior) {
                System.out.println("You get a student and Senior discount of 20%");
                price *= 0.8;
            } else {
                System.out.println("You get a student discount of 10%");
                price *= 0.9;
            }
            
        } else {
            if (isSenior) {
                System.out.println("You get a Senior discount of 10%");
                price *= 0.9;
            }
        }
        System.out.printf("Your total is %.2f", price);
    }
}*/

 /* Strings & subStrings 
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
       /*  String name = "Chukwu Emaka";
        if(name.equalsIgnoreCase("password") || name.equalsIgnoreCase("admin") || name.contains(" ")){
            System.out.println("You cant have that name");
        } else {
            System.out.println("Good to go");
        } 
    try(Scanner scn = new Scanner(System.in)){
        String email;
        System.out.println("Enter your email address");
        email = scn.nextLine();
        if (email.contains("@") && email.contains(".com")) {
           email = email.substring(0, email.indexOf("@"));
            System.out.printf("Welcome %s", email);
        } else {
            System.out.println("Enter a valid email");
            
        }
    } catch(InputMismatchException e){
        System.out.println("Please enter a vaid input");
    }
    }
}*/
 /* terneray operation 
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        try(Scanner scn = new Scanner(System.in)) {

            String unit;
            int temp;
            double ans;
            System.out.println("Temperature converter");
            System.out.println("Enter temperature");
            temp = scn.nextInt();
            System.out.println("f: calculate your Fahrenheit");
            System.out.println("c: calculate your Celsius");
            unit = scn.next();
            ans = (unit.equals("1")) 
                    ? (temp - 32) * 5.0 / 9 
                    : (temp * 9.0 / 5) + 32;
            System.out.printf("ans: %.2f\u00B0%s", ans, unit);
            
        } catch (InputMismatchException e) {
            System.out.println(e);
        }
    }
}*/
 /* Bubble Algrothim */

 /*
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] num = {30, 10, 2, 14, 28, 72, 30, 10};

        for (int pass = 0; pass < num.length - 1; pass++) {
            boolean swapped = false;
            
            for (int i = 0; i < num.length - pass - 1; i++) {
                if (num[i] > num[i + 1]) {

                    int swapNum = num[i];
                    num[i] = num[i + 1];
                    num[i + 1] = swapNum;

                    swapped = true;
                }
            }

            System.out.println("Pass " + (pass + 1) + ": "
                    + Arrays.toString(num));
            if (!swapped) {
                break;
            }
        }
        System.out.println("Final array: " + Arrays.toString(num));
    }
}
 */

 /*import java.util.InputMismatchException;
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        try(Scanner scn = new Scanner(System.in)){
            System.out.println("Guess my number");
            int num = scn.nextInt();

            switch (num) {
                case 3 -> System.out.println("Right");
                default -> System.out.printf("%d really?? wrong as fuck", num);
               
            }

        } catch(InputMismatchException e){
            System.out.println("Please enter a valid number");
        }
        

        
    }
} */
 /*Calculator import java.util.InputMismatchException;
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        try(Scanner scn = new Scanner(System.in)){
            double num1;
            double num2;
            char operator;
            double ans;

            System.out.print("Enter first number:");
            num1 = scn.nextDouble();
            System.out.print("Enter an Operator (+, -, ^, /, *):");
            operator = scn.next().charAt(0);
            System.out.print("Enter second number:");
            num2 = scn.nextDouble();

            switch (operator) {
                case '+' -> ans = num1 + num2;
                case '-' -> ans = num1 - num2;
                case '*' -> ans = num1 * num2;
                case '/' -> {
                    if (num2 == 0) {
                        System.out.println("Can not divide by zero");
                    }
                    ans = num1 / num2;
                }
                case '^' -> ans = Math.pow(num1, num2);
                default -> {
                    System.out.println("Enter a valid operator");
                    return;
                } 
            }
            System.out.printf("ans: %.2f", ans);
        } catch(InputMismatchException e){
            System.out.println("Enter a valid number");
        }
    }
}*/

 /*import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            int guess;
            char hint;
            do {
                System.out.print("Guess my number type: ");
                guess = scn.nextInt();
                if (guess >= 40 && guess <= 60) {
                    System.out.println("Getting close");
                } else {
                    System.out.println("Far asf");
                }
                System.out.print("do you need a hint? Q for yes N for no: ");
                hint = scn.next().charAt(0);
                if (Character.toUpperCase(hint) == 'Q') {
                    System.out.println("""
                        I am born when two unequal hands meet.
                        I am neither beginning nor conclusion.
                        Double my existence, and you summon a century.
                        Remove my first face, and I become nothing.

                        What am I?
                        """);
                }

            } while (guess != 50);
            System.out.println("you got it 🎉");
        } catch (InputMismatchException e) {
            System.out.println("enter a valid number");
        }
    }
} */
 /*For loop
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        

        try(Scanner scn = new Scanner(System.in)){
            System.out.println("How many loops u want");
            int num = scn.nextInt();

            for (int i = num; i >= 1; i--) {
                System.out.println(i);
            }
        }
    }
} */
 /* Nested loops import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        try(Scanner scn = new Scanner(System.in)){

            System.out.println("Pls enter no. of rows:");
            int rnum = scn.nextInt();
            System.out.println("Pls enter no. of cols:");
            int cnum = scn.nextInt();
            System.out.println("Pls enter a special char:");
            char sign = scn.next().charAt(0);
            for(int i = 1; i < rnum; i++){

                for(int j = 1; j < cnum; j++){
                    System.out.printf("%c ", sign);
                }
                System.out.println();
        }
        }
        
    }
} */

 /* Methods import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static double balance() {
        double balance = 50000;
        return balance;
    }

    static double deposit(double balance, double dep) {
        return dep + balance;
    }

    static double withdraw(double balance, double with){
        return balance - with;
    }

    static void showMenu() {
        System.out.println("================================\n"
                        + //
                        "       FREDRICK BANK ATM\n"
                        + //
                        "================================\n"
                        + //
                        "1. Check Balance\n"
                        + //
                        "2. Deposit Money\n"
                        + //
                        "3. Withdraw Money\n"
                        + //
                        "4. Exit\n"
                        + //
                        "================================\n"
                        + //
                        "Select an option:");
    }

    public static void main(String[] args) {

        double currentBalance = balance();

        try (Scanner scn = new Scanner(System.in)) {
            int options;
            do {
                
                showMenu();
                options = scn.nextInt();
                switch (options) {
                    case 1 -> {
                        double bal = currentBalance;
                        System.out.printf("Balance is: %.2f\n", bal);
                        System.out.println("Input 0 to go back");
                        int back = scn.nextInt();
                        if (back == 0) {
                            break;
                        }

                    }
                    case 2 -> {
                        System.out.println("How much do you want to deposit");
                        double moneyIn = scn.nextDouble();
                        currentBalance = deposit(currentBalance, moneyIn);
                        System.out.printf("Balance: %.2f\n", currentBalance);
                        System.out.println("Input 0 to go back");
                        int back = scn.nextInt();
                        if (back == 0) {
                            break;
                        }
                    }

                    case 3 -> {
                        System.out.println("How much you which to withdraw");
                        double bal = currentBalance;
                        System.out.printf("Remaining bal: %.2f\n", bal);
                        double with = scn.nextDouble();
                        if (with > currentBalance) {
                            System.out.println("Insufficient balance");
                        } else{
                        currentBalance = withdraw(currentBalance, with);
                        System.out.printf("New bal: %.2f\n", currentBalance);
                        }

                        System.out.println("Input 0 to go back\n");
                        int back = scn.nextInt();
                        if (back == 0){
                            break;
                        }
                        
                    }

                    case 4 -> System.out.println("Closing...\n" + "Thank you for banking with us");

                    default ->
                        System.out.println("Option does not exist");

                }
            } while (options != 4);

        } catch (InputMismatchException e) {
            System.out.println("Please select a valid option");
        }
    }
}*/
 /* Dice rolling game import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Main {

    static void dice(int rolls) {
        switch (rolls) {
            case 1 ->
                System.out.println("""
+-------+
|       |
|   ●   |
|       |
+-------+
            """);
            case 2 ->
                System.out.println("""
+-------+
| ●     |
|       |
|     ● |
+-------+
            """);
            case 3 ->
                System.out.println("""
+-------+
| ●     |
|   ●   |
|     ● |
+-------+
            """);
            case 4 ->
                System.out.println("""
+-------+
| ●   ● |
|       |
| ●   ● |
+-------+
            """);
            case 5 ->
                System.out.println("""
+-------+
| ●   ● |
|   ●   |
| ●   ● |
+-------+
            """);
            case 6 ->
                System.out.println("""
+-------+
| ●   ● |
| ●   ● |
| ●   ● |
+-------+
            """);
            default -> System.out.println("Invaid roll");
        }
    }

    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            int numdice;
            int total = 0;
            System.out.println("Enter a dice to roll");
            numdice = scn.nextInt();
            if (numdice <= 0) {
                System.out.println("Number of rolls cannot be less than 0");
            } else {
                for (int i = 0; i < numdice; i++) {
                    Random rand = new Random();
                    int rolled = rand.nextInt(1, 7);
                    
                    System.out.printf("You rolled: %d\n", rolled);
                    dice(rolled);
                    total += rolled;
                }
                System.out.printf("Total: %d", total);
            }
        } catch (InputMismatchException e) {
            System.out.println("Enter valid number");
        }
    }
}*/
 /* user input to Arrays import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            int num;
            System.out.print("How many fruits can you call: ");
            num = scn.nextInt();

            String[] fruit = new String[num];

            System.out.println("| | My fruits | |");
            for (int i = 0; i < fruit.length; i++) {
                System.out.print("Enter a fruit: " + (i + 1) + " :");
                fruit[i] = scn.next();

            }
            for (String fruits : fruit) {
                System.out.println(fruits);
            }
        }

    }
}*/
 /* User input array assignment import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static void showMenu() {
        System.out.println("""
                ================================
                    FRUIT INVENTORY SYSTEM
                ================================
                1. Add fruits
                2. View all fruits
                3. Find longest fruit name
                4. Search for a fruit
                5. Count total fruits
                6. Exit
                ================================
                Select an option:
            """);
    }

    static String[] addFruits(Scanner scn) {
        System.out.println("How many Items do u wish to add:");
        int fruits = scn.nextInt();
        System.out.println("Add fruits: ");
        String[] items = new String[fruits];
        for(int i = 0; i < items.length; i++){
            System.out.printf("Item %d:", i+1);
            items[i] = scn.next();
        }
        return items;
    }

    static void showFruits(String[] fruits) {
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }

    static String longestFruit(String[] getLong) {
        String longest = getLong[0];
        for(int i = 0; i < getLong.length; i++){
            if (longest.length() < getLong[i].length()) {
                longest = getLong[i];
            }
        }
        return longest;
    }
    static String search(Scanner scn, String[] search){
        boolean isFound = false;
        System.out.print("Search for item: ");
        String find = scn.next();
        for(int i = 0; i < search.length; i++){
            if (find.equalsIgnoreCase(search[i])) {
                find = search[i];
                isFound = true;
            }
            if(!isFound){
                System.out.println("Item not found");
            }
            System.out.println("Found: " + find);
        } 
        return find;
    }

    static int totalFruit(String[] total){
        return total.length;
    }

    public static void main(String[] args) throws InterruptedException {

        try (Scanner scn = new Scanner(System.in)) {
            int options;
            String[] fruits = {};
            do {
                showMenu();
                options = scn.nextInt();
                switch (options) {
                    case 1 -> {
                        fruits = addFruits(scn);
                        for (String fruit : fruits) {
                            System.out.println(fruit);
                        }
                    }
                    case 2 -> {
                        showFruits(fruits);
                    }
                    case 3 -> {
                        if (fruits.length == 0) {
                            System.out.println("No fruits available. Add fruits first.");
                        } else {
                            String result = longestFruit(fruits);
                            System.out.println("Longest fruit: " + result);
                        }
                    }
                    case 4 ->{
                        if(fruits.length == 0){
                            System.out.println("No items added");
                        } else{
                            search(scn, fruits);
                        }
                        
                    }
                    case 5 ->{
                        System.out.println("There are: "+totalFruit(fruits)+" fruits"); 
                    }
                    case 6->{
                        System.out.print("Closing.");
                        Thread.sleep(2500);
                        System.out.print(".");
                        Thread.sleep(1000);
                        System.out.print(".");
                        Thread.sleep(500);
                    }
                    default ->
                        System.out.println("Options does not exist");
                }
            } while (options != 6);
        } catch (InputMismatchException e) {
            System.out.println("Invalid options");
        }
    }
}
 */
 /* VARARGS with arrayLists
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static int addition(int... num) {
        int total = 0;
        for (int nums : num) {
            total += nums;
        }
        return total;
    }

    static ArrayList<Integer> varargs(Scanner scn) {
        int num;
        ArrayList<Integer> numbers = new ArrayList<>();
        do {
            System.out.print("Addition: ");
            num = scn.nextInt();
            if (num == -1) {
                System.out.println("Stopping");
                break;
            } else {
                numbers.add(num);
            }

        } while (num != -1);

        return numbers;
    }

    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            int[] numbers = varargs(scn).stream().mapToInt(Integer::intValue).toArray();
            System.out.println("Ans: "+addition(numbers));
        }

    }
} */
 /* 2d Arrays import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        char[][] board = {
            {'*', '*', '*'},
            {'*', '*', '*'},
            {'*', '*', '*'}
        };
        try (Scanner scn = new Scanner(System.in)) {
            int moves = 9;
            for(char[] i : board){
                System.out.println(i);
            }
            do {
                System.out.println("Select a row: ");
                int row = scn.nextInt();
                System.out.println("Select a column: ");
                int col = scn.nextInt();
                System.out.println("Play X or O");
                char select = scn.next().charAt(0);
                select = board[row][col];
                board[row][col] = select;
                for(char[] play : board){
                    for(char plays : play){
                        System.out.print(plays+" ");
                    }
                    System.out.println();
                }
                Thread.sleep(1000);
                board[row][col] = '*';
                Thread.sleep(1000);
                board[row][col] = select;

                moves--;
                System.out.println("Remaining " + moves + " moves");

            } while (moves > 0);

        }
    }
}*/
 /* Quiz game import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String[] questions = {
            "What does HTML stand for?",
            "Which language is primarily used for styling web pages?",
            "What does API stand for?",
            "Which data structure follows FIFO?",
            "Which company developed Java?"
        };

        String[][] answers = {
            {"HyperText Markup Language", "HighText Machine Language", "Hyper Transfer Markup Language"},
            {"CSS", "JavaScript", "Python"},
            {"Application Programming Interface", "Advanced Programming Integration", "Application Process Interaction"},
            {"Stack", "Queue", "Tree"},
            {"Oracle", "Microsoft", "Google"}
        };
        int[] currectAns = {0, 0, 0, 1, 0};
        int[] options = new int[5];
        int total = 50;

        try (Scanner scn = new Scanner(System.in)) {
            for (int i = 0; i < questions.length; i++) {
                System.out.println(questions[i]);
                for (int j = 0; j < answers[i].length; j++) {
                    System.out.println(j+1 + ":" + answers[i][j]);
                }
                options[i] = scn.nextInt();
                if(!answers[i][options[i]-1].equals(answers[i][currectAns[i]])){
                    total-=10;
                }

            }
            System.out.printf("Score: %d/50", total);
        } catch(InputMismatchException e){
            System.out.println("Enter a valid answer");
        }
        
    }
}*/
/* Rock pper scissors */
import java.util.Random;
import java.util.Scanner;

public class Main{
    static String[] playGame = {"Rock", "Paper", "Scissor"};

    public static void main(String[] args) {    
        String option;        
        Random rand = new Random();
        int chances = 3;


        try(Scanner scn = new Scanner(System.in)){
            do {        
                int index = rand.nextInt(playGame.length);
                String generated = playGame[index];
                System.out.print("Pick rock, paper or scissors: ");
                option = scn.nextLine();
                if(option.equalsIgnoreCase(generated)){
                    System.out.println("You guessed right");
                } else {
                    System.out.println("No it's: " + generated);
                }
                chances--;
                if(chances == 0){
                    break;
                }

                
            } while (option.equals("rock") || option.equalsIgnoreCase("paper") || option.equalsIgnoreCase("scissors"));
        }
    }
}
