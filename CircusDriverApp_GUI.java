/*
 * Class: CMSC203
 * Instructor: Dr. Ahmed Tarek
 * Description: JavaFX driver for Bob's Circus. It lets the user add and display animals, persons and buildings, 
 * sort and search animals, and generate tickets.
 * Due: 12/07/26
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Nebiyou Daniel
*/

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.*;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;
import java.util.InputMismatchException;
import java.util.Optional;
import java.util.List;
import java.util.ArrayList;

public class CircusDriverApp_GUI extends Application {

	private Circus circus = new Circus();
    private VBox animalListBox;
    private TextArea outputArea;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        stage.setTitle("Bob's Circus Management System");

        // ================= OUTPUT AREA =================
        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(770);

        // ================= MENU BUTTONS =================
        Button addAnimalBtn = new Button("Add Animal");
        Button addPersonBtn = new Button("Add Person");
        Button addBuildingBtn = new Button("Add Building");
        Button ticketBtn = new Button("Generate Ticket");

        Button displayAnimalsBtn = new Button("Display All Animals");
        Button displayPersonsBtn = new Button("Display All Persons");
        Button displayBuildingsBtn = new Button("Display All Buildings");

        Button sortAgeBtn = new Button("Sort Animals by Age");
        Button sortNameBtn = new Button("Sort Animals by Name");
        Button searchBtn = new Button("Search Animal by Name");

        Button exitBtn = new Button("Exit");

        FlowPane menu = new FlowPane(10, 10,
                addAnimalBtn, addPersonBtn, addBuildingBtn, ticketBtn,
                displayAnimalsBtn, displayPersonsBtn, displayBuildingsBtn,
                sortAgeBtn, sortNameBtn, searchBtn, exitBtn
        );
        menu.setAlignment(Pos.CENTER);

        VBox leftPanel = new VBox(10, menu, outputArea);
        leftPanel.setPrefWidth(520);

        // ================= ANIMAL DISPLAY =================
        animalListBox = new VBox(8);
        animalListBox.setPadding(new Insets(10));

        ScrollPane animalScrollPane = new ScrollPane(animalListBox);
        animalScrollPane.setFitToWidth(true);
        animalScrollPane.setPrefHeight(800);

        VBox animalPanel = new VBox(8, new Label("Image + Details"), animalScrollPane);
        animalPanel.setPrefHeight(850);
        animalPanel.setPadding(new Insets(10));
        animalPanel.setStyle("-fx-border-color: gray;");
        animalPanel.setPrefWidth(320);
        
        // ================= ROOT =================
        HBox root = new HBox(15, leftPanel, animalPanel);
        root.setPadding(new Insets(15));

        stage.setScene(new Scene(root, 900, 650));
        stage.show();

        // ================= ACTIONS =================
        addAnimalBtn.setOnAction(e -> handleAddAnimal());
        addPersonBtn.setOnAction(e -> handleAddPerson());
        addBuildingBtn.setOnAction(e -> handleAddBuilding());
        ticketBtn.setOnAction(e -> handleGenerateTicket());

        displayAnimalsBtn.setOnAction(e -> {
            displayAnimalsWithImages();
            outputArea.setText(captureConsole(circus::displayAllAnimals));
        });

        displayPersonsBtn.setOnAction(e -> {
            displayPersonsWithImages();
            outputArea.setText(captureConsole(circus::displayAllPersons));
        });

        displayBuildingsBtn.setOnAction(e -> {
            displayBuildingsWithImages();
            outputArea.setText(captureConsole(circus::displayAllBuildings));
        });

        sortAgeBtn.setOnAction(e -> {
            circus.sortAnimalsByAge();
            displayAnimalsWithImages();
            outputArea.setText(captureConsole(circus::displayAllAnimals));
        });
        sortNameBtn.setOnAction(e -> {
            circus.sortAnimalsByName();
            displayAnimalsWithImages();
            outputArea.setText(captureConsole(circus::displayAllAnimals));
        });
        searchBtn.setOnAction(e -> handleSearchAnimal());
        exitBtn.setOnAction(e -> stage.close());
    }

    // ==================== TICKET GENERATION ====================
    private void handleGenerateTicket() {

        animalListBox.getChildren().clear();

        StringBuilder allDetails = new StringBuilder();
        allDetails.append("Ticket Calculation Details:\n");
        allDetails.append("---------------------------\n");

        boolean moreTickets = true;

        while (moreTickets) {

            List<String> dayChoices = new ArrayList<>();
            for (DayOfWeek d : DayOfWeek.values()) {
                int pct = (int) Math.round(d.getDiscount() * 100);
                dayChoices.add(d.name().charAt(0) + d.name().substring(1).toLowerCase()
                        + " (" + pct + "% discount)");
            }

            ChoiceDialog<String> dayDialog = new ChoiceDialog<>(dayChoices.get(0), dayChoices);
            dayDialog.setHeaderText("Select Day of Week");
            Optional<String> dayOpt = dayDialog.showAndWait();
            if (dayOpt.isEmpty()) break;

            String selectedDay = dayOpt.get();
            String day = selectedDay.split(" ")[0];

            List<String> customerChoices = List.of(
                    "Child (10% discount)",
                    "Student (10% discount)",
                    "Adult",
                    "Senior (5% discount)"
            );

            ChoiceDialog<String> customerDialog = new ChoiceDialog<>(customerChoices.get(0), customerChoices);
            customerDialog.setHeaderText("Select Customer Type");
            Optional<String> customerOpt = customerDialog.showAndWait();
            if (customerOpt.isEmpty()) break;

            String customerTypeSelected = customerOpt.get();
            String customerName = customerTypeSelected.split(" ")[0];

            double customerDiscount = switch (customerTypeSelected) {
                case "Child (10% discount)", "Student (10% discount)" -> 0.10;
                case "Senior (5% discount)" -> 0.05;
                default -> 0.0;
            };

            List<String> seatChoices = List.of(
                    "Lower Level (No extra charge)",
                    "T-Level (x2 ticket price)",
                    "Upper Level (5% discount)"
            );

            ChoiceDialog<String> seatDialog = new ChoiceDialog<>(seatChoices.get(0), seatChoices);
            seatDialog.setHeaderText("Select Seat Level");
            Optional<String> seatOpt = seatDialog.showAndWait();
            if (seatOpt.isEmpty()) break;

            String seatLevel = seatOpt.get();

            double basePrice;
            int ticketCount;
            try {
                basePrice = inputDouble("Enter base price:");
                ticketCount = inputInt("Enter number of tickets:");
            } catch (InputMismatchException e) {
                showError(e.getMessage());
                break;
            }

            double singleTicketPrice = calculateTicketPrice(day, basePrice, seatLevel, customerDiscount);
            double totalPrice = singleTicketPrice * ticketCount;

            allDetails.append(String.format("%d %s $%.2f %s%n",
                    ticketCount, customerName, totalPrice,
                    getSingleTicketDetails(day, basePrice, seatLevel, customerDiscount)));

            Alert moreAlert = new Alert(Alert.AlertType.CONFIRMATION);
            moreAlert.setHeaderText("Do you want to buy more tickets?");
            moreAlert.setContentText("Click OK for Yes, Cancel for No");

            Optional<ButtonType> moreOpt = moreAlert.showAndWait();
            moreTickets = moreOpt.isPresent() && moreOpt.get() == ButtonType.OK;
        }

        allDetails.append("\nEnjoy the show!");
        outputArea.setText(allDetails.toString());
    }


    private void handleAddAnimal() {
        ChoiceDialog<String> dialog = new ChoiceDialog<>("Dog", "Dog", "Horse", "Bird", "Lion");
        dialog.setHeaderText("Select Animal Type");
        Optional<String> type = dialog.showAndWait();
        if (type.isEmpty()) return;

        try {
            String name = inputText("Enter name:");
            int age = inputInt("Enter age:");
            String species = inputText("Enter species:");
            String color = inputText("Enter color:");
            String imagePath = inputText("Enter image file path:");

            Animal animal = switch (type.get()) {
                case "Dog" -> new Dog(name, age, species, color, imagePath);
                case "Horse" -> new Horse(name, age, species, color, imagePath);
                case "Bird" -> new Bird(name, age, species, color, imagePath);
                case "Lion" -> new Lion(name, age, species, color, imagePath);
                default -> null;
            };

            if (animal != null) circus.addAnimal(animal);
        } catch (InputMismatchException e) {
            showError(e.getMessage());
        }
    }

    private void handleAddPerson() {
        ChoiceDialog<String> dialog = new ChoiceDialog<>("Clerk", "Clerk", "Acrobatic");
        dialog.setHeaderText("Select Person Type");
        Optional<String> type = dialog.showAndWait();
        if (type.isEmpty()) return;

        try {
            String name = inputText("Enter name:");
            int age = inputInt("Enter age:");
            int yearsWorked = inputInt("Enter years worked:");
            String imagePath = inputText("Enter image file path:");

            Person person;
            if (type.get().equals("Clerk")) {
                person = new Clerk(name, age, yearsWorked, imagePath);
            } else {
                person = new Acrobatic(name, age, yearsWorked, imagePath);
            }
            circus.addPerson(person);
        } catch (InputMismatchException e) {
            showError(e.getMessage());
        }
    }

    private void handleAddBuilding() {
        ChoiceDialog<String> dialog = new ChoiceDialog<>("Arena", "Arena", "Ticketing Office");
        dialog.setHeaderText("Select Building Type");
        Optional<String> type = dialog.showAndWait();
        if (type.isEmpty()) return;

        try {
            String color = inputText("Enter color:");
            double length = inputDouble("Enter length:");
            double width = inputDouble("Enter width:");
            String imagePath = inputText("Enter image file path:");

            Building building;
            if (type.get().equals("Arena")) {
                building = new Arena(color, length, width, imagePath);
            } else {
                building = new TicketingOffice(color, length, width, imagePath);
            }
            circus.addBuilding(building);
        } catch (InputMismatchException e) {
            showError(e.getMessage());
        }
    }

    private void displayAnimalsWithImages() {
        animalListBox.getChildren().clear();
        for (Animal a : circus.getAnimals()) {
            animalListBox.getChildren().add(createCard(a.getImagePath(), a.toString()));
        }
    }

    private void displayPersonsWithImages() {
        animalListBox.getChildren().clear();
        for (Person p : circus.getPersons()) {
            animalListBox.getChildren().add(createCard(p.getImagePath(), p.toString()));
        }
    }

    private void displayBuildingsWithImages() {
        animalListBox.getChildren().clear();
        for (Building b : circus.getBuildings()) {
            animalListBox.getChildren().add(createCard(b.getImagePath(), b.toString()));
        }
    }

    private void handleSearchAnimal() {
        try {
            String name = inputText("Enter animal name:");
            Animal found = circus.searchAnimalByName(name);

            animalListBox.getChildren().clear();
            if (found == null) {
                outputArea.setText("Animal not found.");
            } else {
                animalListBox.getChildren().add(createCard(found.getImagePath(), found.toString()));
                outputArea.setText(found.toString());
            }
        } catch (InputMismatchException e) {
            showError(e.getMessage());
        }
    }

    private double calculateTicketPrice(String dayOfWeek, double basePrice, String seatLevel, double customerDiscount) {
        double dayDiscount = DayOfWeek.valueOf(dayOfWeek.toUpperCase()).getDiscount();

        double seatMultiplier;
        if (seatLevel.startsWith("T-Level")) {
            seatMultiplier = 2.0;
        } else if (seatLevel.startsWith("Upper")) {
            seatMultiplier = 0.95;
        } else {
            seatMultiplier = 1.0;
        }

        return basePrice * seatMultiplier * (1 - (dayDiscount + customerDiscount));
    }

    private String getSingleTicketDetails(String dayOfWeek, double basePrice, String seatLevel, double customerDiscount) {
        double dayDiscount = DayOfWeek.valueOf(dayOfWeek.toUpperCase()).getDiscount();
        int dayPct = (int) Math.round(dayDiscount * 100);
        int customerPct = (int) Math.round(customerDiscount * 100);

        return "(Day: " + dayOfWeek.toUpperCase()
                + ", Day Discount: " + dayPct + "%"
                + ", Customer Type Discount: " + customerPct + "%"
                + ", Seat: " + seatLevel + ")";
    }

    // ==================== INPUT HELPERS ====================

    // Asks for text; throws CustomInputMismatchException if cancelled or empty
    private String inputText(String prompt) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText(prompt);
        Optional<String> result = dialog.showAndWait();
        if (result.isEmpty() || result.get().trim().isEmpty()) {
            throw new CustomInputMismatchException("Input cancelled or empty.");
        }
        return result.get().trim();
    }

    // Asks for a whole number; throws CustomInputMismatchException if invalid
    private int inputInt(String prompt) {
        String text = inputText(prompt);
        try {
            int value = Integer.parseInt(text);
            if (value < 0) {
                throw new CustomInputMismatchException("Value cannot be negative.");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new CustomInputMismatchException("Please enter a whole number.");
        }
    }

    // Asks for a decimal number; throws CustomInputMismatchException if invalid
    private double inputDouble(String prompt) {
        String text = inputText(prompt);
        try {
            double value = Double.parseDouble(text);
            if (value < 0) {
                throw new CustomInputMismatchException("Value cannot be negative.");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new CustomInputMismatchException("Please enter a valid number.");
        }
    }

    // Runs an action and returns whatever it printed to System.out
    private String captureConsole(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream capture = new PrintStream(buffer);
        System.setOut(capture);
        try {
            action.run();
        } finally {
            capture.flush();
            System.setOut(originalOut);
        }
        return buffer.toString();
    }

    // Builds one image + details row for the right-hand panel
    private HBox createCard(String imagePath, String details) {
        HBox card = new HBox(10);
        card.setAlignment(Pos.CENTER_LEFT);

        try {
            String url = (imagePath.startsWith("http") || imagePath.startsWith("file:"))
                    ? imagePath
                    : new File(imagePath).toURI().toString();
            Image image = new Image(url);
            if (!image.isError()) {
                ImageView view = new ImageView(image);
                view.setFitWidth(90);
                view.setPreserveRatio(true);
                card.getChildren().add(view);
            }
        } catch (IllegalArgumentException e) {
            // bad image path: show the details without a picture
        }

        Label label = new Label(details.trim());
        label.setWrapText(true);
        label.setMaxWidth(150);
        card.getChildren().add(label);
        return card;
    }

    // Shows an error message in an alert box
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText("Invalid input");
        alert.setContentText(message);
        alert.showAndWait();
    }
}
