
class StringDemo {
    public static void main(String[] args) {

        String str = "Hello Java Programming";

        // String operations
        System.out.println("Original String: " + str);

        System.out.println("Length: " + str.length());

        System.out.println("Uppercase: " + str.toUpperCase());

        System.out.println("Lowercase: " + str.toLowerCase());

        System.out.println("Character at index 2: " + str.charAt(2));

        System.out.println("Substring: " + str.substring(6));

        System.out.println("Replace: " + str.replace("Java", "Python"));

        System.out.println("Contains Java: " + str.contains("Java"));

        // Boxing
        int a = 10;
        Integer obj = Integer.valueOf(a);

        System.out.println("Boxing: " + obj);

        // Unboxing
        Integer x = 20;
        int b = x.intValue();

        System.out.println("Unboxing: " + b);
    }
}
