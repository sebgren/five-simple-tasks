package task;
import java.util.Arrays;

public class AnagramChecker {

    /**
     * Checks if two words contain the exact same letters.
     * It is case-insesitive and ignores spaces.
     * @return Boolean result if strings are anagrams or not
     */
    public Boolean is_anagram(final String str1, final String str2) {
        //Pre-process strings
        final char[] arr1 = pre_process_string(str1);
        final char[] arr2 = pre_process_string(str2);

        //return early if obviously not the same
        if(arr1.length != arr2.length){
            return false;
        }

        //sort
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        final String processedString1 = new String(arr1);
        final String processedString2 = new String(arr2);

        return processedString1.equals(processedString2);
    }

    private char[] pre_process_string(final String input) {
        return input.toLowerCase().trim().replaceAll("\\s", "").toCharArray();
    }
}
