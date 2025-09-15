package exercice2;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
    	//EX1
        LogManager logger = new LogManager("application.log");

        logger.log("INFO",  "Démarrage de l’application");
        logger.log("DEBUG", "Chargement de la configuration");
        logger.log("ERROR", "Impossible de se connecter à la base");
        System.out.println("Journal écrit dans application.log");
        
        //EX2
        List<String> header = Arrays.asList("id", "nom", "score");
        List<String[]> rows = List.of(
            new String[]{"1", "Alice", "85"},
            new String[]{"2", "Bob",   "92"},
            new String[]{"3", "Carol", "78"}
        );
        CsvWriter.writeCsv("report.csv", header, rows);
        System.out.println("Fichier report.csv généré.");
        
        //EX3
        HtmlGenerator.writeHtml(
                "index.html",
                "Ma première page",
                "Bienvenue sur ma page générée par PrintWriter !"
            );
            System.out.println("Fichier index.html généré.");
        }
    
    }
    
