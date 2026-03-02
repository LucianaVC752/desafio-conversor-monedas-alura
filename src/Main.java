import com.google.gson.JsonArray;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Conversor> historial = new ArrayList<>();
        Scanner lectura = new Scanner(System.in);
        ConsultaConversor consulta = new ConsultaConversor();
        JsonArray monedas = consulta.traerMonedas();
        System.out.println("************************************************************");
        System.out.println("Algunas monedas que manejamos:");


        for (int i = 0; i < 10 && i < monedas.size(); i++) {
            JsonArray moneda = monedas.get(i).getAsJsonArray();
            System.out.println(
                    moneda.get(0).getAsString() + " - " +
                            moneda.get(1).getAsString()
            );
        }
        System.out.println("************************************************************");
        try{
            while (true) {
                System.out.println("Escriba la moneda Base (Escriba 1 para salir)");
                String base = lectura.nextLine();
                if(base.equals("1")){
                    break;
                }
                System.out.println("Escriba la moneda de Origen");
                String origen = lectura.nextLine();
                System.out.println("Escriba el monto a convertir");
                double monto = Double.valueOf(lectura.nextLine());

                Conversor conversor = consulta.buscaConvertir(base, origen, monto);

                System.out.println("La cantidad de " + monto + base + " equivale a " + conversor.conversion_result() + origen);
                historial.add(conversor);
            }
            GeneradorDeArchivo generador = new GeneradorDeArchivo();
            generador.guardarJson(historial);
            System.out.println("El programa se ha cerrado");
        } catch (RuntimeException e){
            System.out.println(e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }

    }
}