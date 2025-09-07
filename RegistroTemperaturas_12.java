
package registrotemperaturas_12;

public class RegistroTemperaturas_12 {
    
public static void main(String[] args) {
        // Definimos ciudades, días y semanas
        String[] ciudades = {"Jipijapa", "Manta"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int semanas = 2;

        // Creamos una matriz 3D: [ciudad][día][semana]
        double[][][] temperaturas = new double[ciudades.length][dias.length][semanas];

        // Llenamos la matriz con datos 
        for (int c = 0; c < ciudades.length; c++) {
            for (int d = 0; d < dias.length; d++) {
                for (int s = 0; s < semanas; s++) {
                    temperaturas[c][d][s] = 20 + Math.random() * 10; // Temperaturas entre 25 y 35
                }
            }
        }

        // Calcular y mostrar promedios por ciudad y semana
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("Ciudad: " + ciudades[c]);
            for (int s = 0; s < semanas; s++) {
                double suma = 0;
                for (int d = 0; d < dias.length; d++) {
                    suma += temperaturas[c][d][s];
                }
                double promedio = suma / dias.length;
                System.out.printf("  Semana %d - Promedio de temperatura: %.2f°C%n", s + 1, promedio);
            }
        }
    }
}


