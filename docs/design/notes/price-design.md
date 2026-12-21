Priceクラスの設計が完了しましたのでレビューをお願いいたします。

## フィールド設計

| フィールド名 | 型 | 修飾子 | 初期値 |
|---|---|---|---|
| price | long | private final | コンストラクタで初期化 |
| MIN_PRICE | long | private static final | 1 |
| MAX_PRICE | long | private static final | 9_999_999 |

### 設計理由

- long
    - 最大金額の明細が3件存在するとint型の上限を超えるため
    - 金額計算におけるデータ型の統一を図るため
- private：外部からの直接アクセスを防止する。
- final：初期化後の再代入を防止する。
- static final：全インスタンスで共通する業務上の制限値を管理する。


## コンストラクタ・メソッド設計

| メソッド名 | アクセス修飾子 | 引数 | 戻り値 | 責務 |
|---|---|---|---|---|
| Price | public | long price | ― | 初期化・妥当性検証 |
| multiply | public | Quantity quantity | long | 数量との乗算 |
| equals | public | Object obj | boolean | 等価性判定 |
| hashCode | public | なし | int | ハッシュ値生成 |

## 検討したコード

```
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

    // Todo:パッケージ構成時にパッケージプライベートを適用するか再検討する
    public long multiply(Quantity quantity) {
        return quantity.multiply(this.price);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Price)) {
            return false;
        }

        Price other = (Price) obj;
        
        // 金額が一致することを確認する
        return this.price == other.price;
    }

    @Override
    public int hashCode() {

        // 学習メモ
        // 当初の設計ではInteger.hashCode(int) に long の単価を渡していた
        // 引数intにlong型の値を渡すとlong→intへの暗黙的な変換はできないのでコンパイルエラーが発生する
        // 引数にlongを定義できるLong.hashCodeへの置き換えを実施
        return Long.hashCode(this.price);
    }
}

```