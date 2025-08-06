package configuracion;

public class configuracionInicial {

private static configuracionInicial intance;
private int carroDePolicia;
private int policias;
private double combustiblePolicia;
private int carroTanquesDebomberos;
private int cuerpoDeBomberos;
private double combustibleBomberos;
private double aguaParaCarroTanque;
private int ambulancias;
private int paraMedicos;
private double combustibleAmbulancias;



public static configuracionInicial getInstance(int carroDePolicia, int policias , double combustiblePolicia ,int carroTanquesDebomberos,int cuerpoDeBomberos,double combustibleBomberos , double aguaParaCarroTanque, int Ambulancia , int paraMedicos , double combustibleAmbulancias){
 if (intance == null) {
    
    intance = new configuracionInicial(carroDePolicia, policias, combustiblePolicia, carroTanquesDebomberos, cuerpoDeBomberos,
   combustibleBomberos,aguaParaCarroTanque,Ambulancia,paraMedicos,combustibleAmbulancias );
   
 }
 return intance;
}



public configuracionInicial(int carroDePolicia, int policias, double combustiblePolicia, int carroTanquesDebomberos,
        int cuerpoDeBomberos, double combustibleBomberos, double aguaParaCarroTanque, int ambulancias, int paraMedicos,
        double combustibleAmbulancias) {
    this.carroDePolicia = carroDePolicia;
    this.policias = policias;
    this.combustiblePolicia = combustiblePolicia;
    this.carroTanquesDebomberos = carroTanquesDebomberos;
    this.cuerpoDeBomberos = cuerpoDeBomberos;
    this.combustibleBomberos = combustibleBomberos;
    this.aguaParaCarroTanque = aguaParaCarroTanque;
    this.ambulancias = ambulancias;
    this.paraMedicos = paraMedicos;
    this.combustibleAmbulancias = combustibleAmbulancias;
}



public static configuracionInicial getIntance() {
    return intance;
}



public static void setIntance(configuracionInicial intance) {
    configuracionInicial.intance = intance;
}



public int getCarroDePolicia() {
    return carroDePolicia;
}



public void setCarroDePolicia(int carroDePolicia) {
    this.carroDePolicia = carroDePolicia;
}



public int getPolicias() {
    return policias;
}



public void setPolicias(int policias) {
    this.policias = policias;
}



public double getCombustiblePolicia() {
    return combustiblePolicia;
}



public void setCombustiblePolicia(double combustiblePolicia) {
    this.combustiblePolicia = combustiblePolicia;
}



public int getCarroTanquesDebomberos() {
    return carroTanquesDebomberos;
}



public void setCarroTanquesDebomberos(int carroTanquesDebomberos) {
    this.carroTanquesDebomberos = carroTanquesDebomberos;
}



public int getCuerpoDeBomberos() {
    return cuerpoDeBomberos;
}



public void setCuerpoDeBomberos(int cuerpoDeBomberos) {
    this.cuerpoDeBomberos = cuerpoDeBomberos;
}



public double getCombustibleBomberos() {
    return combustibleBomberos;
}



public void setCombustibleBomberos(double combustibleBomberos) {
    this.combustibleBomberos = combustibleBomberos;
}



public double getAguaParaCarroTanque() {
    return aguaParaCarroTanque;
}



public void setAguaParaCarroTanque(double aguaParaCarroTanque) {
    this.aguaParaCarroTanque = aguaParaCarroTanque;
}



public int getAmbulancias() {
    return ambulancias;
}



public void setAmbulancias(int ambulancias) {
    this. ambulancias = ambulancias;
}



public int getParaMedicos() {
    return paraMedicos;
}



public void setParaMedicos(int paraMedicos) {
    this.paraMedicos = paraMedicos;
}



public double getCombustibleAmbulancias() {
    return combustibleAmbulancias;
}



public void setCombustibleAmbulancias(double combustibleAmbulancias) {
    this.combustibleAmbulancias = combustibleAmbulancias;
}



}
