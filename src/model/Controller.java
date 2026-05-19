package model;

public class Controller {
    private Device[][] dispositivos = new Device[12][4];

  /**
   * Descripcion:Agregar dipositivo e sun metodo que va mirar si e
   */
    public boolean agregarDispositivo(int piso, String serial, double consumo, String descripcion) {


    for (int i = 0; i < dispositivos.length; i++) {
        for (int j = 0; j < dispositivos[i].length; j++) {
            if (dispositivos[i][j] != null) {                          // solo si hay algo en esa celda
                if (dispositivos[i][j].getSerial().equals(serial)) {   
                    return false;                                       
                }
            }
        }
    }

    int indicePiso = piso - 1;

    for (int columna = 0; columna < dispositivos[indicePiso].length; columna++) {
        if (dispositivos[indicePiso][columna] == null) {          // encontró espacio libre
            dispositivos[indicePiso][columna] = new Device(serial, consumo, descripcion); // crea y guarda
            return true;                                      
        }
    }
    return false;
   }
 /**
  * Descripcion: E
  */
   public boolean agregarEvento(String serial, LocalDate fecha, double duracion){
    Device dispositivo = buscarDispositivo(serial); 
    if(dispositivo != null){
        dispositivo.agregarEvento(fecha, duracion);  
        return true;
    }
    return false;
}

   public boolean actualizarConsumo(String serial, double nuevoConsumo) {

    Device dispositivo = buscarDispositivo(serial);

    if (dispositivo != null) {
        dispositivo.setConsumo(nuevoConsumo);
        return true;
    }

    return false;
}

  /**
   * Descripcion:Identificar dispositivos que requieren cambio: Se debe hacer una lista (Serial y consumo) de los dispositivos cuyo consumo nominal es superior a 0,3 KWh
   * @param String Serial
   */

   public double calcularConsumoTotal(String serial) {

 
     Device dispositivo = buscarDispositivo(serial);

    if (dispositivo != null) {
        return dispositivo.calcularConsumoTotal();
    }

    return -1;
}
   public String dispositivosParaCambio() {

  
 
    String resultado = "";

  
    for (int i = 0; i < dispositivos.length; i++) {
        for (int j = 0; j < dispositivos[i].length; j++) {


            if (dispositivos[i][j] != null && dispositivos[i][j].getConsumo() > 0.3) {
                resultado += "Serial: " + dispositivos[i][j].getSerial()
                           + " - Consumo: " + dispositivos[i][j].getConsumo()
                           + " KWh\n";  
            }
        }
    }
    return resultado;
}

}

    




