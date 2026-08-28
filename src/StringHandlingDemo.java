// Q2: Demonstrate common String operations
public class StringHandlingDemo {
    public static void main(String[] args) {
        String str = "  Hello, Java World!  ";

        System.out.println("Original: [" + str + "]");
        System.out.println("Trimmed: [" + str.trim() + "]");
        System.out.println("Uppercase: " + str.trim().toUpperCase());
        System.out.println("Lowercase: " + str.trim().toLowerCase());
        System.out.println("Length: " + str.trim().length());
        System.out.println("Contains 'Java': " + str.contains("Java"));
        System.out.println("Replace 'Java' with 'Python': " + str.trim().replace("Java", "Python"));
        System.out.println("Substring(7, 11): " + str.trim().substring(7, 11));

        // Check palindrome
        String word = "madam";
        String reversed = new StringBuilder(word).reverse().toString();
        System.out.println(word + " is palindrome: " + word.equals(reversed));

        // Split and join
        String csv = "apple,banana,cherry";
        String[] fruits = csv.split(",");
        System.out.println("Fruits count: " + fruits.length);
        for (String fruit : fruits) {
            System.out.println("- " + fruit);
        }
    }
}
