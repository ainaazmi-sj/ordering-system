public class Order{
	private MenuItem[] menuItem;
	private int[] qtyList;
	private int count;
	
	private final int MAX_ITEMS=30;

	
	//default constructor
	public Order(){
		menuItem=null;
		qtyList=null;
		count=0;
		
	}
	//normal constructor
	public Order(MenuItem[] menuItem,int[] qtyList,int count){
		this.menuItem=menuItem;
		this.qtyList=qtyList;
		this.count=count;
		
	}
	//setter
	public void setMenuItem(MenuItem[] menuItem){
		this.menuItem=menuItem;
	}
	public void setQtyList(int[] qtyList){
		this.qtyList=qtyList;
	}
	public void setCount(int count){
		this.count=count;
	}
	//getter
	public MenuItem[] getMenuItem(){
		return menuItem;
	}
	public int[] getQtyList(){
		return qtyList;
	}
	public int getCount(){
		return count;
	}
	//manipulation
	
	public void addItem(MenuItem item, int quantity){
		//initialize array if null
		if(this.menuItem == null){
			this.menuItem= new MenuItem[MAX_ITEMS];
			this.qtyList= new int[MAX_ITEMS];
		}//check if order is full
		if(count>= MAX_ITEMS){
			System.out.println("Order is full. Cannot add more items.");
			return;//exits method
		
		}//check stock
		if(quantity>item.getStock()){
			System.out.println("Not enough stock for"+item.getItemName());
			return;
		}
		//deduct stock
		item.setStock(item.getStock()-quantity);
		//add to arrays
		this.menuItem[count]=item;
		this.qtyList[count]=quantity;
		count++;
		
	}
	public double totalAmount(){
		double total=0.0;
		for(int i=0; i<count; i++){
			total+=menuItem[i].calcPrice()*qtyList[i];
		}
		return total;
	}
	public String toString(){
		String items="";
		for(int i=0; i<count;i++){
			items+= menuItem[i].toString()+"\nQuantity:"+qtyList[i]+"\n";
		}
		return "\nItems:"+items+(String.format("\nTotal:RM%.2f%n",totalAmount()));
	}
}