package controllers;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;
import java.util.TreeMap;
import java.util.TreeSet;
import models.Maquina;

public class MaquinaController {
    public Stack<Maquina> filtrarPorSubred(List<Maquina> maquinas, int umbral){
        Stack<Maquina> pila = new Stack<>();
        for (Maquina m : maquinas) {
            if (m.getSubred() < umbral) {
                pila.push(m);
            }
        }
        return pila;
    }
    public TreeSet<Maquina> ordenarPorSubred(Stack<Maquina> pila){
        TreeSet<Maquina> ordenado = new TreeSet<>((n1, n2) -> {
            //Subred
            if (n1.getSubred() != n2.getSubred()) {
                return n1.getSubred() - n2.getSubred();
            }
            //Nombres
            return n1.getNombre().compareTo(n2.getNombre());
        }
        );
        ordenado.addAll(pila);
        return ordenado;
    }
    public TreeMap<Integer, Queue<Maquina>> agruparPorRiesgo(List<Maquina> maquinas){
        TreeMap<Integer, Queue<Maquina>> mapa = new TreeMap<>();
        for (Maquina m : maquinas) {
            int riesgo = m.getRiesgo();
            if (!mapa.containsKey(riesgo)) {
                mapa.put(riesgo, new LinkedList<>());
            }
            mapa.get(riesgo).add(m);
        }
        return mapa; 
    }
    public Stack<Maquina> explotarGrupo(TreeMap<Integer, Queue<Maquina>> mapa){
        Stack<Maquina> pila = new Stack<>();

        int maxCantidad = -1;
        int riesgoMayorGrupo = -1;
        Queue<Maquina> grupoMayor = null;

        for (Map.Entry<Integer, Queue<Maquina>> entry : mapa.entrySet()) {

            int riesgo = entry.getKey();
            Queue<Maquina> cola = entry.getValue();
            int cantidad = cola.size();

            if (cantidad > maxCantidad ||
           (cantidad == maxCantidad && riesgo > riesgoMayorGrupo)) {

            maxCantidad = cantidad;
            riesgoMayorGrupo = riesgo;
            grupoMayor = cola;
        }

        for (Maquina m : cola) {
            pila.push(m);
        }
    }

    return pila;
    }
}
