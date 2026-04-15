package ec.edu.espoch.practicaprogramautomovil;

public class Automovile {
    
    private String brand;
    private int model;
    private float engine;
    private FuelType fuelTytpe;
    private CarType carType;
    private int numberOfDoors;
    private int seatingCapacity;
    private float maximunSpeed;
    private Color color;
    private float currentSpeed;
    
    //c0nstructor vacio

    public Automovile() {
    }
    
    //constructor
    public Automovile(String brand, int model, float engine, FuelType fuelTytpe, CarType carType, int numberOfDoors, int seatingCapacity, float maximunSpeed, Color color, float currentSpeed) {
        this.brand = brand;
        this.model = model;
        this.engine = engine;
        this.fuelTytpe = fuelTytpe;
        this.carType = carType;
        this.numberOfDoors = numberOfDoors;
        this.seatingCapacity = seatingCapacity;
        this.maximunSpeed = maximunSpeed;
        this.color = color;
        this.currentSpeed = currentSpeed;
    }
    
    //SET Y GET

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        this.model = model;
    }

    public float getEngine() {
        return engine;
    }

    public void setEngine(float engine) {
        this.engine = engine;
    }

    public FuelType getFuelTytpe() {
        return fuelTytpe;
    }

    public void setFuelTytpe(FuelType fuelTytpe) {
        this.fuelTytpe = fuelTytpe;
    }

    public CarType getCarType() {
        return carType;
    }

    public void setCarType(CarType carType) {
        this.carType = carType;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    public void setSeatingCapacity(int seatingCapacity) {
        this.seatingCapacity = seatingCapacity;
    }

    public float getMaximunSpeed() {
        return maximunSpeed;
    }

    public void setMaximunSpeed(float maximunSpeed) {
        this.maximunSpeed = maximunSpeed;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public float getCurrentSpeed() {
        return currentSpeed;
    }

    public void setCurrentSpeed(float currentSpeed) {
        this.currentSpeed = currentSpeed;
    } 

}
    
        
    
        
       
        
    
        
    
        
    
        
  
    

