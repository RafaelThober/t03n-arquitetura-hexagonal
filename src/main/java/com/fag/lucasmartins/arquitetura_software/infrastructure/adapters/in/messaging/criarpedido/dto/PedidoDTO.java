package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.criarpedido.dto;

import java.time.LocalDate;
import java.util.List;

public class PedidoDTO {

    private String zipCode;
    private int customerId;
    private List<OrderItemDTO> orderItems;
    private String origin;
    private LocalDate ocurredAt;

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public List<OrderItemDTO> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemDTO> orderItems) {
        this.orderItems = orderItems;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public LocalDate getOcurredAt() {
        return ocurredAt;
    }

    public void setOcurredAt(LocalDate ocurredAt) {
        this.ocurredAt = ocurredAt;
    }
    
}
