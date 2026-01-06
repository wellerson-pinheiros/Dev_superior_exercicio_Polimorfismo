package entities;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class UserProduct extends Product {
    static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private LocalDate manufactureDate;

    public UserProduct() {}

    public UserProduct(String name, Double price, LocalDate manufactureDate) {
        super(name, price);
        this.manufactureDate = manufactureDate;
    }

    public LocalDate getManufactureDate() {
        return manufactureDate;
    }

    public void setManufactureDate(LocalDate manufactureDate) {
        this.manufactureDate = manufactureDate;
    }

    @Override
     final public String priceTag(){
        return getName() + " (used) $ " + getPrice() + " manufacture date: " +  dtf.format(getManufactureDate());
    }
}
