package string;

public class StringMethods {

    public static void main(String[] args) {

        // 1. STRING METHODS

        System.out.println("===== STRING =====");

        String name = "davinash";

        System.out.println("Original: " + name);
        System.out.println("Length: " + name.length());
        System.out.println("Character: " + name.charAt(2));
        System.out.println("Uppercase: " + name.toUpperCase());
        System.out.println("Lowercase: " + name.toLowerCase());
        System.out.println("Substring: " + name.substring(2));
        System.out.println("Substring (2,5): " + name.substring(2, 5));
        System.out.println("Contains: " + name.contains("vin"));
        System.out.println("StartsWith: " + name.startsWith("dav"));
        System.out.println("EndsWith: " + name.endsWith("ash"));
        System.out.println("IndexOf: " + name.indexOf('a'));
        System.out.println("LastIndexOf: " + name.lastIndexOf('a'));
        System.out.println("Replace: " + name.replace('a', '@'));
        System.out.println("Equals: " + name.equals("davinash"));
        System.out.println("IgnoreCase: " + name.equalsIgnoreCase("DAVINASH"));
        System.out.println("Concat: " + name.concat(" Makineni"));
        System.out.println("IsEmpty: " + name.isEmpty());
        System.out.println("IsBlank: " + name.isBlank());
        System.out.println("Repeat: " + name.repeat(2));
        System.out.println("CompareTo: " + name.compareTo("davinash"));

        char[] arr = name.toCharArray();

        System.out.print("Characters: ");
        for (char ch : arr) {
            System.out.print(ch + " ");
        }

        System.out.println();

        String[] words = name.split("a");

        System.out.print("Split: ");
        for (String word : words) {
            System.out.print(word + " ");
        }

        System.out.println();

        // 2. STRING BUILDER METHODS

        System.out.println("===== STRING BUILDER =====");

        StringBuilder sb = new StringBuilder("davinash");

        System.out.println("Original: " + sb);

        // append()
        sb.append(" Makineni");
        System.out.println("Append: " + sb);

        // insert()
        sb.insert(0, "Hello ");
        System.out.println("Insert: " + sb);

        // replace()
        sb.replace(0, 5, "Hi");
        System.out.println("Replace: " + sb);

        // delete()
        sb.delete(0, 3);
        System.out.println("Delete: " + sb);

        // deleteCharAt()
        sb.deleteCharAt(0);
        System.out.println("DeleteCharAt: " + sb);

        // reverse()
        sb.reverse();
        System.out.println("Reverse: " + sb);

        // reverse again
        sb.reverse();

        // charAt()
        System.out.println("CharAt: " + sb.charAt(0));

        // length()
        System.out.println("Length: " + sb.length());

        // capacity()
        System.out.println("Capacity: " + sb.capacity());

        // setCharAt()
        sb.setCharAt(0, 'D');
        System.out.println("SetCharAt: " + sb);

        // substring()
        System.out.println("Substring: " + sb.substring(0, 4));

        // indexOf()
        System.out.println("IndexOf: " + sb.indexOf("ash"));

        // lastIndexOf()
        System.out.println("LastIndexOf: " + sb.lastIndexOf("a"));

        // ensureCapacity()
        sb.ensureCapacity(50);
        System.out.println("New Capacity: " + sb.capacity());

        // setLength()
        sb.setLength(5);
        System.out.println("SetLength: " + sb);

        // toString()
        String str = sb.toString();
        System.out.println("Converted String: " + str);

        // 3. STRING BUFFER METHODS

        System.out.println("===== STRING BUFFER =====");

        StringBuffer buffer = new StringBuffer("davinash");

        System.out.println("Original: " + buffer);

        buffer.append(" Virat");
        System.out.println("Append: " + buffer);

        buffer.insert(0, "Hello ");
        System.out.println("Insert: " + buffer);

        buffer.replace(0, 5, "Hi");
        System.out.println("Replace: " + buffer);

        buffer.delete(0, 3);
        System.out.println("Delete: " + buffer);

        buffer.reverse();
        System.out.println("Reverse: " + buffer);

        buffer.reverse();

        System.out.println("Length: " + buffer.length());
        System.out.println("Capacity: " + buffer.capacity());

        buffer.setCharAt(0, 'D');
        System.out.println("SetCharAt: " + buffer);

        System.out.println("Substring: " + buffer.substring(0, 4));

        buffer.ensureCapacity(50);
        System.out.println("New Capacity: " + buffer.capacity());

        String finalString = buffer.toString();
        System.out.println("Converted String: " + finalString);

    }
}
