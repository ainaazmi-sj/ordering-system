import java.io.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OrderApplication{
	public static void main(String[]args){
		
		//step 1: create arrays
		MenuItem[] menuList= new MenuItem[60];
		int menuCount=0;
		
		Order[] orderList = new Order [60];
		int orderCount=0;
		
		double totalSales=0.0;
		int receiptCounter=1;
		
		try{
			//Step 2: open files
			BufferedReader menuFile = new BufferedReader (new FileReader("menu.txt"));
			BufferedReader orderFile = new BufferedReader(new FileReader("orders.txt"));
			PrintWriter receiptOut= new PrintWriter (new BufferedWriter (new FileWriter("receipts.txt")));
			PrintWriter reportOut = new PrintWriter (new BufferedWriter(new FileWriter("daily_report.txt")));
			
			//header
			reportOut.println("========DAILY REPORT========");
			//Step 3: Read Data From Input File
			//load menu
			String inData =null;
			while((inData = menuFile.readLine()) != null){
				if(inData.startsWith("#")|| inData.trim().isEmpty()){
					continue;
				}
				StringTokenizer st = new StringTokenizer(inData,",");
				String id = st.nextToken();
                String name = st.nextToken();
                double price = Double.parseDouble(st.nextToken());
                int stock = Integer.parseInt(st.nextToken());
 
                
                if(id.charAt(0)=='D'){
                	menuList[menuCount]= new Drink(id,name,price,stock,"","","");
                	menuCount++;
                }else{
                	menuList[menuCount]=new Food(id,name,price,stock,"","");
                	menuCount++;
                }
                
                
                	
 	
			}
			
			Scanner scan = new Scanner(System.in);

String choice = "yes";

while (choice.equalsIgnoreCase("yes")) {

    System.out.println("Do you want to update menu price? (yes/no)");
    choice = scan.nextLine();

    if (!choice.equalsIgnoreCase("yes")) {
        break;
    }

    System.out.print("Enter Item ID to update: ");
    String updateId = scan.nextLine();

    MenuItem foundItem = null;

    for (int i = 0; i < menuCount; i++) {
        if (menuList[i].getItemId().equalsIgnoreCase(updateId)) {
            foundItem = menuList[i];
            break;
        }
    }

    if (foundItem != null) {
        System.out.println("Current price: RM " + foundItem.getPrice());
        System.out.print("Enter new price: RM ");
        double newPrice = scan.nextDouble();
        scan.nextLine(); // clear buffer

        foundItem.setPrice(newPrice);
        System.out.println("Price updated successfully!");
    } else {
        System.out.println("Item not found.");
    }

    System.out.println();
}

			//process order
			Order order = null;
			while((inData=orderFile.readLine())!=null){
				if(inData.trim().isEmpty())
					continue;
				if(inData.startsWith("#")){
					if(order != null){
						orderList[orderCount]=order;
						orderCount++;
						Receipt r = new Receipt("R" + receiptCounter, order);
						receiptCounter++;
						receiptOut.println(r);
						receiptOut.println();
						totalSales += r.calcFinalTotal();
					}
					order = new Order ();
				
					continue;
				}
				if(inData.trim().isEmpty())continue;
				
				//Tokenize each line
				StringTokenizer st= new StringTokenizer(inData,",");
			    String id = st.nextToken();
			    //find item
			    MenuItem item = null;
                for (int i = 0; i < menuCount; i++) {
                    if (menuList[i].getItemId().equalsIgnoreCase(id)) {
                        item = menuList[i];
                        break;
                    }
                }
			    if (item == null) 
                	continue;
                //Drink order
                 if (item instanceof Drink){
                String cupSize= st.nextToken();
                String temp = st.nextToken();
                String sugarLevel = st.nextToken();
                int qty = Integer.parseInt(st.nextToken());
                
                 ((Drink) item).setCupSize(cupSize);
                  ((Drink) item).setTemp(temp);
                  ((Drink) item).setSugarLevel(sugarLevel);
                  
                  order.addItem(item,qty);
                 }else if(item instanceof Food){
                 	String portionSize = st.nextToken();
                 	String spiceLevel= st.nextToken();
                 	int qty= Integer.parseInt(st.nextToken());
                 	
                 	((Food) item).setPortionSize(portionSize);
                    ((Food) item).setSpiceLevel(spiceLevel);
                    order.addItem(item,qty);
                 }
			}
    
			// Last Customer
			if(order!=null){
				orderList[orderCount]=order;
				orderCount++;
				Receipt r = new Receipt("R"+receiptCounter,order);
				receiptCounter++;
				receiptOut.println(r);
				totalSales+=r.calcFinalTotal();
					
			}
			// daily report
            reportOut.printf("Total Sales: RM %.2f%n%n", totalSales);

            reportOut.println("Remaining Stock:");
            for (int i = 0; i < menuCount; i++) {
                reportOut.println(menuList[i].getItemId() + " - " +
                        menuList[i].getItemName() +
                        " | Stock Left: " + menuList[i].getStock());
            }
            menuFile.close();
            orderFile.close();
            receiptOut.close();
            reportOut.close();
            
            System.out.println("\nFiles generated successfully:");
            System.out.println("receipts.txt");
            System.out.println("daily_report.txt");
		}catch (FileNotFoundException e) {
            System.out.println("Input file not found.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format in file.");
        } catch (IOException e) {
            System.out.println("File processing error.");
        }
	}
	
}