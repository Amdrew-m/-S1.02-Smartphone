public class Smartphone extends Phone implements Camera,Clock{

    public Smartphone(String brand, String model){
        super(brand,model);
    }

    @Override
    public void takePicture() {
        System.out.println("Haciendo una foto");
    }

    @Override
    public void ringAlarm(){
        System.out.println("Esta sonando una alarma");
    }
}
