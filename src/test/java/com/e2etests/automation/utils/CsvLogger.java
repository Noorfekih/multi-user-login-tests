package com.e2etests.automation.utils;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class CsvLogger {

    private BufferedWriter writer;

    public CsvLogger(String filePath) throws IOException {
        writer = new BufferedWriter(new FileWriter(filePath, true)); 
        // Si le fichier est vide → écrire l'entête
        if (new java.io.File(filePath).length() == 0) {
            writer.write("row,email,status");
            writer.newLine();
        }
    }

    public void logResult(int row, String email, String status) throws IOException {
        writer.write(row + "," + email + "," + status);
        writer.newLine();
        writer.flush(); // écrit directement sur disque
    }

    public void close() throws IOException {
        if (writer != null) writer.close();
    }
}
