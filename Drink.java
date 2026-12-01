public class Drink extends MenuItem{
	private String cupSize;
	private String temp;
	private String sugarLevel;
	//default constructor
	public Drink(){
		super();
		cupSize="";
		temp="";
		sugarLevel="";
	}
	//normal constructor
	public Drink(String itemId,String itemName,double price,int stock,String cupSize,String temp,String sugarLevel){
			super(itemId,itemName,price,stock);
			this.cupSize=cupSize;
			this.temp=temp;
			this.sugarLevel=sugarLevel;
		}
	//setter
	public void setCupSize(String cupSize){
		this.cupSize=cupSize;
	}
	public void setTemp(String temp){
		this.temp=temp;
	}
	public void setSugarLevel(String sugarLevel){
		this.sugarLevel=sugarLevel;
	}
	//getter
	public String getCupSize(){
		return cupSize;
	}
	public String getTemp(){
		return temp;
	}
	public String getSugarLevel(){
		return sugarLevel;
	}
	//manipulation
	public double calcPrice(){
		double prcDrink=0;
		if(cupSize.equalsIgnoreCase("s")){
			prcDrink=getPrice();
		}else if(cupSize.equalsIgnoreCase("m")){
			prcDrink=getPrice()+1;
		}else if(cupSize.equalsIgnoreCase("l")){
			prcDrink=getPrice()+1.50;
		}
		return prcDrink;
	}
	//printer
	public String toString(){
		return super.toString()+"\nCup Size:"+cupSize+"\nDrinks Temperature:"+temp+"\nSugar Level:"+sugarLevel;
	}
}