public class StringMethodsExample {
    public static void main(String[] args) {
        String str1 = "JavaProgramming";
        String str2 = "javaprogramming";

        // 1. length()
        System.out.println("Length of str1: " + str1.length());

        // 2. charAt(index)
        System.out.println("Character at index 4: " + str1.charAt(4)); // Should print 'P'

        // 3. substring(start, end)
        System.out.println("Substring from 4 to 11: " + str1.substring(4, 11)); // "Program"

        // 4. equals()
        System.out.println("str1 equals str2: " + str1.equals(str2)); // false (case-sensitive)

        // 5. compareTo()
        System.out.println("str1 compareTo str2: " + str1.compareTo(str2)); // Returns non-zero

        // 6. toLowerCase() and toUpperCase()
        System.out.println("str1 in lower case: " + str1.toLowerCase());
        System.out.println("str2 in upper case: " + str2.toUpperCase());

        // 7. replace()
        System.out.println("Replace 'a' with '@' in str1: " + str1.replace('a', '@'));

        // 8. concat()
        String result = str1.concat(" is fun!");
        System.out.println("After concatenation: " + result);
    }
}
