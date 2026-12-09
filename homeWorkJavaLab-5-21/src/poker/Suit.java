package poker;

public enum Suit {
    HEARTS("Hearts", "\u2665"),
    TILES("Tiles", "\u2666"),
    CLOVES("Cloves", "\u2663"),
    PIKES("Pikes", "\u2660");

    private String name;
    private String symbol;

    Suit(String name, String symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }
}