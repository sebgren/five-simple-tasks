import java.math.BigDecimal;
import java.util.List;

import model.CartItem;
import task.PasswordValidator;
import task.ShoppingCartPrice;

public class FiveSimpleTasks {

    public static void main(String[] args) {
        final PasswordValidator passwordValidator = new PasswordValidator();
        final ShoppingCartPrice cart = new ShoppingCartPrice();

        Boolean res = passwordValidator.is_strong_password("asdf!2");
        System.out.println(res.toString());
        System.out.println(cart.calculate_total(List.of(
            new CartItem(new BigDecimal(1000), new BigDecimal(2))
        )));
    }
}
