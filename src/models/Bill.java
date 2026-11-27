package models;

import java.math.RoundingMode;
import java.text.DecimalFormat;

public class Bill {
    private int paidOrders;
    private double total;

    public Bill(int paidOrders, double total) {
        this.paidOrders = paidOrders;
        this.total = total;
    }

    @Override
    public String toString() {
        // Source - https://stackoverflow.com/a/153785
        // Posted by curtisk, modified by community. See post 'Timeline' for change history
        // Retrieved 2026-11-25, License - CC BY-SA 4.0

        DecimalFormat df = new DecimalFormat("0.00");
        df.setRoundingMode(RoundingMode.HALF_UP);

        return "Ordini pagati: " + this.paidOrders + ", totale: " + df.format(this.total);
    }
}
