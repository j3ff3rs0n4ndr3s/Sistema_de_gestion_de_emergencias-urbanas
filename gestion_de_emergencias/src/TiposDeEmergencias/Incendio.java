package TiposDeEmergencias;

public class Incendio implements ItiposDeEmergencias {
private String Casa;
private String Local;
private String Bosque;
@Override
public void Carro() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'Carro'");
}
@Override
public void Moto() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'Moto'");
}
@Override
public void Camion() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'Camion'");
}
@Override
public void Bicicleta() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'Bicicleta'");
}
public Incendio(String casa, String local, String bosque) {
    Casa = casa;
    Local = local;
    Bosque = bosque;
}
public String getCasa() {
    return Casa;
}
public void setCasa(String casa) {
    Casa = casa;
}
public String getLocal() {
    return Local;
}
public void setLocal(String local) {
    Local = local;
}
public String getBosque() {
    return Bosque;
}
public void setBosque(String bosque) {
    Bosque = bosque;
}

}
