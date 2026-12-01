public class Food extends MenuItem{
	private String portionSize;
	private String spiceLevel;
	//default constructor
	public Food(){
		super();
		portionSize="";
		spiceLevel="";
	}
	//normal constructor
	public Food(String itemId,String itemName,double price,int stock,String portionSize,String spiceLevel){
		super(itemId,itemName,price,stock);
		this.portionSize=portionSize;
		this.spiceLevel=spiceLevel;
	}
	//setter
	public void setPortionSize(String portionSize){
		this.portionSize=portionSize;
	}
	public void setSpiceLevel(String spiceLevel){
		this.spiceLevel=spiceLevel;
	}
	//getter
	public String getPortionSize(){
		return portionSize;
	}
	public String getSpiceLevel(){
		return spiceLevel;
	}
	//manipulation
	public double calcPrice(){
		double foodPrice=0;
		if(portionSize.equalsIgnoreCase("s")){
			foodPrice=getPrice();
		}else if(portionSize.equalsIgnoreCase("m")){
			foodPrice=getPrice()+1.20;
		}else if(portionSize.equalsIgnoreCase("l")){
			foodPrice=getPrice()+2.20;
		}
		return foodPrice;
	}
	//printer
	
	public String toString(){
		return super.toString()+"\nPortion Size:"+portionSize+"\nSpice Level:"+spiceLevel;
	}
}