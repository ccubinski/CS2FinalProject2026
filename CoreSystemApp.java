import java.util.Scanner;

public class CoreSystemApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n========================================");
            System.out.println("       ENTERPRISE UTILITY SUITE v4.2    ");
            System.out.println("========================================");
            System.out.println("1. Standard Arithmetic Calculator");
            System.out.println("2. Linear Algebra & Matrix Tools");
            System.out.println("3. Text Analysis & String Utilities");
            System.out.println("4. Advanced Hardware Subsystem Diagnostics"); // <- The gateway
            System.out.println("5. Exit Application");
            System.out.print("Select an option (1-5): ");

            String choice = scanner.next();

            switch (choice) {
                case "1":
                    runStandardCalculator(scanner);
                    break;
                case "2":
                    runMatrixTools(scanner);
                    break;
                case "3":
                    runTextAnalyzer(scanner);
                    break;
                case "4":
                    runDiagnosticsMenu(scanner);
                    break;
                case "5":
                    System.out.println("Exiting Enterprise Utility Suite. Goodbye.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    // =========================================================================
    // LAYER 2 MENU: Hardware Subsystem Diagnostics
    // =========================================================================
    private static void runDiagnosticsMenu(Scanner scanner) {
        boolean inDiagnostics = true;
        while (inDiagnostics) {
            System.out.println("\n----------------------------------------");
            System.out.println("      HARDWARE DIAGNOSTICS SUBSYSTEM    ");
            System.out.println("----------------------------------------");
            System.out.println("1. Test System Volatiles (RAM)");
            System.out.println("2. Check CPU Clock Cycle Alignment");
            System.out.println("3. Run 4-Bit Fixed-Point ALU Simulation"); // <- The actual target
            System.out.println("4. Return to Main Menu");
            System.out.print("Select a diagnostic utility (1-4): ");

            String choice = scanner.next();

            switch (choice) {
                case "1":
                    System.out.println("Analyzing RAM blocks... All blocks operational.");
                    break;
                case "2":
                    System.out.println("Clock alignment stable at 3.4 GHz.");
                    break;
                case "3":
                    // Run the simulator with the 5 hidden bugs included
                    runFixedPointSimulator(scanner); 
                    break;
                case "4":
                    inDiagnostics = false;
                    break;
                default:
                    System.out.println("Invalid diagnostic option.");
            }
        }
    }

    // =========================================================================
    // THE TARGET: 4-Bit Unsigned Fixed-Point Simulator (With 5 Injected Bugs)
    // =========================================================================
    private static void runFixedPointSimulator(Scanner scanner) {
        System.out.println("\n[LAUNCHING...] 4-Bit Unsigned Fixed-Point ALU Simulator");
        System.out.println("Format: 2^1 2^0 . 2^-1 2^-2");
        System.out.println("Provide 9 binary bits (0 or 1) separated by spaces.");
        System.out.println("Bits 1-4: Val1 | Bits 5-8: Val2 | Bit 9: Op (0=Add, 1=Sub)");
        System.out.print("Enter 9 bits: ");

        int[] inputs = new int[9];
        for (int i = 0; i < 9; i++) {
            if (scanner.hasNextInt()) {
                inputs[i] = scanner.nextInt();
                
                // Bug #1: Weak validation check (allows multi-digit integers like '01' or '000')
                if (inputs[i] < 0 || inputs[i] > 1) {
                    System.out.println("Error: All inputs must be binary (0 or 1).");
                    return;
                }
            } else {
                System.out.println("Error: Invalid input format.");
                scanner.next(); // Clear the bad token
                return;
            }
        }

        double val1 = convertToDecimal(inputs[0], inputs[1], inputs[2], inputs[3]);
        double val2 = convertToDecimal(inputs[4], inputs[5], inputs[6], inputs[7]);
        int negateSignal = inputs[8];

        System.out.println("\n--- ALU Processing Execution ---");
        if (negateSignal == 0) {
            double sum = val1 + val2;
            // Bug #2: Strict IEEE 754 precision boundary flaw on max sum limit
            if (sum > 3.75) {
                System.out.println("OVERFLOW DETECTED!");
            } else {
                System.out.printf("ALU Success! Result = %.2f\n", sum);
                printAsBinary(sum);
            }
        } else {
            double difference = val1 - val2;
            // Bug #3: Precision underflow trap near zero
            if (difference < 0.0) {
                System.out.println("UNDERFLOW DETECTED!");
            } else {
                System.out.printf("ALU Success! Result = %.2f\n", difference);
                printAsBinary(difference);
            }
        }
    }

    private static double convertToDecimal(int b1, int b0, int f1, int f2) {
        return (b1 * 2.0) + (b0 * 1.0) + (f1 * 0.5) + (f2 * 0.25);
    }

    private static void printAsBinary(double val) {
        int b1 = (val >= 2.0) ? 1 : 0;
        val -= b1 * 2.0;

        int b0 = (val >= 1.0) ? 1 : 0;
        val -= b0 * 1.0;

        int f1 = (val > 0.5) ? 1 : 0; // Bug #4: Strictly '>' instead of '>=' drops exactly 0.5
        val -= f1 * 0.5;

        int f2 = (val >= 0.25) ? 1 : 0; // Bug #5: Corrupted by the remaining cascade from Bug #4

        System.out.printf("Binary Output: %d%d.%d%d\n", b1, b0, f1, f2);
    }

    // =========================================================================
    // UNRELATED FILLER CODE (The Noise)
    // =========================================================================
    private static void runStandardCalculator(Scanner scanner) {
        System.out.println("\n[Arithmetic Calc] Enter two numbers to add:");
        if(scanner.hasNextDouble()) { double a = scanner.nextDouble(); double b = scanner.nextDouble();
        System.out.println("Sum: " + (a + b)); } else { scanner.next(); }
    }

    private static void runMatrixTools(Scanner scanner) {
        System.out.println("\n[Matrix Tool] Determinant Calculator (Mock)");
        System.out.println("Identity Matrix [1 0 / 0 1] Determinant: 1.0");
    }

    private static void runTextAnalyzer(Scanner scanner) {
        System.out.println("\n[Text Analyzer] Enter a string to count length:");
        String txt = scanner.next();
        System.out.println("Length: " + txt.length());
    }
}
