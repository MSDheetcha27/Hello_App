class uc6_helloApp {

    // Method to build greeting message
    public static String buildGreetingMessage(String[] namesArray) {

        String delimiter = ", ";
        String defaultMessage = "Hello, World!";
        String greetingPrefix = "Hello, ";

        // If no arguments → default message
        if (namesArray.length == 0) {
            return defaultMessage;
        }

        // Build names string using enhanced for loop
        String combinedNames = "";

        for (String nameValue : namesArray) {
            combinedNames = combinedNames + nameValue + delimiter;
        }

        // Remove trailing delimiter using substring
        int finalLength = combinedNames.length() - delimiter.length();
        String formattedNames = combinedNames.substring(0, finalLength);

        // Final greeting
        String finalGreetingMessage = greetingPrefix + formattedNames;

        return finalGreetingMessage;
    }

    public static void main(String[] args) {

        String resultMessage = buildGreetingMessage(args);

        System.out.println(resultMessage);
    }
}