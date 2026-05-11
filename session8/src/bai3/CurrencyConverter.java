package bai3;

class CurrencyConverter {

    private static double rate = 25000;

    public static void setRate(double r) {
        if (r > 0) {
            rate = r;
        } else {
            System.out.println("Ti gia khong hop le!");
        }
    }

    public static double getRate() {
        return rate;
    }

    public static double toUSD(int vnd) {
        return vnd / rate;
    }

    public static String formatUSD(double usd) {
        return String.format("%.2f USD", usd);
    }

    public static void main(String[] args) {

        CurrencyConverter.setRate(26000);

        int vnd = 520000;

        double usd = CurrencyConverter.toUSD(vnd);

        System.out.println("Ti gia: " + CurrencyConverter.getRate());
        System.out.println("USD: " + CurrencyConverter.formatUSD(usd));
    }
}



