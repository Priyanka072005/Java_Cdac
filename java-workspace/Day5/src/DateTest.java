
public class DateTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date dt = new Date(8, 7, 2005);
		
		System.out.print("Original Date : ");
		dt.displayDate();
		
		dt.setDay(10);
		dt.setMonth(7);
		dt.setYear(2025);
		
		System.out.print("\nUpdated date : ");
		dt.displayDate();
		
		System.out.println("\nMonth : "+ dt.getMonth());
		System.out.println("Day : "+ dt.getDay());
		System.out.println("Year : "+ dt.getYear());
	}

}
