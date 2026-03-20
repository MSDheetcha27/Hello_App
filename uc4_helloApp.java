public class uc4_helloApp {

    public static void main(String[] args) {

        String[] names = args.length > 0 ? args : new String[]{"World"};

        for (String name : names) {
            System.out.println("Hello " + name);
        }
    }
}