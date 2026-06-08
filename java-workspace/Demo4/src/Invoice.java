
public class Invoice {
	private String partNumber;
	private String partDescription;
	private int quantity;
	private double pricePerItem;
	
	
	public Invoice(String partNumber,String partDescription,int quantity,double pricePerItem) {
		this.partNumber = partNumber;
		this.partDescription = partDescription;
		setQuantity(quantity);
		setPricePerItem(pricePerItem);
	}
	
	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;

	}
	public void setPartDescription(String partDescription) {
		this.partDescription = partDescription;

	}
	
	public void setQuantity(int quantity) {
		this.quantity = (quantity > 0)? quantity : 0;

	}
	
	public void setPricePerItem(double pricePerItem) {
		this.pricePerItem = (pricePerItem > 0.0)? pricePerItem : 0.0;

	}
	
	public String getPartNumber() {
		return partNumber;

	}	
	
	public String getPartDescription() {
		return partDescription;

	}
	
	public int getQuantity() {
		return quantity;

	}
	
	public double getPricePerItem() {
		return pricePerItem;

	}
	
	public double calInvoiceAmount() {
		return quantity * pricePerItem;
	}
	
	public void displayDetails() {
		System.out.println("Part Number : "+ this.partNumber);
		System.out.println("Part Description : "+ this.partDescription);
		System.out.println("Quantity : "+ this.quantity);
		System.out.println("Price per Item : "+ this.pricePerItem);
		System.out.println("amount of Part : "+ calInvoiceAmount());


	}
}
