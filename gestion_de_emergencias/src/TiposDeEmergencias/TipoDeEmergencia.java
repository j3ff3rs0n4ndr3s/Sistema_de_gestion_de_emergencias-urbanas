package TiposDeEmergencias;

public class TipoDeEmergencia {
private AccidenteVehicular accidente;
private Incendio incendio;
private Robo robo;
public TipoDeEmergencia(AccidenteVehicular accidente, Incendio incendio, Robo robo) {
    this.accidente = accidente;
    this.incendio = incendio;
    this.robo = robo;
}
public AccidenteVehicular getAccidente() {
    return accidente;
}
public void setAccidente(AccidenteVehicular accidente) {
    this.accidente = accidente;
}
public Incendio getIncendio() {
    return incendio;
}
public void setIncendio(Incendio incendio) {
    this.incendio = incendio;
}
public Robo getRobo() {
    return robo;
}
public void setRobo(Robo robo) {
    this.robo = robo;
}
@Override
public String toString() {
    return "TipoDeEmergencia [accidente=" + accidente + ", incendio=" + incendio + ", robo=" + robo + "]";
}


} 
