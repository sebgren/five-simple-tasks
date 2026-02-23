package test;
import static org.junit.Assert.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import task.PasswordValidator;

public class PasswordValidatorTest {

    @ParameterizedTest
    @MethodSource("providePasswords")
    public void is_strong_password_returns_expected_result(final Boolean result, final String password) {
        final PasswordValidator passwordValidator = new PasswordValidator();
        assertEquals(result, passwordValidator.is_strong_password(password));
    }

    private static Stream<Arguments> providePasswords() {
        return Stream.of(
            Arguments.of(false, "asdf"),
            Arguments.of(false, "ASDF"),
            Arguments.of(false, "1234"),
            Arguments.of(false, "!!!!"),
            Arguments.of(false, "ASDFASDF"),
            Arguments.of(false, "asdfASDF"),
            Arguments.of(false, "aA!1"),
            Arguments.of(true, "asdfASDF1234!"),
            Arguments.of(true, "aA1!asdf")
        );
    }
}
