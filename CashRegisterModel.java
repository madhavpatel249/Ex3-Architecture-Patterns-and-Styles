import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;

public class CashRegisterModel {

	private ArrayList<Product> myProducts;
	
	CashRegisterModel (ArrayList<Product> products) {
		myProducts=products;
	}
    
   
    public void processUPC(int code) {
		Product Validproduct = null;

		if (code == -1) {
			new Display(Validproduct);
			return;
		}
    	
	for (Product product: myProducts) {
		if (product.getUPC() == code) {
			Validproduct = product;
		}
	}

	new Display(Validproduct);
}

	public ArrayList<Product>	getProductList() {
		return this.myProducts;
	}
	
}
