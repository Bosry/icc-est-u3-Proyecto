import controllers.MaquinaController;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;
import java.util.TreeMap;
import models.Maquina;

public class App {
    public static void main(String[] args) throws Exception {
        MaquinaController controller = new MaquinaController();

        Maquina m1 = new Maquina("ServerA","192.168.10.5",List.of(1, 2, 3));
        Maquina m2 = new Maquina("ServerB","192.168.10.8",List.of(4, 5));
        Maquina m3 = new Maquina("ServerC","10.0.20.15",List.of(7, 8, 9));
        Maquina m4 = new Maquina("ServerD","10.0.20.18",List.of(10));
        Maquina m5 = new Maquina("ServerE","172.16.30.2",List.of(11, 12, 13, 14));

        Stack<Maquina> pila = new Stack<>();
        pila.push(m1);
        pila.push(m2);
        pila.push(m3);
        pila.push(m4);
        pila.push(m5);

        TreeMap<Integer, Queue<Maquina>> mapa = controller.agruparPorRiesgo(pila);

        System.out.println("Mapa (Riesgo - Maquinas)");
        for (Map.Entry<Integer, Queue<Maquina>> entry : mapa.entrySet()) {
            System.out.println("Riesgo " + entry.getKey() + " - " + entry.getValue());
        }

        Stack<Maquina> resultado = controller.explotarGrupo(mapa);
        System.out.println("\nPila Final");
        while (!resultado.isEmpty()) {
            System.out.println(resultado.pop());
        }
    }
}

