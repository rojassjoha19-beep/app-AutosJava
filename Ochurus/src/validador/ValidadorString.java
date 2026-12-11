package validador;

import java.util.function.Predicate;

public class ValidadorString {

    private String valor;

    private ValidadorString(String valor) {
        this.valor = valor;
    }

    public static ValidadorString from(String valor) {
        return new ValidadorString(valor);
    }

    public ValidadorString validarLongitud(int minimo, int maximo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new ValidadorException("El valor no puede estar vacio");
        }
        if (valor.length() < minimo) {
            throw new ValidadorException("El valor debe tener al menos " + minimo + " caracteres");
        }
        if (valor.length() > maximo) {
            throw new ValidadorException("El valor no puede superar los " + maximo + " caracteres");
        }
        return this;
    }

    // Reutilizable para reglas puntuales (ej: modos de juego, sin espacios, formato)
    public ValidadorString validar(Predicate<String> condicion, String mensajeError) {
        if (valor == null || !condicion.test(valor)) {
            throw new ValidadorException(mensajeError);
        }
        return this;
    }

    public String obtenerValor() {
        return this.valor;
    }
}