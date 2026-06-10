package com.textile.exception;

public class InventoryNotFoundException extends ResourceNotFoundException {
    public InventoryNotFoundException(Long id) { super("Inventory item", id); }
}
