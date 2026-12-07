public class Smartphone extends Phone implements Camera,Clock{

    public Smartphone(String brand, String model){
        super(brand,model);
    }

    //METODOS-Interfaces
    @Override
    public void takePicture() {
        System.out.println("Haciendo una foto");
    }

    @Override
    public void showClock(){
        System.out.println("Mostrando la hora");
    }
}
