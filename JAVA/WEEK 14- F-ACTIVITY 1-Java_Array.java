import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Choose a program ===");
        System.out.println("[1] Program 1");
        System.out.println("[2] Program 2");
        System.out.println("[3] Program 3");
        System.out.println("[4] Program 4");
        System.out.println("[5] Program 5");
        System.out.println("[6] Program 6");
        System.out.println("[7] Program 7");
        System.out.println("[8] Program 8");
        System.out.println("[9] Program 9");
        System.out.println("[10] Program 10");
        System.out.print("Enter choice: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                Program1.main(args);
                break;
            case 2:
                Program2.main(args);
                break;
            case 3:
                Program3.main(args);
                break;
            case 4:
                Program4.main(args);
                break;
            case 5:
                Program5.main(args);
                break;
            case 6:
                Program6.main(args);
                break;
            case 7:
                Program7.main(args);
                break;
            case 8:
                Program8.main(args);
                break;
            case 9:
                Program9.main(args);
                break;
            case 10:
                Program10.main(args);
                break;

            default:
                System.out.println("Invalid choice.");
        }

        scanner.close();
    }
}

// ========== P R O G R A M  1 ==========
class Program1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numStudents = 0;
        while (true) {
            System.out.print("Enter the number of students (1-50): ");
            if (scanner.hasNextInt()) {
                numStudents = scanner.nextInt();
                if (numStudents >= 1 && numStudents <= 50) {
                    break;
                }
            } else {
  
                scanner.next();
            }
            System.out.println("Invalid number of students. Please enter a value between 1 and 50.");
        }

        int[] scores = new int[numStudents];

        for (int i = 0; i < numStudents; i++) {
            while (true) {
                System.out.print("Enter score for Student " + (i + 1) + " (0-100): ");
                if (scanner.hasNextInt()) {
                    int score = scanner.nextInt();

                    if (score >= 0 && score <= 100) {
                        scores[i] = score;
                        break;
                    }
                } else {
                    scanner.next();
                }
                System.out.println("Invalid input. Please enter a score from 0 to 100.");
            }
        }

        int totalSum = 0;
        int highestScore = scores[0];
        int lowestScore = scores[0];
        int passingCount = 0;
        int failingCount = 0;

        for (int i = 0; i < numStudents; i++) {
            int currentScore = scores[i];

            totalSum += currentScore;

            if (currentScore > highestScore) {
                highestScore = currentScore;
            }

            if (currentScore < lowestScore) {
                lowestScore = currentScore;
            }

            if (currentScore >= 75) {
                passingCount++;
            } else {
                failingCount++;
            }
        }

 
        double averageScore = (double) totalSum / numStudents;

        System.out.println("\n--- Statistical Summary ---");
        System.out.printf("Average Score: %.2f\n", averageScore);
        System.out.println("Highest Score: " + highestScore);
        System.out.println("Lowest Score: " + lowestScore);
        System.out.println("Passing Scores (>= 75): " + passingCount);
        System.out.println("Failing Scores (< 75): " + failingCount);

        System.out.print("Student(s) tied for the highest score: ");
        boolean first = true;
        for (int i = 0; i < numStudents; i++) {
            if (scores[i] == highestScore) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print("Student " + (i + 1));
                first = false;
            }
        }
        System.out.println();

        scanner.close();
    }
}

// ========== P R O G R A M  2 ==========
class Program2 {
    public static void main(String[] args) {
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};

        int[] stock = new int[names.length];
        int[] suggestedOrder = new int[names.length];
        boolean[] flagged = new boolean[names.length];

        Scanner scanner = new Scanner(System.in);

        int totalStock = 0;
        int totalSuggestedOrder = 0;

        for (int i = 0; i < names.length; i++) {
            while (true) {
                System.out.print("Enter current stock for " + names[i] + ": ");
                if (scanner.hasNextInt()) {
                    int inputStock = scanner.nextInt();

                    if (inputStock < 0 || inputStock > 10000) {
                        System.out.println("Invalid input! Stock must be between 0 and 10000. Try again.");
                    } else {
                        stock[i] = inputStock;
                        totalStock += inputStock;
                        break;
                    }
                } else {
                    System.out.println("Invalid input! Please enter a valid integer.");
                    scanner.next();
                }
            }


            if (stock[i] <= reorder[i]) {
                flagged[i] = true;
                suggestedOrder[i] = target[i] - stock[i];
                totalSuggestedOrder += suggestedOrder[i];
            } else {
                flagged[i] = false;
                suggestedOrder[i] = 0;
            }
        }

        System.out.printf("%-12s | %-12s | %-12s | %-12s | %-10s | %-16s\n",
                "Product", "Current Stock", "Reorder Lvl", "Target Lvl", "Status", "Suggested Order");

        for (int i = 0; i < names.length; i++) {
            String status = flagged[i] ? "FLAGGED" : "OK";
            System.out.printf("%-12s | %-12d | %-12d | %-12d | %-10s | %-16d\n",
                    names[i], stock[i], reorder[i], target[i], status, suggestedOrder[i]);
        }

        System.out.println("Total Units in Stock: " + totalStock);
        System.out.println("Total Suggested Order Units: " + totalSuggestedOrder);

        scanner.close();
    }
}

// ========== P R O G R A M  3 ==========
class Program3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int BRANCHES = 3;
        final int DAYS = 5;
        final int MAX_SALES = 1000000;

        int[][] sales = new int[BRANCHES][DAYS];
        int[] branchTotals = new int[BRANCHES];
        int[] dayTotals = new int[DAYS];
        int grandTotal = 0;

        System.out.println("=== Branch Sales Matrix Input ===");
        for (int b = 0; b < BRANCHES; b++) {
            System.out.println("\nEnter sales for Branch " + (b + 1) + ":");
            for (int d = 0; d < DAYS; d++) {
                while (true) {
                    System.out.print("  Day " + (d + 1) + " (0 - 1000000): ");
                    if (scanner.hasNextInt()) {
                        int amount = scanner.nextInt();
                        if (amount >= 0 && amount <= MAX_SALES) {
                            sales[b][d] = amount;
                            break;
                        } else {
                            System.out.println("  [Invalid] Amount must be between PHP 0 and PHP 1,000,000.");
                        }
                    } else {
                        System.out.println("  [Invalid] Please enter a whole peso number.");
                        scanner.next();
                    }
                }
            }
        }

   
        for (int b = 0; b < BRANCHES; b++) {
            for (int d = 0; d < DAYS; d++) {
                branchTotals[b] += sales[b][d];
                dayTotals[d] += sales[b][d];
                grandTotal += sales[b][d];
            }
        }

        int highestBranchTotal = branchTotals[0];
        for (int b = 1; b < BRANCHES; b++) {
            if (branchTotals[b] > highestBranchTotal) {
                highestBranchTotal = branchTotals[b];
            }
        }

        System.out.println("\n================ SALES REPORT ================");
        System.out.printf("%-10s", "Branch");
        for (int d = 0; d < DAYS; d++) {

            System.out.printf("%10s", "Day " + (d + 1));
        }
        System.out.printf("%14s%n", "Branch Total");
        System.out.println("------------------------------------------------------------------------");

        for (int b = 0; b < BRANCHES; b++) {
            System.out.printf("%-10s", "Branch " + (b + 1));
            for (int d = 0; d < DAYS; d++) {
                System.out.printf("%10d", sales[b][d]);
            }
            System.out.printf("%14d%n", branchTotals[b]);
        }

        System.out.println("------------------------------------------------------------------------");
        System.out.printf("%-10s", "Day Total");
        for (int d = 0; d < DAYS; d++) {
            System.out.printf("%10d", dayTotals[d]);
        }
        System.out.printf("%14d%n", grandTotal);
        System.out.println("========================================================================");

        System.out.println("\nHighest Branch Total: PHP " + highestBranchTotal);
        System.out.print("Top Performing Branch(es): ");
        boolean firstPrinted = true;
        for (int b = 0; b < BRANCHES; b++) {
            if (branchTotals[b] == highestBranchTotal) {
                if (!firstPrinted) {
                    System.out.print(", ");
                }
                System.out.print("Branch " + (b + 1));
                firstPrinted = false;
            }
        }
        System.out.println();

        scanner.close();
    }
}

// ========== P R O G R A M  4 ==========
class Program4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] seats = new int[4][5];
        int choice = 0;

        displaySeats(seats);
        System.out.println("Available seats: " + countAvailableSeats(seats));

        while (choice != 4) {
            System.out.println("\n--- Seat Reservation Menu ---");
            System.out.println("1. Book a seat");
            System.out.println("2. Cancel a booking");
            System.out.println("3. Display seat matrix");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number from 1 to 4.");
                scanner.next();
                continue;
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    bookSeat(scanner, seats);
                    break;
                case 2:
                    cancelSeat(scanner, seats);
                    break;
                case 3:
                    displaySeats(seats);
                    System.out.println("Available seats: " + countAvailableSeats(seats));
                    break;
                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 4.");
            }
        }

        scanner.close();
    }

    public static void displaySeats(int[][] seats) {
        System.out.println("\nSeat Matrix (0 = Available, 1 = Booked):");
        System.out.println("      Col 1  Col 2  Col 3  Col 4  Col 5");
        for (int r = 0; r < seats.length; r++) {
            System.out.print("Row " + (r + 1) + "   ");
            for (int c = 0; c < seats[r].length; c++) {
                System.out.print(seats[r][c] + "      ");
            }
            System.out.println();
        }
    }

    public static void bookSeat(Scanner scanner, int[][] seats) {
        int[] coords = getSeatCoordinates(scanner);
        // null means the row/column input was invalid, so stop here.
        if (coords == null) return;

        int rowIdx = coords[0];
        int colIdx = coords[1];

        if (seats[rowIdx][colIdx] == 1) {
            System.out.println("Error: Seat at Row " + (rowIdx + 1) + ", Column " + (colIdx + 1) + " is already occupied.");
        } else {
            seats[rowIdx][colIdx] = 1;
            System.out.println("Success: Seat at Row " + (rowIdx + 1) + ", Column " + (colIdx + 1) + " has been booked.");
        }

        System.out.println("Available seats: " + countAvailableSeats(seats));
    }

    public static void cancelSeat(Scanner scanner, int[][] seats) {
        int[] coords = getSeatCoordinates(scanner);
        if (coords == null) return;

        int rowIdx = coords[0];
        int colIdx = coords[1];

        if (seats[rowIdx][colIdx] == 0) {
            System.out.println("Error: Seat at Row " + (rowIdx + 1) + ", Column " + (colIdx + 1) + " is already empty.");
        } else {
            seats[rowIdx][colIdx] = 0;
            System.out.println("Success: Booking at Row " + (rowIdx + 1) + ", Column " + (colIdx + 1) + " has been canceled.");
        }

        System.out.println("Available seats: " + countAvailableSeats(seats));
    }

    public static int[] getSeatCoordinates(Scanner scanner) {
        System.out.print("Enter row number (1-4): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Row must be an integer.");
            scanner.next();
            return null;
        }
        int row = scanner.nextInt();

        System.out.print("Enter column number (1-5): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Column must be an integer.");
            scanner.next();
            return null;
        }
        int col = scanner.nextInt();

        if (row < 1 || row > 4 || col < 1 || col > 5) {
            System.out.println("Error: Invalid seat position. Row must be 1-4 and Column must be 1-5.");
            return null;
        }

        return new int[]{row - 1, col - 1};
    }

    public static int countAvailableSeats(int[][] seats) {
        int count = 0;
        for (int r = 0; r < seats.length; r++) {
            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c] == 0) {
                    count++;
                }
            }
        }
        return count;
    }
}

// ========== P R O G R A M  5 ==========
class Program5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] temperatures = new int[3][4];

        System.out.println("=== Temperature Data Entry (-20 to 60 Celsius) ===");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Enter temperature for Sensor " + (i + 1) + ", Period " + (j + 1) + ": ");
                int temp = scanner.nextInt();

                while (temp < -20 || temp > 60) {
                    System.out.println("Invalid input: Reading must be between -20 and 60.");
                    System.out.print("Enter temperature for Sensor " + (i + 1) + ", Period " + (j + 1) + ": ");
                    temp = scanner.nextInt();
                }

                temperatures[i][j] = temp;
            }
        }

        System.out.println("\n=== Average Temperature per Sensor ===");
        for (int i = 0; i < 3; i++) {
            int sum = 0;
            for (int j = 0; j < 4; j++) {
                sum += temperatures[i][j];
            }
      
            double average = sum / 4.0;
    
            System.out.printf("Sensor %d Average: %.2f Celsius%n", (i + 1), average);
        }

        System.out.println("\n=== High Temperature Alerts (> 35 Celsius) ===");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                if (temperatures[i][j] > 35) {
                    System.out.println("Alert: " + temperatures[i][j] + " Celsius at Sensor " + (i + 1) + ", Period " + (j + 1));
                }
            }
        }

        int maxTemp = temperatures[0][0];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                if (temperatures[i][j] > maxTemp) {
                    maxTemp = temperatures[i][j];
                }
            }
        }

        System.out.println("\n=== Maximum Temperature ===");
        System.out.println("Maximum recorded temperature: " + maxTemp + " Celsius");
        System.out.println("Found at:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                if (temperatures[i][j] == maxTemp) {
                    System.out.println("- Sensor " + (i + 1) + ", Period " + (j + 1));
                }
            }
        }

        scanner.close();
    }
}

// ========== P R O G R A M  6 ==========
class Program6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] names = {"USB", "Notebook", "Pen", "Folder"};
  
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};

        int[] cart = {0, 0, 0, 0};

        boolean running = true;

        while (running) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add item");
            System.out.println("2. Remove item");
            System.out.println("3. View cart");
            System.out.println("4. Pay");
            System.out.println("5. Cancel");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                for (int i = 0; i < 4; i++) {
               
                    int available = stock[i] - cart[i];
                    System.out.println((i + 1) + ". " + names[i] + " - PHP " + prices[i] + " (Available: " + available + ")");
                }
                System.out.print("Pick product (1-4): ");
        
                int item = sc.nextInt() - 1;

                if (item < 0 || item > 3) {
                    System.out.println("Invalid product.");
                } else {
                    System.out.print("Quantity to add: ");
                    int qty = sc.nextInt();

    
                    if (qty <= 0 || cart[item] + qty > stock[item]) {
                        System.out.println("Invalid quantity or not enough stock.");
                    } else {
                        cart[item] = cart[item] + qty;
                        System.out.println("Added to cart!");
                    }
                }
            } else if (choice == 2) {
                System.out.print("Pick product to remove (1-4): ");
                int item = sc.nextInt() - 1;

                if (item < 0 || item > 3 || cart[item] == 0) {
                    System.out.println("Item is not in your cart.");
                } else {
                    System.out.print("Quantity to remove: ");
                    int qty = sc.nextInt();

                    if (qty <= 0 || qty > cart[item]) {
                        System.out.println("Invalid quantity.");
                    } else {
                        cart[item] = cart[item] - qty;
                        System.out.println("Removed from cart!");
                    }
                }
            } else if (choice == 3) {
                int subtotal = 0;
                System.out.println("\n--- YOUR CART ---");
                for (int i = 0; i < 4; i++) {
                    if (cart[i] > 0) {
                        int lineTotal = prices[i] * cart[i];
                        subtotal = subtotal + lineTotal;
                        System.out.println(names[i] + " x" + cart[i] + " = PHP " + lineTotal);
                    }
                }
                System.out.println("Subtotal: PHP " + subtotal);
            } else if (choice == 4) {

                int subtotalCentavos = 0;
                for (int i = 0; i < 4; i++) {

                    subtotalCentavos = subtotalCentavos + (prices[i] * cart[i] * 100);
                }

                if (subtotalCentavos == 0) {
                    System.out.println("Cannot checkout an empty cart.");
                } else {
                    int discountCentavos = 0;
                    if (subtotalCentavos >= 100000) {
                        discountCentavos = (subtotalCentavos + 5) / 10;
                    }

                    int totalCentavos = subtotalCentavos - discountCentavos;
                    printMoney("Subtotal:", subtotalCentavos);
                    printMoney("Discount:", discountCentavos);
                    printMoney("Total:", totalCentavos);

                    System.out.print("Enter cash (whole pesos): ");
                    int cashPesos = sc.nextInt();
                    int cashCentavos = cashPesos * 100;

                    if (cashCentavos < totalCentavos) {
                        System.out.println("Insufficient payment! Cart and stock unchanged.");
                    } else {
                        for (int i = 0; i < 4; i++) {
                            stock[i] = stock[i] - cart[i];
                        }

                        int changeCentavos = cashCentavos - totalCentavos;

                        System.out.println("\n=== RECEIPT ===");
                        for (int i = 0; i < 4; i++) {
                            if (cart[i] > 0) {
                                System.out.println(names[i] + " x" + cart[i] + " : PHP " + (prices[i] * cart[i]) + ".00");
                            }
                        }
                        printMoney("Subtotal:", subtotalCentavos);
                        printMoney("Discount:", discountCentavos);
                        printMoney("Total:", totalCentavos);
                        printMoney("Cash:", cashCentavos);
                        printMoney("Change:", changeCentavos);
                        System.out.println("===============");

                        running = false;
                    }
                }
            } else if (choice == 5) {
                System.out.println("Sale cancelled. Stock unchanged.");
                running = false;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }

    public static void printMoney(String label, int centavos) {
        System.out.printf("%-9s PHP %d.%02d%n", label, centavos / 100, centavos % 100);
    }
}

// ========== P R O G R A M  7 ==========
class Program7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };

        int[][] history = new int[50][4];
        int historyCount = 0;

        System.out.println("=== INITIAL STOCK ===");
        displayStock(stock);

        int choice = 0;
        while (choice != 4) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Transfer Stock");
            System.out.println("2. Display Stock");
            System.out.println("3. Show History");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.print("From Warehouse (1-3): ");
                int fromW = input.nextInt();
                System.out.print("To Warehouse (1-3): ");
                int toW = input.nextInt();
                System.out.print("Product (1-4): ");
                int prod = input.nextInt();
                System.out.print("Quantity: ");
                int qty = input.nextInt();

                // Convert 1-based user input to 0-based array indexes.
                int fromIndex = fromW - 1;
                int toIndex = toW - 1;
                int prodIndex = prod - 1;

                if (fromW < 1 || fromW > 3 || toW < 1 || toW > 3 || prod < 1 || prod > 4) {
                    System.out.println("Rejected: Invalid warehouse or product number.");
                } else if (fromIndex == toIndex) {
                    System.out.println("Rejected: Cannot transfer to the same warehouse.");
                } else if (qty <= 0) {
                    System.out.println("Rejected: Quantity must be greater than 0.");
                } else if (stock[fromIndex][prodIndex] < qty) {
                    System.out.println("Rejected: Not enough stock in source warehouse.");
                } else if (stock[toIndex][prodIndex] + qty > 1000) {
                    System.out.println("Rejected: Destination warehouse limit of 1000 exceeded.");
                } else if (historyCount >= 50) {
                    System.out.println("Rejected: History is full (50 transfers max).");
                } else {
                    stock[fromIndex][prodIndex] -= qty;
                    stock[toIndex][prodIndex] += qty;
                    
                    history[historyCount][0] = fromW;
                    history[historyCount][1] = toW;
                    history[historyCount][2] = prod;
                    history[historyCount][3] = qty;
                    historyCount++;

                    System.out.println("Transfer successful!");
                }
            } else if (choice == 2) {
                System.out.println("\n=== CURRENT STOCK ===");
                displayStock(stock);
            } else if (choice == 3) {
                System.out.println("\n=== TRANSFER HISTORY ===");
                if (historyCount == 0) {
                    System.out.println("No transfers yet.");
                } else {
                    for (int i = 0; i < historyCount; i++) {
                        System.out.println((i + 1) + ". Warehouse " + history[i][0]
                            + " -> Warehouse " + history[i][1]
                            + " | Product " + history[i][2]
                            + " | Qty: " + history[i][3]);
                    }
                }
            } else if (choice == 4) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice. Pick 1 to 4.");
            }
        }
    }

    public static void displayStock(int[][] stock) {
        int[] productTotals = new int[4];
        int grandTotal = 0;

        for (int w = 0; w < 3; w++) {
            System.out.print("Warehouse " + (w + 1) + ": ");
            for (int p = 0; p < 4; p++) {
                System.out.print(stock[w][p] + "\t");
                productTotals[p] += stock[w][p];
                grandTotal += stock[w][p];
            }
            System.out.println();
        }

        System.out.print("Product Totals: ");
        for (int p = 0; p < 4; p++) {
            System.out.print(productTotals[p] + "\t");
        }
        System.out.println("\nCombined Total Stock: " + grandTotal);
    }
}

// ========== P R O G R A M  8 ==========
class Program8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = 0;
        while (n < 2 || n > 10) {
            System.out.print("Enter number of students (2 to 10): ");
            n = input.nextInt();
            if (n < 2 || n > 10) {
                System.out.println("Invalid! Please enter 2 to 10.");
            }
        }

        int[][] marks = new int[n][4];
        double[] average = new double[n];
        String[] status = new String[n];
        
        int[] order = new int[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
            int sum = 0;
            boolean hasLowScore = false;

            System.out.println("\nEnter 4 scores (0 to 100) for Student " + (i + 1) + ":");
            for (int j = 0; j < 4; j++) {
                int score = -1;
                while (score < 0 || score > 100) {
                    System.out.print("Subject " + (j + 1) + ": ");
                    score = input.nextInt();
                    if (score < 0 || score > 100) {
                        System.out.println("Invalid! Enter 0 to 100.");
                    }
                }
                marks[i][j] = score;
                sum = sum + score;

                if (score < 60) {
                    hasLowScore = true;
                }
            }

            average[i] = sum / 4.0;

            if (average[i] >= 75.0 && hasLowScore == false) {
                status[i] = "Qualified";
            } else {
                status[i] = "Not Qualified";
            }
        }

        double[] subjectAvg = new double[4];
        double lowestAvg = 100.0;

        for (int j = 0; j < 4; j++) {
            int subjectSum = 0;
            for (int i = 0; i < n; i++) {
                subjectSum = subjectSum + marks[i][j];
            }

            subjectAvg[j] = (double) subjectSum / n;

            if (subjectAvg[j] < lowestAvg) {
                lowestAvg = subjectAvg[j];
            }
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                int currentStudent = order[j];
                int nextStudent = order[j + 1];

                if (average[currentStudent] < average[nextStudent]) {
                    int temp = order[j];
                    order[j] = order[j + 1];
                    order[j + 1] = temp;
                }
            }
        }

        System.out.println("\n--- STUDENT RANKINGS ---");
        int rank = 1;
        for (int i = 0; i < n; i++) {
            int studentIndex = order[i];

            if (i > 0) {
                int prevStudentIndex = order[i - 1];

                if (average[studentIndex] < average[prevStudentIndex]) {
                    rank = i + 1;
                }
            }

            System.out.println("Rank " + rank + ": Student " + (studentIndex + 1)
                    + " | Average: " + average[studentIndex]
                    + " | Status: " + status[studentIndex]);
        }

        System.out.println("\n--- SUBJECT AVERAGES ---");
        for (int j = 0; j < 4; j++) {
            System.out.println("Subject " + (j + 1) + " Average: " + subjectAvg[j]);
        }

        System.out.print("Subject(s) needing support: ");
        for (int j = 0; j < 4; j++) {
            if (subjectAvg[j] == lowestAvg) {
                System.out.print("Subject " + (j + 1) + " ");
            }
        }
        System.out.println();
    }
}

// ========== P R O G R A M  9 ==========
class Program9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] seats = new int[5][8];
        int nextId = 1;

        while (true) {
            System.out.println("\n1. Book  2. Cancel  3. Display  4. Exit");
            System.out.print("Choice: ");
            if (!input.hasNextInt()) {
                input.next();
                continue;
            }
            int choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Group size (1-8): ");
                if (!input.hasNextInt()) {
                    input.next();
                    continue;
                }
                int size = input.nextInt();

                if (size < 1 || size > 8) {
                    System.out.println("Size must be 1 to 8.");
                    continue;
                }

                if (bookGroup(seats, size, nextId)) {
                    System.out.println("Booked! ID: " + nextId);
                    nextId++; 
                } else {
                    System.out.println("No block of " + size + " seats available.");
                }
            } else if (choice == 2) {
                System.out.print("Booking ID to cancel: ");
                if (!input.hasNextInt()) {
                    input.next();
                    continue;
                }
                int id = input.nextInt();

                if (cancelBooking(seats, id)) {
                    System.out.println("ID " + id + " cancelled.");
                } else {
                    System.out.println("Invalid or unknown ID.");
                }
                displaySeats(seats); 
            } else if (choice == 3) {
                displaySeats(seats);
            } else if (choice == 4) {
                break;
            }
        }
    }

    public static boolean bookGroup(int[][] seats, int size, int id) {
        for (int r = 0; r < seats.length; r++) {
            int emptyInARow = 0; 

            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c] == 0) {
                    emptyInARow++;
                } else {
                    emptyInARow = 0; 
                }

                if (emptyInARow == size) {
                    for (int k = 0; k < size; k++) {
                        seats[r][c - k] = id;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean cancelBooking(int[][] seats, int id) {
        boolean found = false;

        if (id > 0) {
            for (int r = 0; r < seats.length; r++) {
                for (int c = 0; c < seats[r].length; c++) {
                    if (seats[r][c] == id) {
                        seats[r][c] = 0;
                        found = true;
                    }
                }
            }
        }
        return found;
    }

    public static void displaySeats(int[][] seats) {
        System.out.println("\nSeating Chart:");
        for (int r = 0; r < seats.length; r++) {
            System.out.print("Row " + (r + 1) + ": ");
            for (int c = 0; c < seats[r].length; c++) {
                System.out.print(seats[r][c] + " ");
            }
            System.out.println();
        }
    }
}

// ========== P R O G R A M  10 ==========
class Program10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] openingStock = {10, 15, 20};
        int[] stock = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};

        int[][] received = new int[3][7];
        int[][] demand = new int[3][7];
        int[][] sold = new int[3][7];
        int[][] closing = new int[3][7];

        for (int day = 0; day < 7; day++) {
            System.out.println("\n=== DAY " + (day + 1) + " ===");

            for (int prod = 0; prod < 3; prod++) {
                int deliv = getValidInput(input, "Product " + (prod + 1) + " delivery (0-1000): ");
                received[prod][day] = deliv;

                int dem = getValidInput(input, "Product " + (prod + 1) + " demand (0-1000): ");
                demand[prod][day] = dem;

                int available = stock[prod] + deliv;

                if (dem <= available) {
                    sold[prod][day] = dem;
                } else {
                    sold[prod][day] = available;
                }

                closing[prod][day] = available - sold[prod][day];
                stock[prod] = closing[prod][day];
            }
        }

        System.out.println("\n==========================================");
        System.out.println("             WEEKLY SUMMARY               ");
        System.out.println("==========================================");

        for (int prod = 0; prod < 3; prod++) {
            int totalReceived = 0;
            int totalSold = 0;
            int totalLost = 0;

            for (int day = 0; day < 7; day++) {
                totalReceived += received[prod][day];
                totalSold += sold[prod][day];
                totalLost += (demand[prod][day] - sold[prod][day]);
            }

            int productRevenue = totalSold * price[prod];
            int finalStock = stock[prod];

            System.out.println("\nProduct " + (prod + 1) + " (Price: PHP " + price[prod] + ")");
            System.out.println("  Units Sold  : " + totalSold);
            System.out.println("  Lost Units  : " + totalLost);
            System.out.println("  Revenue     : PHP " + productRevenue);
            System.out.println("  Final Stock : " + finalStock);

            if (finalStock <= reorder[prod]) {
                System.out.println("  Alert       : LOW STOCK! (At or below reorder level of " + reorder[prod] + ")");
            } else {
                System.out.println("  Alert       : Stock level OK");
            }

            int expectedClosing = openingStock[prod] + totalReceived - totalSold;
            boolean isVerified = (expectedClosing == finalStock);
            System.out.println("  Verified    : " + isVerified + " (" + openingStock[prod] + " + " + totalReceived + " - " + totalSold + " = " + finalStock + ")");
        }

        System.out.println("\n--- DAILY REVENUE ---");
        int[] dailyRevenue = new int[7];

        int maxRevenue = 0;

        for (int day = 0; day < 7; day++) {
            int rev = 0;
            for (int prod = 0; prod < 3; prod++) {
                rev += sold[prod][day] * price[prod];
            }
            dailyRevenue[day] = rev;
            System.out.println("Day " + (day + 1) + ": PHP " + rev);

            if (rev > maxRevenue) {
                maxRevenue = rev;
            }
        }

        System.out.print("\nHighest Revenue Day(s) (PHP " + maxRevenue + "): ");
        boolean first = true;
        for (int day = 0; day < 7; day++) {
            if (dailyRevenue[day] == maxRevenue) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print("Day " + (day + 1));
                first = false;
            }
        }
        System.out.println();

        input.close();
    }

    public static int getValidInput(Scanner input, String prompt) {
        int value = -1;
        while (value < 0 || value > 1000) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                value = input.nextInt();
                if (value < 0 || value > 1000) {
                    System.out.println("Error: Value must be between 0 and 1000.");
                }
            } else {
                System.out.println("Error: Please enter a valid whole number.");
                input.next(); 
            }
        }
        return value;
    }
}
