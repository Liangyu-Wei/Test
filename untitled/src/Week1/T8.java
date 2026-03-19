package Week1;

class Stock {
    private String symbol;
    private String name;
    private double previousClosingPrice;
    private double currentPrice;

    public Stock(String symbol, String name) {
        this.symbol = symbol;
        this.name = name;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public void setPreviousClosingPrice(double p) {
        this.previousClosingPrice = p;
    }

    public void setCurrentPrice(double c) {
        this.currentPrice = c;
    }

    public double getChangePercent() {
        if (previousClosingPrice == 0.0) {
            throw new ArithmeticException("previousClosingPrice is 0");
        }
        return (currentPrice - previousClosingPrice) / previousClosingPrice * 100.0;
    }
}

public class T8 {
    public static void main(String[] args) {
        Stock s = new Stock("ORCL", "Oracle Corporation");
        s.setPreviousClosingPrice(34.5);
        s.setCurrentPrice(34.35);
        double changePercent = s.getChangePercent();
        System.out.printf("Stock: %s (%s)%n", s.getName(), s.getSymbol());
        System.out.printf("Previous Closing Price: %.2f%n", 34.5);
        System.out.printf("Current Price: %.2f%n", 34.35);
        System.out.printf("Price Change Percentage: %.2f%%%n", changePercent);
    }
}