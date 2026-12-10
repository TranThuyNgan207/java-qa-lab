package com.qa.lab;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvMemberReader {

    public List<Member> readMembers(Path csvPath) throws IOException {
        if (!Files.exists(csvPath)) {
            throw new NoSuchFileException(csvPath.toString());
        }

        List<Member> members = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(csvPath, StandardCharsets.UTF_8)) {
            String header = reader.readLine();
            if (header == null) {
                return members;
            }

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] cols = line.split(",");
                if (cols.length < 3) {
                    continue;
                }

                int id = Integer.parseInt(cols[0].trim());
                String name = cols[1].trim();
                String email = cols[2].trim();
                members.add(new Member(id, name, email));
            }
        }

        return members;
    }
}