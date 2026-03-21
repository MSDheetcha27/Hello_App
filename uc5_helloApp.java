public class uc5_helloApp {
    public static void main(String[] args) {

        // Always print default greeting
        System.out.println("Hello, World!");

        // Enhanced for loop (runs only if args exist)
        for (String name : args) {
            System.out.println("Hello, " + name + "!");
        }
    }
}