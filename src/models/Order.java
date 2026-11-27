package models;

public class Order {
    private Long id;
    private Double value;
    private OrderStatusEnum status;

    public Order(Long id, Double value, OrderStatusEnum status) {
        this.id = id;
        this.value = value;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Double getValue() {
        return value;
    }

    public OrderStatusEnum getStatus() {
        return status;
    }
}
