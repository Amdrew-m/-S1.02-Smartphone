public class Phone {

    //atributos
    private String brand;
    private String model;

    //construcctor de phone
    public Phone(String brand, String model){
        this.brand = brand;
        this.model = model;

    }


    //metodos
    public void showCallNumber(String callNumber) {
        System.out.println("Llamando a: " + callNumber);
    }

    // getters
    public String getBrand(){
        return brand;
    }

    public String getModel(){
        return model;
    }


}
