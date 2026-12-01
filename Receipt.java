import java.time.LocalDateTime;//for date and time
import java.time.format.DateTimeFormatter;//for a clearer format


public class Receipt{
	private String receiptNo;
	private LocalDateTime dateTime;
	private Order order;
	
	//constant
	private static final double TAX_RATE=0.06;

	
	// default constructor
	public Receipt(){
		receiptNo="";
		dateTime=LocalDateTime.now();
		order=null;
		
	}
	//normal constructor
	public Receipt(String receiptNo,Order order){
		this.receiptNo=receiptNo;
		this.order=order;
		this.dateTime=LocalDateTime.now();//time right now
	}
	//setter
	public void setReceiptNo(String receiptNo){
		this.receiptNo=receiptNo;
	}
	public void setOrder(Order order){
		this.order=order;
	}

	//getter
	public String getReceiptNo(){
		return receiptNo;
	}
	public LocalDateTime getDataTime(){
		return dateTime;
	}
	public Order getOrder(){
		return order;
	}
	//manipulation
	public double tax(){
		return order.totalAmount()*TAX_RATE;
	}
	public double calcFinalTotal(){
		return order.totalAmount()+tax();
	}
	public String toString(){
	DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
	//creating a big String that will contain all lines of the receipt.	
	String receipt = "=====================RECEIPT====================\n";
    receipt += "Receipt NO: " + receiptNo + "\n";
    receipt += "Date: " + dateTime.format(fmt) + "\n";

    // get items and quantities from the order
    MenuItem[] items = order.getMenuItem();
    int[] qtyList = order.getQtyList();
    int count = order.getCount();

    for (int i = 0; i < count; i++) {
    	receipt+="\n";
        receipt += "Item ID: " + items[i].getItemId() + "\n";
        receipt += "Item Name: " + items[i].getItemName() + "\n";
        receipt += "Price: RM" + String.format("%.2f",items[i].calcPrice()) + "\n";
        receipt += "Quantity: " + qtyList[i] + "\n";
        if (items[i] instanceof Drink){
    	Drink d = (Drink) items [i];
    	receipt += "Cup Size:" + d.getCupSize()+"\n";
    	receipt += "Temperature:"+ d.getTemp()+"\n";
    	receipt += "Sugar Level:"+d.getSugarLevel()+"\n";
    }else if (items[i] instanceof Food){
    	Food f = (Food)items [i];
    	receipt += "Portion Size:"+ f.getPortionSize()+"\n";
    	receipt +="Spicy Level:"+f.getSpiceLevel()+"\n"; 
    }
    }

    receipt+="\n";
    receipt += "Sub Total: RM" + String.format("%.2f",order.totalAmount()) + "\n";
    receipt += "Tax (6%): RM" + String.format("%.2f",tax()) + "\n";
    receipt += "TOTAL: RM" + String.format("%.2f",calcFinalTotal())+ "\n";
    receipt += "==============================================\n";

    return receipt;
	}
	
}