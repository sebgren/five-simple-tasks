package test;
import static org.junit.Assert.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import task.AnagramChecker;

public class AnagramCheckerTest {

    @ParameterizedTest
    @MethodSource("provideStrings")
    public void is_anagram_returns_expected_result(final String str1, final String str2, final Boolean expectedResult) {
        final AnagramChecker anagramChecker = new AnagramChecker();

        assertEquals(expectedResult, anagramChecker.is_anagram(str1, str2));
    }

    private static Stream<Arguments> provideStrings() {
        return Stream.of(
            Arguments.of("allan", "allan", true),
            Arguments.of("allan", "nalla", true),
            Arguments.of("allan", "NALLA", true),
            Arguments.of("allan", "NaLlA", true),
            Arguments.of("allan", "n a l l a", true),
            Arguments.of("allan", "         a     ll  a n", true),
            Arguments.of("allan", "fel", false),
            Arguments.of("allan", "elias", false)
        );
    }
}
