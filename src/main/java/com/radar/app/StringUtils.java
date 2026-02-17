package co.com.bancolombia.util;

public class StringUtils {

    public static String setFirstCharacterToUpperCase(String str) {
        char firstChar = str.charAt(0);
        if ( !Character.isLowerCase(firstChar) ) {
            return str;
        }
        char[] arrayFirstChar = new char[1];
        arrayFirstChar[0] = Character.toUpperCase(firstChar);
        String firstCharString = new String(arrayFirstChar);
        return firstCharString.concat(str.substring(1));
    }
}
