package task;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import model.CartItem;

public class ShoppingCartPrice {

    /**
     * Calculate the total where items is a list of objects containing price and quantity.
     * 
     * Calculate the total sum of the items.
     * If the total exceeds 500SEK, apply a 10% discount to the entire sum.
     * Add 25% VAT to the final amount, post discount.
     * 
     * @param items
     * @return The result rounded to two decimals
     */
    public BigDecimal calculate_total(final List<CartItem> items) {
        BigDecimal total = new BigDecimal(0);

        for (CartItem item : items) {
            total = total.add(item.price().multiply(item.quantity()));
        }

        if (total.compareTo(new BigDecimal(500)) == 1) {
            total = total.multiply(new BigDecimal(0.9));
        }

        total = total.multiply(new BigDecimal(1.25));
        return total.setScale(2, RoundingMode.HALF_UP);
    }
}
