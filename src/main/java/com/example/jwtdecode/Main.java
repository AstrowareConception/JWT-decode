package com.example.jwtdecode;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        TextArea textArea = new TextArea();
        textArea.setPromptText("Collez ici un JWT ou tout autre texte...");
        textArea.setWrapText(true);

        Button decodeBtn = new Button("Décoder");
        Label info = new Label("Collez un token JWT (header.payload.signature) puis cliquez sur Décoder.");

        decodeBtn.setOnAction(e -> {
            String input = textArea.getText().trim();
            if (input.isEmpty()) {
                textArea.setText("Veuillez coller un token JWT d'abord.");
                return;
            }
            try {
                String result = decodeJwtToDisplay(input);
                textArea.setText(result);
            } catch (Exception ex) {
                textArea.setText("Échec du décodage. Assurez-vous de coller un JWT valide.\n\nDétails: " + ex.getMessage());
            }
        });

        HBox top = new HBox(10, info, decodeBtn);
        top.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setTop(top);
        root.setCenter(textArea);
        BorderPane.setMargin(textArea, new Insets(10));

        Scene scene = new Scene(root, 800, 500);
        stage.setTitle("Decodeur JWT (minimal)");
        stage.setScene(scene);
        stage.show();
    }

    private String decodeJwtToDisplay(String token) {
        String[] parts = token.split("\\.");
        if (parts.length < 2) {
            throw new IllegalArgumentException("Format JWT invalide: il faut au moins header.payload");
        }

        String headerJson = new String(base64UrlDecode(parts[0]), StandardCharsets.UTF_8);
        String payloadJson = new String(base64UrlDecode(parts[1]), StandardCharsets.UTF_8);

        StringBuilder sb = new StringBuilder();
        sb.append("Header:\n");
        sb.append(prettyGuess(headerJson)).append("\n\n");
        sb.append("Payload:\n");
        sb.append(prettyGuess(payloadJson));

        if (parts.length >= 3) {
            sb.append("\n\nSignature (base64url):\n").append(parts[2]);
        }
        return sb.toString();
    }

    private byte[] base64UrlDecode(String s) {
        String normalized = addBase64Padding(s.replace('-', '+').replace('_', '/'));
        return Base64.getDecoder().decode(normalized);
    }

    private String addBase64Padding(String s) {
        int mod = s.length() % 4;
        if (mod == 0) return s;
        return s + "====".substring(mod);
    }

    // Très simple "pretty" pour JSON si la chaîne ressemble à du JSON
    private String prettyGuess(String text) {
        String t = text.trim();
        if (!((t.startsWith("{") && t.endsWith("}")) || (t.startsWith("[") && t.endsWith("]")))) {
            return text; // on ne tente pas de formater si ça n'a pas l'air d'être du JSON
        }
        StringBuilder out = new StringBuilder();
        int indent = 0;
        boolean inString = false;
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (c == '"') {
                // gérer les backslashes
                boolean escaped = i > 0 && t.charAt(i - 1) == '\\';
                if (!escaped) inString = !inString;
                out.append(c);
                continue;
            }
            if (inString) {
                out.append(c);
                continue;
            }
            switch (c) {
                case '{':
                case '[':
                    out.append(c).append('\n');
                    indent++;
                    appendIndent(out, indent);
                    break;
                case '}':
                case ']':
                    out.append('\n');
                    indent = Math.max(0, indent - 1);
                    appendIndent(out, indent);
                    out.append(c);
                    break;
                case ',':
                    out.append(c).append('\n');
                    appendIndent(out, indent);
                    break;
                case ':':
                    out.append(": ");
                    break;
                default:
                    if (!Character.isWhitespace(c)) out.append(c);
                    break;
            }
        }
        return out.toString();
    }

    private void appendIndent(StringBuilder out, int indent) {
        for (int i = 0; i < indent; i++) {
            out.append("  ");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
