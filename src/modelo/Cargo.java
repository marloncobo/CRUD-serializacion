package modelo;

import java.io.Serializable;

public enum Cargo implements Serializable {
    GERENTE,
    SUPERVISOR,
    EMPLEADO,
    PRACTICANTE;

    @Override
    public String toString() {
        String lower = name().toLowerCase();
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}
