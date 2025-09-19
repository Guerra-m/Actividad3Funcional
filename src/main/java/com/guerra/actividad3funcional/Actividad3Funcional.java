package com.guerra.actividad3funcional;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import static java.util.stream.Collectors.averagingDouble;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.summingInt;

/**
 *
 * @author Martín_Guerra
 */
public class Actividad3Funcional {

    public static void main(String[] args) {
        List<Producto> productos = Arrays.asList(
                new Producto("Notebook", "Electrónica", 1200, 5),
                new Producto("Mouse", "Electrónica", 50, 30),
                new Producto("Teclado", "Electrónica", 150, 20),
                new Producto("Silla", "Muebles", 300, 10),
                new Producto("Escritorio", "Muebles", 250, 7),
                new Producto("Microhondas", "Hogar", 80, 15),
                new Producto("Televisor", "Electrónica", 800, 3),
                new Producto("Sillón", "Muebles", 600, 2)
        );

        System.out.println("Productos con precio mayor a  100. Descendente:");
        productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .forEach(p -> System.out.println("  " + p));

        System.out.println("Stock total por categoría:");
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(groupingBy(Producto::getCategoria, summingInt(Producto::getStock)));
        stockPorCategoria.forEach((categoria, stockTotal)
                -> System.out.println("  " + categoria + ": " + stockTotal));

        System.out.println("Productos :");
        String productosString = productos.stream()
                .map(p -> p.getNombre() + " $" + p.getPrecio())
                .collect(joining("; "));
        System.out.println("  " + productosString);

        double promedioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0);
        System.out.println("Precio promedio general: $" + promedioGeneral);

        System.out.println("Precio promedio por categoría:");
        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(groupingBy(Producto::getCategoria, averagingDouble(Producto::getPrecio)));
        promedioPorCategoria.forEach((categoria, promedio)
                -> System.out.println("  " + categoria + ": $" + promedio));
    }
}
