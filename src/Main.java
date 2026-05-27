import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Crear una List<String> con seis nombres de ciudades
        List<String> ciudades = new ArrayList<>();
        ciudades.add("Madrid");
        ciudades.add("Barcelona");
        ciudades.add("Valencia");
        ciudades.add("Sevilla");
        ciudades.add("Bilbao");
        ciudades.add("Málaga");

        // Imprimir la lista completa
        System.out.println("=== LISTA DE CIUDADES ===");
        System.out.println("Lista completa: " + ciudades);

        // Imprimir el tamaño
        System.out.println("\n=== TAMAÑO DE LA LISTA ===");
        System.out.println("Tamaño de la lista: " + ciudades.size());

        // Verificar si contiene una ciudad específica
        System.out.println("\n=== VERIFICACIÓN DE CIUDAD ESPECÍFICA ===");
        String ciudadBuscada = "Barcelona";
        System.out.println("¿Contiene '" + ciudadBuscada + "'? " + ciudades.contains(ciudadBuscada));

        String ciudadNoExiste = "Pamplona";
        System.out.println("¿Contiene '" + ciudadNoExiste + "'? " + ciudades.contains(ciudadNoExiste));

        // Crear un Set<String> a partir de la lista
        System.out.println("\n=== CONVERSIÓN A SET ===");
        Set<String> ciudadesSet = new HashSet<>(ciudades);
        System.out.println("Set de ciudades: " + ciudadesSet);

        // Comparar los tamaños de ambos
        System.out.println("\n=== COMPARACIÓN DE TAMAÑOS ===");
        System.out.println("Tamaño de List: " + ciudades.size());
        System.out.println("Tamaño de Set: " + ciudadesSet.size());
        System.out.println("Diferencia: " + (ciudades.size() - ciudadesSet.size()) + " elemento(s) duplicado(s)");

        // Información adicional sobre las colecciones
        System.out.println("\n=== INFORMACIÓN ADICIONAL ===");
        System.out.println("Tipo de List: " + ciudades.getClass().getSimpleName());
        System.out.println("Tipo de Set: " + ciudadesSet.getClass().getSimpleName());
        System.out.println("\nCaracterísticas:");
        System.out.println("- List: Mantiene el orden, permite duplicados");
        System.out.println("- Set: No mantiene orden (en HashSet), no permite duplicados");
    }
}
