package Parser;

public class MensajeParser {

    // Formato esperado: recurso=auto!accion=alta!patente=AA123BB/velocidad=140
    public Mensaje parse(String mensaje) {
        if (mensaje == null || mensaje.trim().isEmpty()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío.");
        }

        String[] segmentos = mensaje.trim().split("!");
        if (segmentos.length < 2) {
            throw new IllegalArgumentException(
                "Formato inválido. Use: recurso=modelo!accion=metodo!clave=valor/..."
            );
        }

        String[] parteRecurso = segmentos[0].split("=", 2);
        String[] parteAccion = segmentos[1].split("=", 2);

        if (parteRecurso.length < 2 || !parteRecurso[0].trim().equalsIgnoreCase("recurso")) {
            throw new IllegalArgumentException("Falta el segmento 'recurso=...' al inicio.");
        }
        if (parteAccion.length < 2 || !parteAccion[0].trim().equalsIgnoreCase("accion")) {
            throw new IllegalArgumentException("Falta el segmento 'accion=...' en segundo lugar.");
        }

        String recurso = parteRecurso[1].trim();
        String accion = parteAccion[1].trim();

        String[] parametros = new String[0];
        if (segmentos.length > 2 && !segmentos[2].trim().isEmpty()) {
            parametros = segmentos[2].split("/");
        }

        return new Mensaje(recurso, accion, parametros);
    }
}