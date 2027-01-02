import java.util.Scanner;

class GroupingNumbers{
    // Stores digit counts in the order they are first entered
    static int[] digitGroups = new int[0];
    
    public static void main(String[] args){
		
        Scanner input = new Scanner(System.in);

        // Initially, the 2D array is empty
        int[][] numbers = new int[0][];

        int number;

        while (true){
            System.out.print("Input a positive integer (Press -1 to terminate) : ");
            number = input.nextInt();

            // Terminate input when user enters -1
            if (number == -1){
                break;
            }

            // Reject zero and other negative numbers
            if (number <= 0){
                System.out.println("Invalid input, try again...");
                continue;
            }

            // Check whether the number already exists
            if (isDuplicate(numbers, number)){
                System.out.println(number + " is duplicate, try again...");
                continue;
            }

            // Add the accepted number to the correct row
            numbers = addNumber(numbers, number);
        }

        // Check whether any numbers were entered
        if (numbers.length == 0){
            System.out.println("No numbers were entered.");
        } else {
            // Display results before sorting
            displayResults(numbers, digitGroups, "Print Results (Insertion Order)");

            // Sort digit groups and their corresponding rows
            sortDigitGroups(numbers, digitGroups);

            // Sort numbers inside each row
            sortNumbersInEachGroup(numbers);

            // Display sorted results
            displayResults(numbers, digitGroups, "Print Sorted Results");
        }
    }

    // Method 1: Count the number of digits
    public static int countDigits(int number){

        int count = 0;

        while (number > 0){
            number = number / 10;
            count++;
        }
        return count;
    }

    // Method 2: Check duplicates in the entire 2D array
    public static boolean isDuplicate(int[][] numbers, int number){
        for (int i = 0; i < numbers.length; i++){
            for (int j = 0; j < numbers[i].length; j++){
                if (numbers[i][j] == number){
                    return true;
                }
            }
        }
        return false;
    }

    // Method 3: Expand the 2D array by one row
    public static int[][] expand2DArray(int[][] oldArray){
        int[][] newArray = new int[oldArray.length + 1][];
        for (int i = 0; i < oldArray.length; i++){
            newArray[i] = oldArray[i];
        }
        return newArray;
    }

    // Method 4: Expand a 1D array by one element
    public static int[] expand1DArray(int[] oldArray){
        int[] newArray = new int[oldArray.length + 1];
        for (int i = 0; i < oldArray.length; i++){
            newArray[i] = oldArray[i];
        }
        return newArray;
    }

    // Method 5: Add a number to its correct digit group
    public static int[][] addNumber(int[][] numbers, int number){
        int digits = countDigits(number);
        int row = -1;
        
        // Find an existing row with the same digit count
        for (int i = 0; i < digitGroups.length; i++){
            if (digitGroups[i] == digits){
                row = i;
                break;
            }
        }

        // Create a new row if the digit group does not exist
        if (row == -1){
            numbers = expand2DArray(numbers);
            digitGroups = expand1DArray(digitGroups);
            row = numbers.length - 1;
            digitGroups[row] = digits;
            numbers[row] = new int[1];
            numbers[row][0] = number;
        } else {
            // Expand the existing row and add the number
            numbers[row] = expand1DArray(numbers[row]);
            numbers[row][numbers[row].length - 1] = number;
        }
        return numbers;
    }

    // Method 6: Sort digit groups in ascending order
    public static void sortDigitGroups(int[][] numbers, int[] digitGroups){
        for (int i = 0; i < digitGroups.length - 1; i++){
            for (int j = 0; j < digitGroups.length - 1 - i; j++){
                if (digitGroups[j] > digitGroups[j + 1]){
                    // Swap digit groups
                    int temp = digitGroups[j];
                    digitGroups[j] = digitGroups[j + 1];
                    digitGroups[j + 1] = temp;

                    // Swap the corresponding number rows
                    int[] tempRow = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = tempRow;
                }
            }
        }
    }

    // Method 7: Sort numbers inside each group
    public static void sortNumbersInEachGroup(int[][] numbers){
        for (int i = 0; i < numbers.length; i++){
            for (int j = 0; j < numbers[i].length - 1; j++){
                for (int k = 0; k < numbers[i].length - 1 - j; k++){
                    if (numbers[i][k] > numbers[i][k + 1]){
                        int temp = numbers[i][k];
                        numbers[i][k] = numbers[i][k + 1];
                        numbers[i][k + 1] = temp;
                    }
                }
            }
        }
    }

    // Method 8: Display the results
    public static void displayResults(int[][] numbers, int[] digitGroups, String heading){
        System.out.println();
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                     " + heading);
        System.out.println("--------------------------------------------------------------------------------");

        for (int i = 0; i < numbers.length; i++){
            System.out.print(digitGroups[i] + " digits\t");
            for (int j = 0; j < numbers[i].length; j++){
                System.out.print(numbers[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }
}
