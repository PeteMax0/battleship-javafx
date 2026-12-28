package at.battleship;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/**
 * Entry point and initial JavaFX window for the Battleship application.
 */
public class Main extends Application {

    private static final int BOARD_SIZE = 10;

    @Override
    public void start(Stage stage) {
        Label heading = new Label("Schiffe versenken");
        heading.setFont(Font.font(26));

        GridPane board = createBoard();

        BorderPane root = new BorderPane();
        root.setTop(heading);
        BorderPane.setAlignment(heading, Pos.CENTER);
        BorderPane.setMargin(heading, new Insets(20));
        root.setCenter(board);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 520, 600);
        stage.setTitle("Schiffe versenken");
        stage.setMinWidth(420);
        stage.setMinHeight(480);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Creates a simple 10x10 placeholder board.
     *
     * @return grid containing the 100 board cells
     */
    private GridPane createBoard() {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(3);
        grid.setVgap(3);

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int column = 0; column < BOARD_SIZE; column++) {
                Label cell = new Label();
                cell.setMinSize(34, 34);
                cell.setStyle(
                        "-fx-background-color: #9ec9e8;"
                        + "-fx-border-color: #315b78;"
                        + "-fx-border-width: 1;"
                );
                grid.add(cell, column, row);
            }
        }
        return grid;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
