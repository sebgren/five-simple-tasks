package test;
import static org.junit.Assert.assertTrue;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import task.EmailMasker;

public class EmailMaskerTest {

    @ParameterizedTest
    @MethodSource("provideEmails")
    public void mask_email_returns_expected_result(final String input, final String maskedInput) {
        final EmailMasker emailMasker = new EmailMasker();
        System.out.println(emailMasker.mask_email(input));
        assertTrue(maskedInput.equals(emailMasker.mask_email(input)));
    }

    private static Stream<Arguments> provideEmails() {
        return Stream.of(
            Arguments.of("asdf@gmail.com", "a***@gmail.com"),
            Arguments.of("asdfasdf@gmail.com", "a***@gmail.com"),
            Arguments.of("asd.f.asdf@gmail.com", "a***@gmail.com"),
            Arguments.of("a@gmail.com", "a***@gmail.com"),
            Arguments.of("", "Invalid Input"),
            Arguments.of("qwerasdf.se", "Invalid Input")
        );
    }
}
