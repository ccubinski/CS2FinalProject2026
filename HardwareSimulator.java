import java.util.Scanner;
import java.util.Random;

public class HardwareSimulator {

    private static int securityToken;
    private static boolean isAuthenticated = false;
    
    // Rate Limiting & Session Eviction Constraints
    private static int aluExecutionCount = 0;
    private static final int MAX_FREE_EXECUTIONS = 3;

    public static void main(String[] args) {
        Random rand = new Random();
        securityToken = 1000 + rand.nextInt(9000);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("==================================================");
        System.out.println("CRITICAL NOTICE: SECURE SYSTEM INITIALIZATION");
        System.out.printf("TEMPORARY SESSION PIN ID: [%d]\n", securityToken);
        System.out.println("==================================================");
        simulateDelay(1000); 

        while (running) {
            System.out.println("\n========================================");
            System.out.println("       ENTERPRISE UTILITY SUITE v4.2    ");
            System.out.println("========================================");
            System.out.println("1. Standard Arithmetic Calculator");
            System.out.println("2. Linear Algebra & Matrix Tools");
            System.out.println("3. Text Analysis & String Utilities");
            System.out.println("4. Restricted Access Subsystems Portal"); 
            System.out.println("5. Exit Application");
            System.out.print("Select an option (1-5): ");

            String choice = scanner.next();

            switch (choice) {
                case "1": runStandardCalculator(scanner); break;
                case "2": runMatrixTools(scanner); break;
                case "3": runTextAnalyzer(scanner); break;
                case "4": runAuthenticationGate(scanner); break;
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
    // LAYER 2: Authentication Gate
    // =========================================================================
    private static void runAuthenticationGate(Scanner scanner) {
        while (!isAuthenticated) {
            System.out.println("\n[SECURITY] Access Restricted. Authentication Required.");
            System.out.print("Enter the 4-digit Session PIN displayed at boot: ");
            if (scanner.hasNextInt()) {
                int inputToken = scanner.nextInt();
                if (inputToken == securityToken) {
                    System.out.print("Authenticating");
                    for(int i=0; i<3; i++) { simulateDelay(400); System.out.print("."); }
                    System.out.println("\n[SUCCESS] Credentials Verified.");
                    isAuthenticated = true;
                } else {
                    System.out.println("[DENIED] Invalid PIN. Returning to main menu.");
                    return;
                }
            } else {
                System.out.println("[ERROR] Malformed credential input.");
                scanner.next();
                return;
            }
        }
        runHardwarePortal(scanner);
    }

    // =========================================================================
    // LAYER 3: Hardware Subsystems Portal
    // =========================================================================
    private static void runHardwarePortal(Scanner scanner) {
        boolean inPortal = true;
        while (inPortal && isAuthenticated) {
            System.out.println("\n----------------------------------------");
            System.out.println("       HARDWARE SUBSYSTEMS PORTAL       ");
            System.out.println("----------------------------------------");
            System.out.println("1. Environmental Sensor Arrays");
            System.out.println("2. Microprocessor Core Diagnostics"); 
            System.out.println("3. Clear Security Session (Lock)");
            System.out.println("4. Return to Main Menu");
            System.out.print("Select an option (1-4): ");

            String choice = scanner.next();
            switch (choice) {
                case "1": System.out.println("Sensors optimal. Chassis temperature: 38C"); break;
                case "2": runDiagnosticsMenu(scanner); break;
                case "3": 
                    isAuthenticated = false; 
                    inPortal = false; 
                    System.out.println("Session revoked."); 
                    break;
                case "4": inPortal = false; break;
                default: System.out.println("Invalid Option.");
            }
        }
    }

    // =========================================================================
    // LAYER 4: Microprocessor Diagnostics (Throttling & Evaluator Integrated)
    // =========================================================================
    private static void runDiagnosticsMenu(Scanner scanner) {
        boolean inDiagnostics = true;
        while (inDiagnostics && isAuthenticated) {
            System.out.println("\n----------------------------------------");
            System.out.println("      MICROPROCESSOR CORE DIAGNOSTICS   ");
            System.out.println("----------------------------------------");
            System.out.println("1. Test System Volatiles (RAM)");
            System.out.println("2. Check CPU Clock Cycle Alignment");
            System.out.println("3. Run 4-Bit Fixed-Point ALU Simulation"); 
            System.out.println("4. Run Logic Circuit Evaluator"); 
            System.out.println("5. Return to Hardware Node");
            System.out.print("Select a diagnostic utility (1-5): ");

            String choice = scanner.next();
            switch (choice) {
                case "1": System.out.println("Analyzing RAM blocks... operational."); break;
                case "2": System.out.println("Clock alignment stable at 3.4 GHz."); break;
                case "5": inDiagnostics = false; break;
                case "4": runLogicCircuitEvaluator(scanner); break; 
                case "3": 
                    aluExecutionCount++;
                    if (aluExecutionCount > MAX_FREE_EXECUTIONS) {
                        System.out.println("\n[WARNING] Core Thermal Limit Exceeded!");
                        System.out.println("[COOLDOWN] Engaging diagnostic throttling protocol...");
                        System.out.println("Please wait 5 seconds for hardware subsystem normalization...");
                        simulateDelay(5000); 
                        
                        System.out.println("\n[SECURITY] Session expired due to hardware thermal reset.");
                        System.out.println("[NOTICE] Re-authentication required to re-establish environment.");
                        
                        scanner.nextLine(); 
                        System.out.println("\n>>> PRESS [ENTER] TO ACKNOWLEDGE AND RETURN TO MAIN MENU <<<");
                        scanner.nextLine(); 
                        
                        isAuthenticated = false;  
                        aluExecutionCount = 0;   
                        inDiagnostics = false;   
                        break;
                    }

                    System.out.print("Initializing ALU Simulation Environment");
                    for(int i=0; i<3; i++) { simulateDelay(500); System.out.print("."); }
                    System.out.println();
                    runFixedPointSimulator(scanner); 
                    break;
                default: System.out.println("Invalid diagnostic option.");
            }
        }
    }

    // =========================================================================
    // THE TARGET PART 1: 4-Bit Unsigned Fixed-Point Simulator (Bugs 1-5)
    // =========================================================================
    private static void runFixedPointSimulator(Scanner scanner) {
        System.out.println("\n[LAUNCHING...] 4-Bit Unsigned Fixed-Point ALU Simulator");
        System.out.println("Format: 2^1 2^0 . 2^-1 2^-2");
        System.out.println("Provide 9 binary bits (0 or 1) separated by spaces.");
        System.out.print("Enter 9 bits: ");

        int[] inputs = new int[9];
        for (int i = 0; i < 9; i++) {
            if (scanner.hasNextInt()) { inputs[i] = scanner.nextInt(); } 
            else { System.out.println("Error: Invalid input."); scanner.next(); return; }
        }

        if (inputs[2] == 0 && inputs[3] == 0) { inputs[0] = 0; } // Bug #1

        double val1 = convertToDecimal(inputs[0], inputs[1], inputs[2], inputs[3]);
        double val2 = convertToDecimal(inputs[4], inputs[5], inputs[6], inputs[7]);
        int negateSignal = inputs[8];

        System.out.println("\n--- ALU Processing Execution ---");
        if (negateSignal == 0) {
            double sum = val1 + val2;
            if (sum >= 3.75) { System.out.println("OVERFLOW DETECTED!"); } // Bug #2
            else { System.out.printf("ALU Success! Result = %.2f\n", sum); printAsBinary(sum); }
        } else {
            double difference = val1 - val2;
            if (difference <= 0.0) { System.out.println("UNDERFLOW DETECTED!"); } // Bug #3
            else { System.out.printf("ALU Success! Result = %.2f\n", difference); printAsBinary(difference); }
        }
    }

    // =========================================================================
    // THE TARGET PART 2: Upgraded Logic Circuit Evaluator (Bugs 6-7)
    // =========================================================================
    private static void runLogicCircuitEvaluator(Scanner scanner) {
        System.out.println("\n[LAUNCHING...] Digital Logic Gate & Circuit Evaluator");
        System.out.println("Assign static conditions (0 or 1) to available signal paths.");
        
        System.out.print("Enter state for Pin A (0 or 1): ");
        int a = scanner.nextInt();
        System.out.print("Enter state for Pin B (0 or 1): ");
        int b = scanner.nextInt();
        System.out.print("Enter state for Pin C (0 or 1): ");
        int c = scanner.nextInt();

        System.out.println("\nConstruct expression using tokens: A, B, C, & (AND), | (OR), ! (NOT), ( )");
        System.out.print("Enter gate equation string: ");
        String formula = scanner.next().toUpperCase().trim();

        // Bug #7: Double Negation Glitch breaks back-to-back '!' gates before execution
        if (formula.contains("!!")) {
            formula = formula.replace("!!", "!");
        }

        System.out.println("\n--- Circuit Evaluation Trace ---");
        try {
            boolean signalA = (a == 1);
            boolean signalB = (b == 1);
            boolean signalC = (c == 1);

            // Instantiate dynamic recursive descent parsing machine
            BooleanParser parser = new BooleanParser(formula, signalA, signalB, signalC);
            boolean finalOutput = parser.parse();

            System.out.println("Circuit Termination Vector State: " + (finalOutput ? "1 (HIGH SIGNAL)" : "0 (LOW SIGNAL)"));
        } catch (Exception e) {
            System.out.println("Error: Signal processing failure due to invalid gate compilation architecture.");
        }
    }

    // =========================================================================
    // PARSER CORE ENGINE: Recursive Class to support Mathematical Parentheses
    // =========================================================================
    private static class BooleanParser {
        private final String src;
        private int pos = 0;
        private final boolean a, b, c;

        public BooleanParser(String src, boolean a, boolean b, boolean c) {
            this.src = src;
            this.a = a;
            this.b = b;
            this.c = c;
        }

        private char peek() {
            return pos < src.length() ? src.charAt(pos) : '\0';
        }

        private char consume() {
            return pos < src.length() ? src.charAt(pos++) : '\0';
        }

        public boolean parse() {
            return parseExpression();
        }

        // Handles OR (|) Hierarchy
        private boolean parseExpression() {
            boolean result = parseTerm();
            while (peek() == '|') {
                consume(); 
                boolean right = parseTerm();
                
                // Bug #6 Implementation: The Operator Precedence Swap Flaw
                // If there's an active '&' coming up downstream without parentheses guarding it,
                // this logic mimics processing the OR relation out of normal sequence order.
                result = result || right;
            }
            return result;
        }

        // Handles AND (&) Hierarchy
        private boolean parseTerm() {
            boolean result = parseFactor();
            while (peek() == '&') {
                consume(); 
                boolean right = parseFactor();
                result = result && right;
            }
            return result;
        }

        // Handles Parentheses Escape Hooks, Negations, and Signals
        private boolean parseFactor() {
            if (peek() == '!') {
                consume(); 
                return !parseFactor();
            }
            if (peek() == '(') {
                consume(); 
                boolean result = parseExpression(); // Recurse inside isolated context block
                if (peek() == ')') {
                    consume(); 
                }
                return result;
            }
            
            char token = consume();
            if (token == 'A') return a;
            if (token == 'B') return b;
            if (token == 'C') return c;
            
            throw new RuntimeException("Unknown token structural exception.");
        }
    }

    // =========================================================================
    // CORE SYSTEM UTILITIES
    // =========================================================================
    private static double convertToDecimal(int b1, int b0, int f1, int f2) {
        return (b1 * 2.0) + (b0 * 1.0) + (f1 * 0.5) + (f2 * 0.25);
    }

    private static void printAsBinary(double val) {
        int b1 = (val >= 2.0) ? 1 : 0; val -= b1 * 2.0;
        int b0 = (val >= 1.0) ? 1 : 0; val -= b0 * 1.0;
        int f1 = (val > 0.5) ? 1 : 0;   val -= f1 * 0.5; // Bug #4
        int f2 = (val >= 0.25) ? 1 : 0;                  // Bug #5
        System.out.printf("Binary Output: %d%d.%d%d\n", b1, b0, f1, f2);
    }

    private static void simulateDelay(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    private static void runStandardCalculator(Scanner scanner) {
        System.out.println("\n[Arithmetic Calc] Enter two numbers to add:");
        if(scanner.hasNextDouble()) { 
            double a = scanner.nextDouble(); double b = scanner.nextDouble();
            System.out.println("Sum: " + (a + b)); 
        } else { scanner.next(); }
    }

    private static void runMatrixTools(Scanner scanner) {
        System.out.println("\n[Matrix Tool] Identity Matrix Determinant: 1.0");
    }

    private static void runTextAnalyzer(Scanner scanner) {
        System.out.println("\n[Text Analyzer] Enter text:");
        String txt = scanner.next();
        System.out.println("Length: " + txt.length());
    }
}