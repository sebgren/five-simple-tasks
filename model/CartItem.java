package model;

import java.math.BigDecimal;

public record CartItem(
    BigDecimal price,
    BigDecimal quantity
) { }
