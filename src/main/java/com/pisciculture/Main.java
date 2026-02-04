package com.pisciculture;

/**
 * Classe principale pour l'application de gestion de pisciculture.
 * Cette application est maintenant déployée comme une application web JSP/Servlet.
 * 
 * Pour démarrer l'application:
 * 1. Compilez avec: mvn clean package
 * 2. Déployez le fichier WAR généré dans un serveur d'applications (Tomcat, Jetty, etc.)
 * 3. Accédez à l'application via: http://localhost:8080/pisciculture/
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║       SYSTÈME DE GESTION DE PISCICULTURE WEB              ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        System.out.println("📋 Application web JSP/Servlet créée avec succès!");
        System.out.println("🔧 Pour démarrer:");
        System.out.println("   1. mvn clean package");
        System.out.println("   2. Déployez le fichier target/pisciculture.war dans Tomcat");
        System.out.println("   3. Accédez à: http://localhost:8080/pisciculture/");
        System.out.println("\n🌐 Fonctionnalités disponibles:");
        System.out.println("   • Distribution des plats aux poissons");
        System.out.println("   • Consultation des bénéfices et rentabilité");
        System.out.println("   • Suivi de l'évolution du poids des poissons");
    }
}
