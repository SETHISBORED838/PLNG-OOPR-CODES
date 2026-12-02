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
            case 4:
                Program4.main(args);
            case 5:
                Program5.main(args);
            case 6:
                Program6.main(args);
    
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

                    System.out.printf("Subtotal: PHP %d.%02d%n", subtotalCentavos / 100, subtotalCentavos % 100);
                    System.out.printf("Discount: PHP %d.%02d%n", discountCentavos / 100, discountCentavos % 100);
                    System.out.printf("Total:    PHP %d.%02d%n", totalCentavos / 100, totalCentavos % 100);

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
                        System.out.printf("Subtotal: PHP %d.%02d%n", subtotalCentavos / 100, subtotalCentavos % 100);
                        System.out.printf("Discount: PHP %d.%02d%n", discountCentavos / 100, discountCentavos % 100);
                        System.out.printf("Total:    PHP %d.%02d%n", totalCentavos / 100, totalCentavos % 100);
                        System.out.printf("Cash:     PHP %d.%02d%n", cashCentavos / 100, cashCentavos % 100);
                        System.out.printf("Change:   PHP %d.%02d%n", changeCentavos / 100, changeCentavos % 100);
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
}
