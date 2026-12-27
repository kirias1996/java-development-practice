package io.github.kirias1996.ordermanagement.value;

public final class Price {
    private static final long MIN_PRICE = 1;
    private static final long MAX_PRICE = 9_999_999;
    private final long price;

    public Price(long price) {
        if (price < MIN_PRICE || price > MAX_PRICE) {
            throw new IllegalArgumentException(
                    String.format(
                            "単価は%d円以上%d円以下の範囲で入力してください。",
                            MIN_PRICE, MAX_PRICE
                    )
            );
        }

        this.price = price;
    }

    public long multiply(Quantity quantity) {
        return quantity.multiply(this.price);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Price)) {
            return false;
        }

        Price other = (Price) obj;

        return this.price == other.price;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.price);
    }
}
