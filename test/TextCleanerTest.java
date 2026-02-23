package test;
import static org.junit.Assert.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import task.TextCleaner;

public class TextCleanerTest {

    @ParameterizedTest
    @MethodSource("provideTexts")
    public void clean_text_returns_expected_result(final String input_text, final String expectedResult) {
        final TextCleaner textCleaner = new TextCleaner();

        assertEquals(expectedResult, textCleaner.clean_text(input_text));
    }

    private static Stream<Arguments> provideTexts() {
        return Stream.of(
            Arguments.of("1234", ""),
            Arguments.of("12a34", "a"),
            Arguments.of("  12a34", "a"),
            Arguments.of("", "")
        );
    }
}
