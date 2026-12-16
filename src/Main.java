public class Main {
    public static void main(String[] args) {


        Smartphone smartphone = new Smartphone("Samsung","flip8");
        System.out.println("Smartphone: "+ smartphone.getBrand() +" " + smartphone.getModel());

         Phone phoneReference = smartphone;
         phoneReference.call("+34456788642");
         Camera cameraReference = smartphone;
         cameraReference.takePicture();
         Clock clockReference = smartphone;
         clockReference.ringAlarm();

    }


}