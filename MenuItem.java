//superclass
public abstract class MenuItem{
	//attributes
	private String itemId;
	private String itemName;
	private double price;
	private int stock;
	
	
	//default constructor
	public MenuItem(){
		itemId="";
		itemName="";
		price=0.0;
		stock=0;
	
	}
	//normal constructor
	public MenuItem(String itemId,String itemName,double price,int stock){
		this.itemId=itemId;
		this.itemName=itemName;
		this.price=price;
		this.stock=stock;
		
	}
	//setter
	public void setItemId(String itemId){
		this.itemId=itemId;
	}
	public void setItemName(String itemName){
		this.itemName=itemName;
	}
	public void setPrice(double price){
		this.price=price;
	}
	public void setStock(int stock){
		this.stock=stock;
	}

	//getter
	public String getItemId(){
		return itemId;
	}
	public String getItemName(){
		return itemName;
	}
	public double getPrice(){
		return price;
	}
	public int getStock(){
		return stock;
	}

	//abstract method
	public abstract double calcPrice();
	//printer

	public String toString(){
		return"\nItem Id:"+itemId+"\nItem Name:"+itemName+"\nPrice:"+price+"\nStock:"
			+stock;
	}
}