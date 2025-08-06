import enums.NivelDeGravedad;

public class Gravedad {
NivelDeGravedad nivelDeGravedad;

public Gravedad(NivelDeGravedad nivelDeGravedad) {
    this.nivelDeGravedad = nivelDeGravedad;
}

public NivelDeGravedad getNivelDeGravedad() {
    return nivelDeGravedad;
}

public void setNivelDeGravedad(NivelDeGravedad nivelDeGravedad) {
    this.nivelDeGravedad = nivelDeGravedad;
}

@Override
public String toString() {
    return "Gravedad [nivelDeGravedad=" + nivelDeGravedad + ", getNivelDeGravedad()=" + getNivelDeGravedad()
            + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
}


}
