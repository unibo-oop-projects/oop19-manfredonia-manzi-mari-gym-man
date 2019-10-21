package gymman.common;

import java.util.Arrays;
import java.util.Locale;

public final class SearchUtils {
    private SearchUtils() {}

    public static String lowercase(String str) {
        return str.toLowerCase(Locale.getDefault());
    }

    public static boolean containsAllWords(String haystack, String needle) {
        return Arrays.asList(needle.split(" ")).stream()
                .map(e -> haystack.contains(e))
                .reduce(true, (prev, n) -> prev = prev && n);
    }

    public static boolean containsAllWordsCaseInsensitive(String haystack, String needle) {
        return containsAllWords(lowercase(haystack), lowercase(needle));
    }
}
