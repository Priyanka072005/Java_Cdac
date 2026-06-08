
public class InvoiceTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Invoice inv = new Invoice("Part10","screw",10,20.0);
		
		inv.displayDetails();

		//try to set invalid values
		
		inv.setQuantity(-12);
		inv.setPricePerItem(-10);
		System.out.println("After invalid values:");
		
		inv.displayDetails();

	}

}
