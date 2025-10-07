import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Project4 extends Application {
    private TextField start1Field = new TextField();
    private TextField end1Field = new TextField();
    private TextField start2Field = new TextField();
    private TextField end2Field = new TextField();
    private TextField timeCheckField = new TextField();
    private TextField resultField = new TextField();

    @Override
    public void start(Stage primaryStage) {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(15));
        grid.setHgap(10);
        grid.setVgap(10);

        //column headers
        grid.add(new Label("Start Time"), 1, 0);
        grid.add(new Label("End Time"), 2, 0);

        //first interval row
        grid.add(new Label("Time Interval 1"), 0, 1);
        grid.add(start1Field, 1, 1);
        grid.add(end1Field, 2, 1);

        //second interval row
        grid.add(new Label("Time Interval 2"), 0, 2);
        grid.add(start2Field, 1, 2);
        grid.add(end2Field, 2, 2);

        //compare intervals button
        Button compareButton = new Button("Compare Intervals");
        grid.add(compareButton, 0, 3);
        GridPane.setColumnSpan(compareButton, 3);
        GridPane.setHalignment(compareButton, HPos.CENTER);

        compareButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                compareIntervals();
            }
        });

        //time to check input
        grid.add(new Label("Time to Check"), 0, 4);
        grid.add(timeCheckField, 1, 4);
        GridPane.setColumnSpan(timeCheckField, 2);

        //check time button
        Button checkButton = new Button("Check Time");
        grid.add(checkButton, 0, 5);
        GridPane.setColumnSpan(checkButton, 3);
        GridPane.setHalignment(checkButton, HPos.CENTER);

        checkButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                checkTime();
            }
        });

        //result field
        resultField.setEditable(false);
        grid.add(resultField, 0, 6);
        GridPane.setColumnSpan(resultField, 3);

        Scene scene = new Scene(grid, 450, 300);
        primaryStage.setTitle("Time Interval Checker");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    //Compare the two time intervals and set the result message accordingly
    private void compareIntervals() {
        try {
            Time s1 = new Time(start1Field.getText());
            Time e1 = new Time(end1Field.getText());
            Time s2 = new Time(start2Field.getText());
            Time e2 = new Time(end2Field.getText());

            Interval<Time> i1 = new Interval<>(s1, e1);
            Interval<Time> i2 = new Interval<>(s2, e2);

            String msg;
            if (i1.subinterval(i2)) {
                msg = "Interval 1 is a sub-interval of interval 2";
            }
            else if (i2.subinterval(i1)) {
                msg = "Interval 2 is a sub-interval of interval 1";
            }
            else if (i1.overlaps(i2)) {
                msg = "The intervals overlap";
            }
            else {
                msg = "The intervals are disjoint";
            }
            resultField.setText(msg);
        }
        catch (InvalidTime ex) {
            resultField.setText(ex.getMessage());
        }
        catch (Exception ex) {
            resultField.setText("Please check your input format");
        }
    }

    //Check whether the given time is within either or both intervals
    private void checkTime() {
        try {
            Time check = new Time(timeCheckField.getText());
            Time s1 = new Time(start1Field.getText());
            Time e1 = new Time(end1Field.getText());
            Time s2 = new Time(start2Field.getText());
            Time e2 = new Time(end2Field.getText());

            Interval<Time> i1 = new Interval<>(s1, e1);
            Interval<Time> i2 = new Interval<>(s2, e2);

            boolean in1 = i1.within(check);
            boolean in2 = i2.within(check);

            String msg;
            if (in1 && in2) {
                msg = "Both intervals contain the time" + check;
            }
            else if (in1) {
                msg = "Only interval 1 contains the time" + check;
            }
            else if (in2) {
                msg = "Only interval 2 contains the time" + check;
            }
            else {
                msg = "Neither interval contains the time" + check;
            }
            resultField.setText(msg);
        }

        catch (InvalidTime ex) {
            resultField.setText(ex.getMessage());
        }
        catch (Exception ex) {
            resultField.setText("Please check your input format");
        }
    }

    public static void main(String[] args) {
        launch (args);
    }
}