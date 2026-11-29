package primeiro1;

public class Product {
	
	private int id;
	private String name;
	private double price;
	private int quantity;
	
	public Product(int id, String name, double price, int quantity) {
		
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}

	public int getId() {
		return id;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}


	public boolean addStock(int amount) {
		
		if(amount <= 0) {
			return false ;
			} else{
     
		quantity += amount;
		
		return true;
		}
	}
	
	
	public boolean removeStock(int amount) {
        
		if( amount > quantity || amount <= 0){
			
			return false ;}
		else {
			quantity -= amount;
			return true;
		}
		
	}
	
}













