/*
 You have to build a payment processing part of a console based Java application for an
online store. The payment can be done using any of the following ways: CreditCard, UPI,
and DebitCard. Analyze the requirements and implement solution using concepts of
lambda to select a strategy (any from CreditCard, UPI, and DebitCard) for payment.
Show one test scenario for each strategy. Each payment way has a method named
makePayment(double amount). Write a solution consisting of the following classes:
OnlineStore, CreditCard, UPI, and DebitCard, functional interface, and method utilizing
the functional interface.

*/

package examples.functional_programming;

import java.util.*;
import java.util.function.*;

// Functional Interface
@FunctionalInterface
interface PaymentWay
{
	void makePayment(double amount);
}

public class OnlineStore
{
	public static void main(String[] args) {
		System.out.println("Payment Processing");

		PaymentWay creditCard = amt -> System.out.printf("\nPaid %f via credit card", amt);
		PaymentWay upi = amt -> System.out.printf("\nPaid %f via upi", amt);
		PaymentWay debitCard = amt -> System.out.printf("\nPaid %f via debit Card", amt);

		processPayment(creditCard, 5000);
		processPayment(upi, 5000);
		processPayment(debitCard, 5000);

	}

	static void processPayment(PaymentWay method, double amt)
	{
		method.makePayment(amt);
	}
}