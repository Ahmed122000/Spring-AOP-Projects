package org.example.service;

public interface InventoryService {
    public int checkStock(String sku);
    public void reserveStock(String sku, int qty) throws IllegalStateException;
}
