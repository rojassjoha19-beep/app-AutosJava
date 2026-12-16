package Controladores;
import Modelos.Pregunta;
import java.util.List;
import Contenedores.ContenedorPreguntas;
import Servicios.ServiceLocator;
import Parser.Mensaje;
import Sesiones.Contexto;

public class ControladorPreguntas extends Controlador {

    private ContenedorPreguntas contenedor;


    public ControladorPreguntas(ServiceLocator sl) {
        super(sl);
        // ??????????????????
        this.contenedor = (ContenedorPreguntas) getServiceLocator().obtener("preguntas", new ContenedorPreguntas());
    }
    @Override
    public String ProcesarMensaje(Mensaje mensajee, Contexto contextoSesion) {
        String[] parametros = mensajee.getParametros();

        
        switch (mensajee.getAccion()) {
            case "alta":{
                if(parametros.length < 7){
                    return "Faltan parámetros para crear la pregunta";
                }
                String enunciado = parametros[0].split("=")[1];
                String respuestaCorrecta = parametros[1].split("=")[1];
                String creadaPor = contextoSesion.getNombreCliente(); // Obtener el nombre del cliente desde el contexto de sesión
                String[] respuestasIncorrectas = new String[3];
                respuestasIncorrectas[0] = parametros[2].split("=")[1];
                respuestasIncorrectas[1] = parametros[3].split("=")[1];
                respuestasIncorrectas[2] = parametros[4].split("=")[1];
                String categoria = parametros[5].split("=")[1];
                boolean dificultad = Boolean.parseBoolean(parametros[6].split("=")[1]);

                contenedor.agregarPregunta(enunciado, respuestaCorrecta, creadaPor, respuestasIncorrectas, categoria, dificultad);
                return "Pregunta creada";
            }
            case "listar":{
                List<Pregunta> preguntasL = contenedor.listarPreguntas();
                if(preguntasL.isEmpty()){
                    return "No hay preguntas en la lista";
                }

                StringBuilder sb = new StringBuilder();
                for (Pregunta p : preguntasL) {
                    sb.append("ID: ")
                    .append(p.getId())
                    .append(", Enunciado: ")
                    .append(p.getEnunciado())
                    .append(", Creada por: ")
                    .append(p.getCreadaPor())
                    .append("\n");
                }
                return sb.toString(); 
          
            }
            default:
                return "Acción no reconocida";
        }
    }
}
