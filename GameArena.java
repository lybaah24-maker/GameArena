import java.io.*;
import java.util.*;
public class GameArena{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 
        System.out.println("Welcome To Game Arena");
        int choice=0;
        while(true){
            try{
                System.out.println(" 1. Hangman\n 2. Memory Match \n 3. Word Scramble \n 4. Tic Tac \n Choose Game to Play!");
                choice=input.nextInt();
                    if(choice>=1 && choice<=4){
                    break;
                    }else{
                    System.out.println("Invalid ! Enter 1-4");
                    }
            }catch(InputMismatchException e){
                System.out.println("InputType Mismatch! Try Again");
                input.next();
            }
        }
        switch(choice) {
    case 1:
        P1();
        break;
    case 2:
        P2();
        break;   
    case 3:
        P3();
        break;
    case 4:
        P4();
        break;
    default:
        System.out.println("Invalid choice! Enter 1-4.");
        }  
    } 
    public static void P4() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Tic Tac Toe");
        int choice;
        while (true) {
            try {
                System.out.println("1. Multiplayer");
                System.out.println("2. Single Player");
                System.out.println("Press any other key to Exit");
                System.out.print("Enter choice: ");

                choice = input.nextInt();

                if (choice == 1) {
                    multiplayer(input);
                    break;
                } else if (choice == 2) {
                    singlePlayer(input);
                    break;
                } else {
                    System.out.println("Invalid Input! Try Again ");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid Input Type! Try Again");
                input.next();
            }
        }
    }

    public static void multiplayer(Scanner input) {
        String p1;
        while (true) {
            try {
                System.out.print("Enter Player 1 name: ");
                p1 = input.next();
                if (p1.matches("[A-Za-z]+")) 
                    break;
                else System.out.println("Invalid name! Only letters allowed.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Try again.");
                input.next();
            }
        }

        char s1;
        while (true) {
            try {
                System.out.print("Choose symbol (X/O): ");
                s1 = input.next().toUpperCase().charAt(0);
                if (s1 == 'X' || s1 == 'O') 
                    break;
                else System.out.println("Invalid symbol! Choose X or O only.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Try again.");
                input.next();
            }
        }

    
        char s2;
        if (s1 == 'X') s2 = 'O';
        else s2 = 'X';

        String p2;
        while (true) {
            try {
                System.out.print("Enter Player 2 name: ");
                p2 = input.next();
                if (p2.matches("[A-Za-z]+"))
                     break;
                else System.out.println("Invalid name! Only letters allowed.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Try again.");
                input.next();
            }
        }

        System.out.println(p2 + " symbol is: " + s2);

        char again = 'Y';
        while (again == 'Y') {

            char[][] grid = new char[3][3];
            initializeGrid(grid);

            char toss;
            while (true) {
                try {
                    System.out.print(p1 + " toss (H/T): ");
                    toss = input.next().toUpperCase().charAt(0);
                    if (toss == 'H' || toss == 'T') 
                        break;
                    else System.out.println("Invalid input! Enter H or T.");
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Try again.");
                    input.next();
                }
            }

            char choose;
            while (true) {
                try {
                    System.out.print(p2 + " choose (H/T): ");
                    choose = input.next().toUpperCase().charAt(0);
                    if (choose == 'H' || choose == 'T') 
                        break;
                    else System.out.println("Invalid input! Enter H or T.");
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Try again.");
                    input.next();
                }
            }

            int turn;
            if (toss == choose) 
                turn = 2;
            else 
                turn = 1;

            int moves = 0;

            while (true) {
                printGrid(grid);

                int pos;
                while (true) {
                    try {
                        if (turn == 1) System.out.print(p1 + " enter position (1-9): ");
                        else System.out.print(p2 + " enter position (1-9): ");
                        pos = input.nextInt();

                        if (pos < 1 || pos > 9) {
                            System.out.println("Invalid input! Enter number 1-9.");
                            continue;
                        }

                        int r = (pos - 1) / 3;
                        int c = (pos - 1) % 3;

                        if (grid[r][c] != '_') {
                            System.out.println("Invalid move! Position already taken.");
                            continue;
                        }

                        if (turn == 1) grid[r][c] = s1;
                        else grid[r][c] = s2;

                        break;
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input! Enter a number.");
                        input.next();
                    }
                }

                moves++;

                if (checkWin(grid)) {
                    printGrid(grid);
                    if (turn == 1) System.out.println(p1 + " WINS!");
                    else System.out.println(p2 + " WINS!");
                    break;
                }

                if (moves == 9) {
                    printGrid(grid);
                    System.out.println("DRAW!");
                    break;
                }

                if (turn == 1) turn = 2;
                else turn = 1;
            }


            while (true) {
                try {
                    System.out.print("Play again? (Y/N): ");
                    again = input.next().toUpperCase().charAt(0);
                    if (again == 'Y' || again == 'N') break;
                    else System.out.println("Invalid input! Enter Y or N.");
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Try again.");
                    input.next();
                }
            }
        }
    }

    public static void singlePlayer(Scanner input) {

        String player;
        while (true) {
            try {
                System.out.print("Enter Player name: ");
                player = input.next();
                if (player.matches("[A-Za-z]+")) 
                    break;
                else System.out.println("Invalid name! Only letters allowed.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Try again.");
                input.next();
            }
        }

        char ps;
        while (true) {
            try {
                System.out.print("Choose symbol (X/O): ");
                ps = input.next().toUpperCase().charAt(0);
                if (ps == 'X' || ps == 'O') 
                    break;
                else System.out.println("Invalid symbol! Choose X or O only.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Try again.");
                input.next();
            }
        }

        char cs;
        if (ps == 'X') cs = 'O';
        else cs = 'X';

        char again = 'Y';
        while (again == 'Y') {
            char[][] grid = new char[3][3];
            initializeGrid(grid);

            int tossNum = (int)(Math.random() * 2);
            char toss = (tossNum == 0) ? 'H' : 'T';

            char choose;
            while (true) {
                try {
                    System.out.print(player + " guess the toss (H/T): ");
                    choose = input.next().toUpperCase().charAt(0);
                    if (choose == 'H' || choose == 'T') 
                        break;
                    else System.out.println("Invalid input! Enter H or T.");
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Try again.");
                    input.next();
                }
            }

            System.out.println("Computer toss result: " + toss);

            int turn;
            if (toss == choose) turn = 1;
            else turn = 2;

            if (turn == 1) System.out.println(player + " won the toss and will play first!");
            else System.out.println("Computer won the toss and will play first!");

            int moves = 0;

            while (true) {
                printGrid(grid);

                if (turn == 1) {
                    int pos;
                    while (true) {
                        try {
                            System.out.print(player + " enter position (1-9): ");
                            pos = input.nextInt();

                            if (pos < 1 || pos > 9) {
                                System.out.println("Invalid input! Enter number 1-9.");
                                continue;
                            }

                            int r = (pos - 1) / 3;
                            int c = (pos - 1) % 3;

                            if (grid[r][c] != '_') {
                                System.out.println("Invalid move! Position already taken.");
                                continue;
                            }

                            grid[r][c] = ps;
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input! Enter a number.");
                            input.next();
                        }
                    }
                } else {
                    computerMove(grid, cs, ps);
                }

                moves++;

                if (checkWin(grid)) {
                    printGrid(grid);
                    if (turn == 1) System.out.println(player + " WINS!");
                    else System.out.println("COMPUTER WINS!");
                    break;
                }

                if (moves == 9) {
                    printGrid(grid);
                    System.out.println("DRAW!");
                    break;
                }

                if (turn == 1) 
                    turn = 2;
                else 
                    turn = 1;
            }

    
            while (true) {
                try {
                    System.out.print("Play again? (Y/N): ");
                    again = input.next().toUpperCase().charAt(0);
                    if (again == 'Y' || again == 'N') break;
                    else System.out.println("Invalid input! Enter Y or N.");
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Try again.");
                    input.next();
                }
            }
        }
    }

    public static void initializeGrid(char[][] g) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) g[i][j] = '_';
        }
    }

    public static void computerMove(char[][] g, char cs, char ps) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (g[i][j] == '_') {
                    g[i][j] = cs;
                    if (checkWin(g)) return;
                    g[i][j] = '_';
                }
            }
        }

        for (int i = 0; i < 3; i++) {
             for (int j = 0; j < 3; j++) {
                if (g[i][j] == '_') {
                   g[i][j] = ps;
                if (checkWin(g)) {
                    g[i][j] = cs;
                    return;
                }
                g[i][j] = '_';
            }
        }
    }
        if (g[1][1] == '_'){ 
            g[1][1] = cs;
             return; 
            }


        if (g[0][0] == '_'){ 
            g[0][0] = cs; 
            return; 
        }
        if (g[0][2] == '_'){ 
            g[0][2] = cs; 
            return; 
        }
        if (g[2][0] == '_'){
             g[2][0] = cs;
              return; 
            }
        if (g[2][2] == '_'){ 
            g[2][2] = cs; 
            return; 
        }


        if (g[0][1] == '_'){ 
            g[0][1] = cs; 
            return; 
        }
        if (g[1][0] == '_'){ 
            g[1][0] = cs; 
            return; 
        }
        if (g[1][2] == '_'){ 
            g[1][2] = cs; 
            return; 
        }
        if (g[2][1] == '_'){ 
            g[2][1] = cs; 
            return; 
        }


        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (g[i][j] == '_') { 
                    g[i][j] = cs;
                     return; 
                    }
            }
        }
    }

    public static boolean checkWin(char[][] g) {
        for (int i = 0; i < 3; i++) {
            if (g[i][0] == g[i][1] && g[i][1] == g[i][2] && g[i][0] != '_') return true;
            if (g[0][i] == g[1][i] && g[1][i] == g[2][i] && g[0][i] != '_') return true;
        }
        if (g[0][0] == g[1][1] && g[1][1] == g[2][2] && g[0][0] != '_') return true;
        if (g[0][2] == g[1][1] && g[1][1] == g[2][0] && g[0][2] != '_') return true;
        return false;
    }

    public static void printGrid(char[][] g) {
        System.out.println("\n " + g[0][0] + " | " + g[0][1] + " | " + g[0][2]);
        System.out.println("---|---|---");
        System.out.println(" " + g[1][0] + " | " + g[1][1] + " | " + g[1][2]);
        System.out.println("---|---|---");
        System.out.println(" " + g[2][0] + " | " + g[2][1] + " | " + g[2][2]);
    }

    public static void P3() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome To Word Scramble");

    try {
        String[] countries = {"Pakistan", "India", "China", "Brazil", "Canada", "France", "Italy", "Japan", "Germany", "Spain"};
        String[] fruits = {"Apple", "Banana", "Orange", "Mango", "Grapes", "Peach", "Cherry", "Papaya", "Guava", "Pear"};
        String[] cities = {"Paris", "London", "Tokyo", "Karachi", "Lahore", "Berlin", "Madrid", "Rome", "Dubai", "NewYork"};

        createFile("country.txt", countries);
        createFile("fruit.txt", fruits);
        createFile("city.txt", cities);

        int categoryChoice;
        while (true) {
            try {
                System.out.println("Choose category:\n1. Country\n2. Fruit\n3. City\n4. Mixed");
                categoryChoice = input.nextInt();
                if (categoryChoice >= 1 && categoryChoice <= 4) break;
                System.out.println("Invalid choice. Please enter 1-4.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number 1-4.");
                input.next();
            }
        }

        int difficultyChoice;
        int timeLimit = 0;
        while (true) {
            try {
                System.out.println("Choose difficulty:\n1. Easy (9s)\n2. Medium (6s)\n3. Hard (3s)");
                difficultyChoice = input.nextInt();
                if (difficultyChoice == 1) { 
                    timeLimit = 9; 
                    break; 
                }
                else if (difficultyChoice == 2) { 
                    timeLimit = 6; 
                    break; 
                }
                else if (difficultyChoice == 3) { 
                    timeLimit = 3; 
                    break; 
                }
                else System.out.println("Invalid choice. Please enter 1-3.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number 1-3.");
                input.next();
            }
        }

        int score = 0;
        for (int round = 1; round <= 5; round++) {
            String fileName = "";
            if (categoryChoice == 4) {
                int randomFile = (int) (Math.random() * 3);
                if (randomFile == 0) 
                    fileName = "country.txt";
                else if (randomFile == 1) 
                    fileName = "fruit.txt";
                else 
                    fileName = "city.txt";
            } else if (categoryChoice == 1) 
                fileName = "country.txt";
            else if (categoryChoice == 2) 
                fileName = "fruit.txt";
            else 
                fileName = "city.txt";

            String[] words = new String[10];
            File file = new File(fileName);
            Scanner reader = new Scanner(file);
            int index = 0;
            while (reader.hasNextLine()) {
                words[index] = reader.nextLine();
                index++;
            }
            reader.close();

            String word = words[(int) (Math.random() * index)];
            char[] letters = word.toCharArray();
            for (int i = 0; i < letters.length; i++) {
                int randomIndex = (int) (Math.random() * letters.length);
                char temp = letters[i];
                letters[i] = letters[randomIndex];
                letters[randomIndex] = temp;
            }

            String scrambled = new String(letters);
            System.out.println("\nRound " + round);
            System.out.println("Scrambled Word: " + scrambled);

            String guess;
            while (true) {
                try {
                    System.out.print("Your Guess (You have " + timeLimit + " seconds): ");
                    long startTime = System.currentTimeMillis();
                    guess = input.next();
                    long endTime = System.currentTimeMillis();

                    if ((endTime - startTime) / 1000 > timeLimit) {
                        System.out.println("Time's up! The correct word was: " + word);
                    } else if (guess.equalsIgnoreCase(word)) {
                        System.out.println("Correct! +1 point");
                        score++;
                    } else {
                        System.out.println("Incorrect! The correct word was: " + word);
                    }
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Please type letters only.");
                    input.next();
                }
            }
        }

        System.out.println("\nFinal Score: " + score + " out of 5");
        System.out.println("Thanks for playing!");

    } catch (Exception e) {
        System.out.println("Invalid input or file error. Program terminated safely.");
    }
}

public static void createFile(String fileName, String[] words) {
    try {
        File file = new File(fileName);
        if (!file.exists()) {
            FileWriter writer = new FileWriter(file);
            for (int i = 0; i < words.length; i++) {
                writer.write(words[i] + "\n");
            }
            writer.close();
        }
    } catch (IOException e) {
        System.out.println("File not Found");
    }
}
public static void P1() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome To Hangman");
        String playerName = "";
        while (true) {
            System.out.print("Enter your name: ");
            playerName = input.nextLine();
                if (playerName.matches("[A-Za-z]+")){
                    break;
                }
                else {
                System.out.println("Invalid name! Only letters allowed.");
        }
    }

        int score = 0;
        createHangmanFile();
        String[] words = readWords();
        int playAgain=1;

        while (playAgain == 1) {

            int index = (int)(Math.random() * words.length);
            String word = words[index];
            char[] wordArray = new char[word.length()];
            for (int i = 0; i < wordArray.length; i++) {
                wordArray[i] = word.charAt(i);
            }

            char[] guessedLetters = new char[26];
            int guessedCount = 0;
            int mistakes = 0;

            while (mistakes < 6) {
                int correct = 0;
                System.out.print("Mystery Word: ");
                for (int i = 0; i < wordArray.length; i++) {
                    int found = 0;
                    for (int j = 0; j < guessedCount; j++) {
                        if (wordArray[i] == guessedLetters[j]) {
                            found = 1;
                            break;
                        }
                    }
                    if (found == 1) {
                        System.out.print(wordArray[i]);
                        correct++;
                    } else {
                        System.out.print("-");
                    }
                }
                System.out.println();

                if (correct == wordArray.length) {
                    System.out.println("You win!! The word was: " + word);
                    score++;
                    break;
                }

                System.out.println("Guesses Remaining: " + (6 - mistakes));
                drawHangman(mistakes);
                char guess=' ';
                while(true){
                System.out.print("Guess a letter: ");
                guess = input.next().toLowerCase().charAt(0);
                if(!Character.isLetter(guess)){
                    System.out.println("Invalid input type! Try Again");
                    continue;
                }
                break;
                }
                int alreadyGuessed = 0;
                for (int i = 0; i < guessedCount; i++) {
                    if (guessedLetters[i] == guess){
                        alreadyGuessed = 1;
                        break;
                    }
                }
                if (alreadyGuessed == 1) {
                    System.out.println("You already guessed that letter!");
                    continue;
                }

                guessedLetters[guessedCount++] = guess;

                int inWord = 0;
                for (int i = 0; i < wordArray.length; i++) {
                    if (wordArray[i] == guess) {
                        inWord = 1;
                        break;
                    }
                }

                if (inWord == 1) {
                    System.out.println("Good guess!");
                } else {
                    System.out.println("Wrong guess!");
                    mistakes++;
                }
            }

            if (mistakes == 6) {
                drawHangman(mistakes);
                System.out.println("You lost! The word was: " + word);
            }
            while(true){
                try{
            System.out.print("Play again? (1 yes, 0 no): ");
            playAgain = input.nextInt();
            if(playAgain!=0 && playAgain!=1){
                System.out.println("Invalid Input! Try Again");
                continue;
            }
            break;
            
                }catch(InputMismatchException e){
                System.out.println("Input Type Mismatch Error! Try Again");
                input.next();
                }

           }
        }

        System.out.println("\nThanks for playing, " + playerName);
        System.out.println("Your final score: " + score);
        try {
        File file=new File("record.txt");
        FileWriter writer = new FileWriter(file, true);
        writer.write(playerName + ": " + score + "\n");
        writer.close();
        } catch (IOException e) {
        System.out.println("Error writing to record.txt");
        }
    }
    public static void drawHangman(int mistakes) {
        if (mistakes == 0) {
            System.out.println("------");
            System.out.println(" |");
            System.out.println(" |");
            System.out.println(" |");
            System.out.println(" |");
            System.out.println(" |");
            System.out.println("_|_");
        } else if (mistakes == 1) {
            System.out.println("------");
            System.out.println(" |");
            System.out.println(" |");
            System.out.println(" |  ( )");
            System.out.println(" |");
            System.out.println(" |");
            System.out.println("_|_");
        } else if (mistakes == 2) {
            System.out.println("------");
            System.out.println(" |");
            System.out.println(" |");
            System.out.println(" |  ( )");
            System.out.println(" |   |");
            System.out.println(" |");
            System.out.println("_|_");
        } else if (mistakes == 3) {
            System.out.println("------");
            System.out.println(" |");
            System.out.println(" |");
            System.out.println(" |  ( )");
            System.out.println(" |  /|");
            System.out.println(" |");
            System.out.println("_|_");
        } else if (mistakes == 4) {
            System.out.println("------");
            System.out.println(" |");
            System.out.println(" |");
            System.out.println(" |  ( )");
            System.out.println(" |  /|\\");
            System.out.println(" |");
            System.out.println("_|_");
        } else if (mistakes == 5) {
            System.out.println("------");
            System.out.println(" |");
            System.out.println(" |");
            System.out.println(" |  ( )");
            System.out.println(" |  /|\\");
            System.out.println(" |  /");
            System.out.println("_|_");
        } else if (mistakes == 6) {
            System.out.println("------");
            System.out.println(" |");
            System.out.println(" |");
            System.out.println(" |  ( )");
            System.out.println(" |  /|\\");
            System.out.println(" |  / \\");
            System.out.println("_|_");
        }
        
    }
public static void createHangmanFile() {
    try {
        File file = new File("hangman.txt");
        if (!file.exists()) {
            FileWriter writer = new FileWriter(file);
            String[] words = {"cookie", "banana", "orange", "guitar", "school",  "candy", "leaf", "error", "book", "laptop"};
            for (int i = 0; i < words.length; i++) {
                writer.write(words[i] + "\n");
            }

            writer.close();
        }
    } catch (IOException e) {
        System.out.println("File error");
    }
}
public static String[] readWords() {
    String[] words = new String[10];
    int count = 0;
    try {
       File file = new File("hangman.txt");
       Scanner reader = new Scanner(file);
        while (reader.hasNextLine()) {
            words[count++] = reader.nextLine();
        }
        reader.close();
    } catch (Exception e) {
        System.out.println("Reading file failed");
    }
    String[] Word = new String[count];
    for (int i = 0; i < count; i++) {
        Word[i] = words[i];
    }
    return Word;
}


    public static void P2(){
    Scanner input = new Scanner(System.in);
    System.out.println("Welcome To Memory Match");
    try {
        int size;
        while (true) {
            try {
                System.out.print("Enter grid size: ");
                size = input.nextInt();
                if (size >= 2 && size % 2 == 0) break;
                System.out.println("Grid size must be even and at least 2. Try again.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Enter a number.");
                input.next();
            }
        }

        char[][] grid = new char[size][size];
        boolean[][] revealed = new boolean[size][size];
        int totalTiles = size * size;

        char symbol = 'A';
        int count = 0;
        for(int i=0; i<size; i++){
            for(int j=0; j<size; j++){
                grid[i][j] = symbol;
                count++;
                if(count == 2){
                    symbol++;
                    count = 0;
                }
            }
        }

        for(int i=0; i<size; i++){
            for(int j=0; j<size; j++){
                int r = (int)(Math.random() * size);
                int c = (int)(Math.random() * size);
                char temp = grid[i][j];
                grid[i][j] = grid[r][c];
                grid[r][c] = temp;
            }
        }

        int matched = 0;
        int wrongGuesses = 0;

        while(matched < totalTiles){
            displayBoard(grid, revealed);

            int t1;
            while(true){
                try {
                    System.out.print("Select the number to flip: ");
                    t1 = input.nextInt() - 1;
                    int r1 = t1 / size;
                    int c1 = t1 % size;

                    if(t1 < 0 || t1 >= totalTiles){
                        System.out.println("Invalid tile number. Try again.");
                        continue;
                    }
                    if(revealed[r1][c1]){
                        System.out.println("Tile already revealed. Try again.");
                        continue;
                    }
                    revealed[r1][c1] = true;
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Enter a number.");
                    input.next();
                }
            }

            displayBoard(grid, revealed);

            int t2;
            while(true){
                try {
                    System.out.print("Select the number to flip and match: ");
                    t2 = input.nextInt() - 1;
                    int r2 = t2 / size;
                    int c2 = t2 % size;

                    if(t2 < 0 || t2 >= totalTiles || t2 == t1){
                        System.out.println("Invalid tile number. Try again.");
                        continue;
                    }
                    if(revealed[r2][c2]){
                        System.out.println("Tile already revealed. Try again.");
                        continue;
                    }
                    revealed[r2][c2] = true;
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Enter a number.");
                    input.next();
                }
            }

            int r1 = t1 / size, c1 = t1 % size;
            int r2 = t2 / size, c2 = t2 % size;

            displayBoard(grid, revealed);

            if(grid[r1][c1] == grid[r2][c2]){
                System.out.println("Pair matched!");
                matched += 2;
            } else{
                System.out.println("Pair did not match");
                wrongGuesses++;
                revealed[r1][c1] = false;
                revealed[r2][c2] = false;
            }
        }

        System.out.println("YOU FOUND ALL PAIRS!");
        System.out.println("Wrong guesses: " + wrongGuesses);

    } catch(Exception e){
        System.out.println("Invalid input. Program terminated safely.");
    }
}
public static void displayBoard(char[][] grid, boolean[][] revealed){
        int size = grid.length;
        int tileNum = 1;

        for(int i=0; i<size; i++){
            for(int j=0; j<size; j++){
                if(revealed[i][j])
                    System.out.print(" " + grid[i][j] + " ");
                else
                    System.out.print(" " + tileNum + " ");
                tileNum++;
            }
            System.out.println();
        }
    }
}