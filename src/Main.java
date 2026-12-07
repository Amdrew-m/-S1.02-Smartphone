public class Main {
    public static void main(String[] args) {


        //primera instancia
        Phone myMovil = new Phone("nokia","x20");
        System.out.println("Primer movil es de marca: "  + myMovil.getBrand() +" " + "Modelo:" + " " + myMovil.getModel());
        myMovil.showCallNumber("+34618141527");

        System.out.println("\n===================\n");
        //segunda instancia
        Phone mySecondMovil = new Phone("Samsung","S24");
        System.out.println("Segundo movil es de marca: "+ mySecondMovil.getBrand() +" "+ "Modelo:"+ " "+ mySecondMovil.getModel());
        mySecondMovil.showCallNumber("+341234337");
    }



}