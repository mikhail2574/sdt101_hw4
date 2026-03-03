package com.example.sdt101_hw4.package_2;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import com.example.sdt101_hw4.bonus.Chat;
import com.example.sdt101_hw4.bonus.ChatStore;
import com.example.sdt101_hw4.bonus.User;
import com.example.sdt101_hw4.bonus.UserStore;

import java.nio.file.Path;
import java.util.ArrayList;

public class MessengerApp extends Application {

    private final ObservableList<BaseMessage> messages = FXCollections.observableArrayList();

    private static final Path USERS_FILE = Path.of("data/users.txt");
    private static final Path CHAT_FILE = Path.of("data/chat_ui.txt");

    @Override
    public void start(Stage stage) {
        ListView<BaseMessage> list = new ListView<>(messages);
        list.setCellFactory(v -> new ListCell<>() {
            @Override
            protected void updateItem(BaseMessage item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.render());
            }
        });

        TextField authorField = new TextField("Alice");
        authorField.setPromptText("Author");

        TextField textField = new TextField();
        textField.setPromptText("Text message content");

        Button addText = new Button("Add Text");
        addText.setOnAction(e -> {
            String author = authorField.getText().trim();
            String text = textField.getText().trim();
            if (!author.isEmpty() && !text.isEmpty()) {
                messages.add(new TextMessage(author, text));
                textField.clear();
            }
        });

        Button addSamples = new Button("Add Samples");
        addSamples.setOnAction(e -> {
            messages.add(new TextMessage("Alice", "Hello from JavaFX UI"));
            messages.add(new ImageMessage("Bob", "https://example.com/image.png"));
            messages.add(new VoiceMessage("Alice", 8));
            messages.add(new FileMessage("Bob", "file.zip", 2048));
            messages.add(new LocationMessage("Alice", 51.3397, 12.3731));
            messages.add(new ContactMessage("Bob", "Support", "+49 111 222333"));
        });

        Button save = new Button("Save Chat");
        save.setOnAction(e -> {
            try {
                // make users set from current authors
                ArrayList<User> users = new ArrayList<>();
                users.add(new User("Alice", "+49 000", "Ms."));
                users.add(new User("Bob", "+49 111", "Mr."));
                UserStore.saveUsers(USERS_FILE, users);

                Chat chat = new Chat("UI Chat");
                for (User u : users) chat.addUser(u);
                for (BaseMessage m : messages) chat.addMessage(m);

                ChatStore.saveChat(CHAT_FILE, chat);
                showInfo("Saved", "Saved users to " + USERS_FILE + "\nSaved chat to " + CHAT_FILE);
            } catch (Exception ex) {
                showError("Save failed", ex.getMessage());
            }
        });

        Button load = new Button("Load Chat");
        load.setOnAction(e -> {
            try {
                Chat chat = ChatStore.loadChat(CHAT_FILE);
                if (chat == null) {
                    showInfo("Load", "No chat file found at " + CHAT_FILE);
                    return;
                }
                messages.clear();
                messages.addAll(chat.getMessages());
                showInfo("Loaded", "Loaded chat: " + chat.getChatName() + "\nMessages: " + chat.getMessages().size());
            } catch (Exception ex) {
                showError("Load failed", ex.getMessage());
            }
        });

        HBox controls = new HBox(10, new Label("Author:"), authorField, textField, addText, addSamples, save, load);
        controls.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setCenter(list);
        root.setBottom(controls);

        Scene scene = new Scene(root, 1050, 500);
        stage.setTitle("Messenger Demo (Inheritance/Polymorphism + I/O)");
        stage.setScene(scene);
        stage.show();
    }

    private void showInfo(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    private void showError(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}