package com.akash.lld.vendingmachine.states;

import com.akash.lld.vendingmachine.models.Coin;
import com.akash.lld.vendingmachine.models.Note;
import com.akash.lld.vendingmachine.models.Product;

public interface VendingMachineState {
    void selectProduct(Product product);

    void insertCoin(Coin coin);

    void insertNote(Note note);

    void dispenseProduct();

    void returnChange();
}
