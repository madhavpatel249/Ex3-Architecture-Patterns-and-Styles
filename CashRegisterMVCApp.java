import java.lang.reflect.Array;
import java.util.ArrayList;

public class CashRegisterMVCApp {

	public static void main(String[] args) {
		ArrayList<Product> products = new ArrayList<>();

		products.add(new Product(1, "Milk", 2.99));
		products.add(new Product(2, "Bread", 1.99));
		products.add(new Product(3, "Eggs", 3.49));
		products.add(new Product(4, "Cheese", 4.99));
		products.add(new Product(5, "Apple", 0.99));

		  // Assemble all the pieces of the Cash Register MVC
		  CashRegisterModel m = new CashRegisterModel(products);
		//   Display v = new Display();
		  
		  Keyboard c = new Keyboard("Keyboard",m);
		  
	}
	
}
