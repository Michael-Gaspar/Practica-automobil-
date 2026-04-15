package ec.edu.espoch.practicaprogramautomovil;

public class PracticaProgramAutomovil {

    public static void main(String[] args) {
    

        Automovile auto = new Automovile();

        auto.setBrand("Toyota");
        auto.setModel(2022);
        auto.setEngine(2.0f);
        auto.setFuelTytpe(FuelType.GASOLINE);
        auto.setCarType(CarType.SUV);
        auto.setNumberOfDoors(4);
        auto.setSeatingCapacity(5);
        auto.setMaximunSpeed(180.0f);
        auto.setColor(Color.RED);
        auto.setCurrentSpeed(0);
        auto.mostrarInformacion();

        auto.setCurrentSpeed(100);
        System.out.println("Velocidad inicial: " + auto.getCurrentSpeed());

        auto.accelerate(20);
        auto.decelerate(50);

        auto.brake();
        System.out.println("Velocidad final: " + auto.getCurrentSpeed());

        float tiempo = auto.calculateArrivalTime(150);
        System.out.println("Tiempo estimado: " + tiempo);
    }
}
