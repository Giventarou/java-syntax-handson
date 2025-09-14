package Task3;
public class TypeCastingExperiment {
    public static void main(String[] args) {
        System.out.println("=== EKSPERIMEN TYPE CASTING ===");

        // 1. Implicit Casting (Widening)
        int intValue = 100;
        long longValue = intValue; // Automatic conversion
        double doubleValue = longValue; // Automatic conversion

        System.out.println("Implicit Casting:");
        System.out.println("int: " + intValue + " -> long: " + longValue + " -> double: " + doubleValue);

        // 2. Explicit Casting (Narrowing) - Tanpa Data Loss
        double preciseValue = 123.0;
        int convertedInt = (int) preciseValue;

        System.out.println("\nExplicit Casting (no data loss):");
        System.out.println("double: " + preciseValue + " -> int: " + convertedInt);

        // 3. Explicit Casting - Dengan Data Loss
        double decimalValue = 123.789;
        int truncatedInt = (int) decimalValue;

        System.out.println("\nExplicit Casting (with data loss):");
        System.out.println("double: " + decimalValue + " -> int: " + truncatedInt);

        // 4. Overflow Example
        int largeInt = 300;
        byte overflowByte = (byte) largeInt;

        System.out.println("\nOverflow Example:");
        System.out.println("int: " + largeInt + " -> byte: " + overflowByte);

        // === Tambahan Eksperimen ===

        // Convert long ke int dengan nilai besar (data loss karena melebihi range int)
        long bigLong = 10_000_000_000L; // lebih besar dari Integer.MAX_VALUE (2,147,483,647)
        int longToInt = (int) bigLong;
        System.out.println("\nConvert long -> int:");
        System.out.println("long: " + bigLong + " -> int: " + longToInt);

        // Convert float ke int (pecahan hilang)
        float floatValue = 45.67f;
        int floatToInt = (int) floatValue;
        System.out.println("\nConvert float -> int:");
        System.out.println("float: " + floatValue + " -> int: " + floatToInt);

        // Convert double ke float (mungkin kehilangan presisi)
        double bigDouble = 123456789.123456789;
        float doubleToFloat = (float) bigDouble;
        System.out.println("\nConvert double -> float:");
        System.out.println("double: " + bigDouble + " -> float: " + doubleToFloat);
    }
}

