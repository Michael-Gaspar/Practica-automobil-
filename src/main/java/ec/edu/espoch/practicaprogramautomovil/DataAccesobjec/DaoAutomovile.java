package ec.edu.espoch.practicaprogramautomovil.DataAccesobjec;

public interface DaoAutomovile {
    
    //metodos
    public void accelerate(float Currentspeed);
    
    public void decelerate(float speed);
    
    public float calculateArrivalTime(float distance);
    
    public void mostrarInformacion();
    
}
