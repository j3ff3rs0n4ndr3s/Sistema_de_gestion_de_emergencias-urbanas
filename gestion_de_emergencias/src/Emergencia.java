import TiposDeEmergencias.TipoDeEmergencia;


public class Emergencia {
private TipoDeEmergencia tipoDeEmergencia ;
private Ubicacion ubicacion;
private Gravedad gravedad;
private EstadoDeEmergencia estadoDeEmergencia;
public Emergencia(TipoDeEmergencia tipoDeEmergencia, Ubicacion ubicacion, Gravedad gravedad,
        EstadoDeEmergencia estadoDeEmergencia) {
    this.tipoDeEmergencia = tipoDeEmergencia;
    this.ubicacion = ubicacion;
    this.gravedad = gravedad;
    this.estadoDeEmergencia = estadoDeEmergencia;
}
public TipoDeEmergencia getTipoDeEmergencia() {
    return tipoDeEmergencia;
}
public void setTipoDeEmergencia(TipoDeEmergencia tipoDeEmergencia) {
    this.tipoDeEmergencia = tipoDeEmergencia;
}
public Ubicacion getUbicacion() {
    return ubicacion;
}
public void setUbicacion(Ubicacion ubicacion) {
    this.ubicacion = ubicacion;
}
public Gravedad getGravedad() {
    return gravedad;
}
public void setGravedad(Gravedad gravedad) {
    this.gravedad = gravedad;
}
public EstadoDeEmergencia getEstadoDeEmergencia() {
    return estadoDeEmergencia;
}
public void setEstadoDeEmergencia(EstadoDeEmergencia estadoDeEmergencia) {
    this.estadoDeEmergencia = estadoDeEmergencia;
}


}
