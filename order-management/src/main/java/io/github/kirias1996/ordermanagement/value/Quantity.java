package io.github.kirias1996.ordermanagement.value;

public final class Quantity {
    private final int quantity;
    private static final int MIN_QUANTITY = 1;
    private static final int MAX_QUANTITY = 99;

    public Quantity(int quantity) {
        if (quantity < MIN_QUANTITY || quantity > MAX_QUANTITY) {
            throw new IllegalArgumentException(
                    String.format(
                            "数量は%d個以上%d個以下の範囲で入力してください。",
                            MIN_QUANTITY, MAX_QUANTITY
                    )
            );
        }
        this.quantity = quantity;
    }

    public Quantity add(Quantity other) {
        return new Quantity(this.quantity + other.quantity);
    }

    long multiply(long price) {
        return price * this.quantity;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Quantity)) {
            return false;
        }
        Quantity other = (Quantity) obj;

        return this.quantity == other.quantity;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(this.quantity);
    }

}
