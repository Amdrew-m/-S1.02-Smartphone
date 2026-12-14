public class Main {
    public static void main(String[] args) {


        //primera instancia de phone
        Phone myMovil = new Phone("nokia","x20");
        System.out.println("Primer movil es de marca: "  + myMovil.getBrand() +" " + "Modelo:" + " " + myMovil.getModel());
        myMovil.showCallNumber("+34618141527");

        System.out.println("\n===================\n");
        //segunda instancia de phone
        Phone mySecondMovil = new Phone("Samsung","S24");
        System.out.println("Segundo movil es de marca: "+ mySecondMovil.getBrand() +" "+ "Modelo:"+ " "+ mySecondMovil.getModel());
        mySecondMovil.showCallNumber("+341234337");

        System.out.println("\n========Interfaces=========\n");

        //implementacion de interfaces
         Smartphone mySecondSmartphone = new Smartphone("Samsung","flip8");
        System.out.println("Mi nuevo celular "+ mySecondSmartphone.getBrand() +" " + mySecondSmartphone.getModel() + " "+ "esta: ");
        mySecondSmartphone.showCallNumber("+34567788");
         mySecondSmartphone.showClock();
         mySecondSmartphone.takePicture();


        System.out.println("======================= jugar con la interfaz================");
        //de una clase hija llamar a  una clase padre y utilizar su metodo
         Phone phone1 = mySecondSmartphone;
         phone1.showCallNumber("34456788");

         Camera camara1 = mySecondSmartphone;
         camara1.takePicture();

         Clock clock1 = mySecondSmartphone;
         clock1.showClock();


    }



}