package test;
import static org.junit.Assert.assertEquals;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import model.CartItem;
import task.ShoppingCartPrice;

public class ShoppingCartPriceTest {

    @ParameterizedTest
    @MethodSource("provideCarts")
    public void calculate_total_returns_expected_result(final String expectedResult, final List<CartItem> items) {
        final ShoppingCartPrice shoppingCartPrice = new ShoppingCartPrice();

        assertEquals(expectedResult, shoppingCartPrice.calculate_total(items).toString());
    }

    private static Stream<Arguments> provideCarts() {
        return Stream.of(
            Arguments.of("2250.00",
                List.of(new CartItem(
                    new BigDecimal(1000),
                    new BigDecimal(2)
                ))
            ),
            Arguments.of("0.00",
                List.of(new CartItem(
                    new BigDecimal(1000),
                    new BigDecimal(0)
                ))
            ),
            Arguments.of("625.00",
                List.of(new CartItem(
                    new BigDecimal(500),
                    new BigDecimal(1)
                ))
            ),
            Arguments.of("563.63",
                List.of(new CartItem(
                    new BigDecimal(501),
                    new BigDecimal(1)
                ))
            )
        );
    }
}
