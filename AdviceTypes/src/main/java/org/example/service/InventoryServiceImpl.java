package org.example.service;

public class InventoryServiceImpl implements InventoryService{

    @Override
    public int checkStock(String sku) {
        return (int) (Math.random() * (100 -  11)) + 10;
    }

    @Override
    public void reserveStock(String sku, int qty) throws IllegalStateException {
        if(qty<100)
            throw new IllegalStateException("this is illegal quantity");

        System.out.println("The component: " + sku + " is reserved with quantity = " + qty);
    }
}
