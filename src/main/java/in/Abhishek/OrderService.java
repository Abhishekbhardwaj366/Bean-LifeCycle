package in.Abhishek;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    PaymentService paymentService;

    public  OrderService(PaymentService paymentService){
        this.paymentService=paymentService;
    }

    public void  placeOrder(){
        System.out.println("Order Placed");
        paymentService.pay();
    }

}
