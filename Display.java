import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class Display implements PropertyChangeListener {
	
	private Product product;

	public Display (Product product) {
		this.product = product;
		if (product != null) {
			System.out.println("Product name: " + product.getName() + " price = " + product.getPrice());
		} else {
			System.out.println("Invalid UPC entered.");
		}
	
	}
	@Override
	public void propertyChange(PropertyChangeEvent evt) {
		
	}

}
