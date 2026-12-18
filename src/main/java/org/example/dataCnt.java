package org.example;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

@RestController
@CrossOrigin(origins = "*")
public class dataCnt {

    private final Path dataFile;

    public dataCnt(@Value("${DATA_FILE:data.txt}") String dataFile) {
        this.dataFile = Path.of(dataFile);
    }

    @PostMapping("/data")
    public String saveData(@RequestBody String data) throws IOException {
        Path parent = dataFile.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.writeString(dataFile, data + System.lineSeparator(), StandardCharsets.UTF_8,
            StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        return "Данные сохранены";
    }

    @GetMapping("/data")
    public String getData() throws IOException {
        if (!Files.exists(dataFile)) {
            return "";
        }
        return Files.readString(dataFile, StandardCharsets.UTF_8);
    }
}
