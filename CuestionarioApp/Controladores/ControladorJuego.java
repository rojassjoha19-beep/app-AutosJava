package Controladores;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import contenedores.ContenedorHistorial;
import contenedores.ContenedorPreguntas;
import Servicios.ServiceLocator;
import Parser.Mensaje;
import Sesiones.Contexto;

import Modelos.Pregunta;

public class ControladorJuego extends Controlador {

    private ContenedorPreguntas contenedor;
    private ContenedorHistorial historial;

    public ControladorJuego(ServiceLocator sl) {
        super(sl);
        this.contenedor = (ContenedorPreguntas) getServiceLocator().obtener("preguntas", new ContenedorPreguntas());
        this.historial = (ContenedorHistorial) getServiceLocator().obtener("historial", new ContenedorHistorial());
    }

    @Override
    public String ProcesarMensaje(Mensaje mensajee, Contexto contextoSesion) {
        String[] parametros = mensajee.getParametros();
        List<Pregunta> listaPreguntas = (List<Pregunta>) contextoSesion.getAtributo("listaPreguntas");
        int indicePregunta = (int) contextoSesion.getAtributo("indicePregunta");
        int puntaje = (int) contextoSesion.getAtributo("puntaje");
        Pregunta preguntaActual = (Pregunta) contextoSesion.getAtributo("preguntaActual");
        List<String> opciones = (List<String>) contextoSesion.getAtributo("opciones");

        switch (mensajee.getAccion()) {
            case
    


 //ase"ranking":{
             // //AVISAR SI NO HAY RESPUESTAS PARA RANKING
               //eturn contenedor.rankingCincoMejores();
         // }
            case"jugar":
            {
               List<Pregunta> seleccion = contenedor.obtenerUnaPorCategoria();
               if(seleccion.isEmpty()){
                   return "No hay preguntas disponibles para jugar";
               }

               contextoSesion.setAtributo("listaPreguntas", seleccion );
               contextoSesion.setAtributo("indicePregunta", 0);
               contextoSesion.setAtributo("puntaje", 0);
            
           
           // devolver la primera pregunta de la lista CON SUS OPCIONES

               Pregunta pregunta1 = seleccion.get(0);

               List<String> opciones = new ArrayList<>();
                 opciones.add(pregunta1.getRespuestaCorrecta());

               for(String incorrecta : pregunta1.getRespuestasIncorrectas()) {
                   opciones.add(incorrecta);
                }
           // se mezclan y van al contexto 
    
           Collections.shuffle(opciones);//barajar las opciones de respuesta

           contextoSesion.setAtributo("opciones", opciones);

           contextoSesion.setAtributo("preguntaActual", pregunta1);
           
           StringBuilder sb = new StringBuilder();
              sb.append("Pregunta: ")
              .append(pregunta1.getEnunciado())
              .append("\n");

              for (int i = 0; i < opciones.size(); i++)
                { 
                  sb.append(i + 1)
                  .append("+)")
                  .append(opciones.get(i))
                  .append("\n");

                 }
           return sb.toString();
           
           
           //
           
            }case "responder":{
                if(preguntaActual == null || opciones == null || listaPreguntas == null){
                    return "No hay una pregunta activa para responder";
                }
            
                if(indicePregunta >= listaPreguntas.size()){
                    return "No hay más preguntas para responder";
                }

                Pregunta preguntaActual = (Pregunta) contextoSesion.getAtributo("preguntaActual");
                 List<String> opciones = (List<String>) contextoSesion.getAtributo("opciones");
                int indicePregunta = (int) contextoSesion.getAtributo("indicePregunta");
                int puntaje = (int) contextoSesion.getAtributo("puntaje");
                List<Pregunta> listaPreguntas = (List<Pregunta>) contextoSesion.getAtributo("listaPreguntas");

                int respuestaSeleccionada = Integer.parseInt(parametros[0].split("=")[1]) - 1;

                if (respuestaSeleccionada < 0 || respuestaSeleccionada >= opciones.size()) {
                    return "Respuesta inválida";
                }

                String respuestaElegida = opciones.get(respuestaSeleccionada);
                boolean esCorrecta = preguntaActual.esCorrecta(respuestaElegida);

                if (esCorrecta) {
                    puntaje++;
                    preguntaActual.registrarRespuesta(true);
                } else {
                    preguntaActual.registrarRespuesta(false);
                }

                indicePregunta++;

                if (indicePregunta < listaPreguntas.size()) {
                    Pregunta siguientePregunta = listaPreguntas.get(indicePregunta);

                    List<String> nuevasOpciones = new ArrayList<>();
                    nuevasOpciones.add(siguientePregunta.getRespuestaCorrecta());
                    for (String incorrecta : siguientePregunta.getRespuestasIncorrectas()) {
                        nuevasOpciones.add(incorrecta);
                    }
                    Collections.shuffle(nuevasOpciones);

                    contextoSesion.setAtributo("opciones", nuevasOpciones);
                    contextoSesion.setAtributo("preguntaActual", siguientePregunta);
                    contextoSesion.setAtributo("indicePregunta", indicePregunta);
                    contextoSesion.setAtributo("puntaje", puntaje);

                    StringBuilder sb = new StringBuilder();
                    sb.append("Pregunta: ")
                      .append(siguientePregunta.getEnunciado())
                      .append("\n");

                    for (int i = 0; i < nuevasOpciones.size(); i++) {
                        sb.append(i + 1)
                          .append("+)")
                          .append(nuevasOpciones.get(i))
                          .append("\n");
                    }
                    return sb.toString();
                } else {
                    return "Juego terminado. Puntaje final: " + puntaje + "/" + listaPreguntas.size();
                }

 
                  

}
