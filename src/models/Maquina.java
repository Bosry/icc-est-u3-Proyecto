package models;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Maquina {
    private String nombre;
    private String ip;
    private List<Integer> codigos;

    public Maquina(String nombre, String ip, List<Integer> codigos) {
        this.nombre = nombre;
        this.ip = ip;
        this.codigos = codigos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public List<Integer> getCodigos() {
        return codigos;
    }

    public void setCodigos(List<Integer> codigos) {
        this.codigos = codigos;
    }

    public int getSubred(){
        String[] division = ip.split("\\.");
        return Integer.parseInt(division[3]);
    }

    public int getRiesgo(){
        int suma = 0;
        for (int c : codigos) {
            if(c % 3 == 0){
                suma += c;
            }
        }
        Set<Character> unicos = new HashSet<>();
        for (char ch : nombre.replace(" ", "").toCharArray()) {
            unicos.add(ch);
        }
        return suma * unicos.size();
    }
    
    @Override
    public String toString() {
        return "Maquina [nombre = " + nombre + ", ip = " + ip + "]";
    }
}
