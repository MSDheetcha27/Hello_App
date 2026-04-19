class uc7_helloApp {

    // Method to build greeting message
    public static String buildGreetingMessage(String[] namesArray) {

        String delimiter = ", ";
        String defaultMessage = "Hello, World!";
        String greetingPrefix = "Hello, ";

        // If no arguments → default message
        if (namesArray.length == 0) {
            return defaultMessage;
        }

        // Join names using String.join()
        String joinedNames = String.join(delimiter, namesArray);

        // Final greeting
        String finalGreetingMessage = greetingPrefix + joinedNames;

        return finalGreetingMessage;
    }

    public static void main(String[] args) {

        String resultMessage = buildGreetingMessage(args);

        System.out.println(resultMessage);
    }
}