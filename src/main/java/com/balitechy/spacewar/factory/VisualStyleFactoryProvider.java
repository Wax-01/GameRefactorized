package com.balitechy.spacewar.factory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;
import java.util.Scanner;

/**
 * Carga la fábrica concreta desde un archivo de configuración.
 * Permite cambiar el estilo del juego sin modificar el núcleo.
 */
public final class VisualStyleFactoryProvider {

    private static final String CONFIG_FILE = "/config.properties";
    private static final String STYLE_KEY = "visual.style";

    private VisualStyleFactoryProvider() {
        // Utility class
    }

    public static VisualStyleFactory load() {
        Properties props = new Properties();

        try (InputStream in = VisualStyleFactoryProvider.class.getResourceAsStream(CONFIG_FILE)) {
            if (in == null) {
                // Si no existe config.properties, usa sprite por defecto
                return new SpritesStyleFactory();
            }
            props.load(in);
        } catch (IOException e) {
            // Si hay error leyendo config, usa sprite por defecto
            return new SpritesStyleFactory();
        }

        String style = props.getProperty(STYLE_KEY, "sprite")
                            .trim()
                            .toLowerCase(Locale.ROOT);

        switch (style) {
            case "sprite":
            case "sprites":
            case "sprite-style":
                return new SpritesStyleFactory();

            // Estos los implementarás después:
            case "vector":
            case "vectorial":
            case "vectorial-style":
                return new VectorStyleFactory();
            
            case "colorful-vector":
            case "colorful-vectorial-style":
                return new ColorfulVectorStyleFactory();

            case "ask":
                return askUserForStyle();

            default:
                // Si la config tiene algo desconocido, cae a sprite
                return new SpritesStyleFactory();
        }
    }

    private static VisualStyleFactory askUserForStyle() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Selecciona el modo gráfico:");
        System.out.println("1. Sprite (imágenes bitmap)");
        System.out.println("2. Vectorial");
        System.out.println("3. Vectorial colorido");
        System.out.print("Ingresa el número de opción (1-3): ");
        
        int choice = 0;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Opción inválida, usando Sprite por defecto.");
            return new SpritesStyleFactory();
        }
        
        switch (choice) {
            case 1:
                return new SpritesStyleFactory();
            case 2:
                return new VectorStyleFactory();
            case 3:
                return new ColorfulVectorStyleFactory();
            default:
                System.out.println("Opción inválida, usando Sprite por defecto.");
                return new SpritesStyleFactory();
        }
    }
}
