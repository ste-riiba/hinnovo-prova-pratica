package main;

import models.Bill;
import models.Order;
import models.OrderStatusEnum;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // totale 25.30, conteggio 4
        List<Order> orders1 = List.of(
                new Order(1L, 19.99, OrderStatusEnum.COMPLETED),
                new Order(2L, 5.01, OrderStatusEnum.COMPLETED),
                new Order(3L, 100.00, OrderStatusEnum.CANCELLED),
                new Order(4L, 0.10, OrderStatusEnum.COMPLETED),
                new Order(5L, 42.50, OrderStatusEnum.PENDING),
                new Order(6L, 0.20, OrderStatusEnum.COMPLETED)
        );

        // totale 19.99, conteggio 2
        List<Order> orders2 = Arrays.asList(
                new Order(1L, 10.50, OrderStatusEnum.COMPLETED),
                null,
                new Order(3L, null, OrderStatusEnum.COMPLETED),
                new Order(4L, -5.00, OrderStatusEnum.COMPLETED),
                new Order(5L, 0.00, OrderStatusEnum.COMPLETED),
                new Order(6L, 20.00, null),
                new Order(7L, 9.49, OrderStatusEnum.COMPLETED),
                new Order(8L, 30.00, OrderStatusEnum.CANCELLED)
        );


        System.out.println(calcTotalOrderValue(orders1));
        System.out.println(calcTotalOrderValue(orders2));
    }

    /**
     * Calcola il totale degli ordini pagati con stato COMPLETED.
     * Ignora gli ordini con value inferiore a 0 e gli ordini null
     *
     * @param orders una lista contenente degli ordini
     * @return un oggetto Bill che con 2 parametri (il numero di ordini pagati e il totale).
     * Se la lista è vuota o null restituisce (0, 0)
     */
    public static Bill calcTotalOrderValue(List<Order> orders) {
        double ris = 0;
        int paidOrders = 0;

        if (orders == null || orders.isEmpty()) {
            return new Bill(0, 0);
        }

        for (Order order : orders) {
            if (order == null || order.getValue() == null || order.getStatus() != OrderStatusEnum.COMPLETED || order.getValue() <= 0) {
                continue;
            }

            paidOrders++;
            ris += order.getValue();
        }

        return new Bill(paidOrders, ris);
    }
}
