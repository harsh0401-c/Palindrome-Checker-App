//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
/**
 * UC1: Application Entry & Welcome Message
 * Goal: Display a welcome message and app details at startup.
 */
    class UseCase1PalindromeCheckerApp {

        // The 'static' keyword allows JVM to call this without creating an object
        public static void main(String[] args) {

            // Console Output using System.out.println()
            System.out.println("============================================");
            System.out.println("   Welcome to Palindrome Checker App!       ");
            System.out.println("============================================");

            // Application Details
            System.out.println("Application Name: Palindrome Checker");
            System.out.println("Version         : 1.0.0");
            System.out.println("Status          : Initializing...");
            System.out.println("--------------------------------------------");

            System.out.println("Program is ready for palindrome processing.");
        }
    }
}
