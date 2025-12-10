package com.akash.lld.vendingmachine.states;

import com.akash.lld.vendingmachine.VendingMachine;
import com.akash.lld.vendingmachine.models.Coin;
import com.akash.lld.vendingmachine.models.Note;
import com.akash.lld.vendingmachine.models.Product;

public class ReadyState implements VendingMachineState {

    private final VendingMachine vendingMachine;

    public ReadyState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void selectProduct(Product product) {
        System.out.println("Product already selected. Please make payment.");
    }

    @Override
    public void insertCoin(Coin coin) {
        vendingMachine.addCoin(coin);
        System.out.println("Coin inserted: " + coin);
        checkPaymentStatus();
    }

    @Override
    public void insertNote(Note note) {
        vendingMachine.addNote(note);
        System.out.println("Note inserted: " + note);
        checkPaymentStatus();
    }

    @Override
    public void dispenseProduct() {
        System.out.println("Please make payment first.");
    }

    @Override
    public void returnChange() {
        System.out.println("Please make payment first.");
    }

    private void checkPaymentStatus() {
        if(vendingMachine.getSelectedProduct().getPrice() <= vendingMachine.getTotalPayment()){
            vendingMachine.setState(vendingMachine.getDispenseState());
        }
    }
}
