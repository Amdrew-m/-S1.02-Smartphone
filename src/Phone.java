public class Phone {

    //atributos de phone
    private String brand;
    private String model;

    //construcctor de phone
    public Phone(String brand, String model){
        this.brand = brand;
        this.model = model;

    }


    //metodos no static
    public void showCallNumber(String callNumber) {
        System.out.println("Llamando a: " + callNumber);
    }

    // getters para consultar modelo y marca y tener copntrol de informacion xD!!
    public String getBrand(){
        return brand;
    }

    public String getModel(){
        return model;
    }


}
