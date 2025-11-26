package edu.supmti.hadoop;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.fs.FSDataInputStream;
import org.apache.hadoop.fs.FSDataOutputStream;
import org.apache.hadoop.fs.FileStatus;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== TP Lab1: Programmation API HDFS ===");
        
        try {
            // 1. Configuration HDFS
            Configuration conf = new Configuration();
            conf.set("fs.defaultFS", "hdfs://hadoop-master:9000");
            
            // 2. Connexion à HDFS
            FileSystem fs = FileSystem.get(conf);
            System.out.println("✅ Connecté à HDFS");
            
            // 3. Créer un répertoire de travail
            Path workingDir = new Path("/lab1");
            if (!fs.exists(workingDir)) {
                fs.mkdirs(workingDir);
                System.out.println("✅ Répertoire créé: /lab1");
            }
            
            // 4. Écrire un fichier de test dans HDFS
            Path testFile = new Path("/lab1/test_api.txt");
            String content = "Bonjour API HDFS!\n" +
                           "Ceci est un test d'écriture avec l'API Java.\n" +
                           "TP Lab1 - Programmation HDFS\n";
            
            try (FSDataOutputStream out = fs.create(testFile)) {
                out.writeBytes(content);
                System.out.println("✅ Fichier écrit dans HDFS: /lab1/test_api.txt");
            }
            
            // 5. Lire et afficher le fichier
            System.out.println("\n=== CONTENU DU FICHIER ===");
            try (FSDataInputStream in = fs.open(testFile);
                 BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {
                
                String line;
                int lineNumber = 1;
                while ((line = reader.readLine()) != null) {
                    System.out.println(lineNumber + ": " + line);
                    lineNumber++;
                }
            }
            
            // 6. Informations sur le fichier
            System.out.println("\n=== INFORMATIONS ===");
            FileStatus fileStatus = fs.getFileStatus(testFile);  // Remplacé var
            System.out.println("Taille du fichier: " + fileStatus.getLen() + " bytes");
            System.out.println("Propriétaire: " + fileStatus.getOwner());
            System.out.println("Permissions: " + fileStatus.getPermission());
            
            // 7. Lister le répertoire
            System.out.println("\n=== CONTENU DU RÉPERTOIRE /lab1 ===");
            FileStatus[] files = fs.listStatus(workingDir);  // Remplacé var
            for (FileStatus file : files) {  // Remplacé var
                System.out.println("📄 " + file.getPath().getName() + 
                                 " (" + file.getLen() + " bytes)");
            }
            
            // 8. Fermer la connexion
            fs.close();
            System.out.println("\n✅ TP Lab1 terminé avec succès!");
            
        } catch (Exception e) {
            System.err.println("❌ Erreur: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Méthode bonus pour copier un fichier local vers HDFS
    public static void copyLocalToHDFS(FileSystem fs, String localPath, String hdfsPath) throws IOException {
        Path local = new Path(localPath);
        Path hdfs = new Path(hdfsPath);
        fs.copyFromLocalFile(false, true, local, hdfs);
        System.out.println("✅ Fichier copié: " + localPath + " → " + hdfsPath);
    }
}