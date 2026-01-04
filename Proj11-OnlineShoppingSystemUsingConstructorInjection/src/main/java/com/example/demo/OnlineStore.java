package com.example.demo;

public class OnlineStore {
Order order;
BillService billService;

public OnlineStore(Order order, BillService billService) {
	super();
	this.order = order;
	this.billService = billService;
}

public void generateInvoice() {
	order.showOrderDetails();
	System.out.println("Final Bill: "+billService.calculateTotal(order));
}

}
