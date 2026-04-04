public class Main {
    public static void main(String[] args) {
        int[] stocks = {7, 1, 5, 3, 6, 4};
        Stock stock = new Stock(stocks);
        System.out.println(stock.getMaxProfit());
    }
}

class Stock {
    private int[] stocks;

    public Stock(int[] stocks) {
        this.setStocks(stocks);
    }

    private void setStocks(int[] stocks) {
        if (stocks.length < 2){
            throw new IllegalArgumentException("Stocks must have at least 2 elements");
        }
        this.stocks = stocks;
    }

    public int getMaxProfit() {
        int lastMin = stocks[0];
        int maxProfit = 0;

        // loop
        for (int i = 1; i < stocks.length; i++) {
            int currentPrice = stocks[i];
            int currenProfit = currentPrice - lastMin;

            if (currenProfit > maxProfit) {
                maxProfit = currenProfit;
            }

            if (currentPrice < lastMin) {
                lastMin = currentPrice;
            }
        }

        return maxProfit;
    }
}