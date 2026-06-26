package com.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;
import java.awt.*;
import java.io.IOException;

public class HelloApplication extends Application {


    public static void main(String[] args){



        Application.launch(args);
    }
    @Override
    public void start(Stage stage) throws IOException {


        Group root = new Group();
        Scene scene = new Scene(root,600,600,Color.LIGHTBLUE);

        Text placeholder = new Text();
        placeholder.setText("hello world");
        placeholder.setX(50);
        placeholder.setY(50);
//        placeholder.setFont(Font.getFont("Verdana",50));
        placeholder.setFill(Color.LIMEGREEN);

        Line line = new Line();
        line.setStartX(200);
        line.setStartY(200);
        line.setEndX(500);
        line.setEndY(200);
        line.setStrokeWidth(5);
        line.setStroke(Color.RED);
        line.setOpacity(0.5);
        line.setRotate(45);

        Rectangle rect = new Rectangle();
        rect.setX(300);
        rect.setY(300);
        rect.setWidth(200);
        rect.setHeight(100);
        rect.setFill(Color.BLACK);
        rect.setStrokeWidth(5);
        rect.setStroke(Color.BLUE);

        Polygon triangle = new Polygon();
        triangle.getPoints().setAll(
                200.0,200.0,
        300.0,300.0,
        200.0,300.0);
        triangle.setFill(Color.YELLOW);

        Circle circle = new Circle();
        circle.setCenterX(350);
        circle.setCenterY(350);
        circle.setRadius(50);
        circle.setFill(Color.GRAY);

        Image image = new Image(" ");
        ImageView imageview = new ImageView(image);
        imageview.setX(400);
        imageview.setY(400);


        root.getChildren().add(imageview);
        root.getChildren().add(triangle);
        root.getChildren().add(circle);
        root.getChildren().add(rect);
        root.getChildren().add(placeholder);
        root.getChildren().add(line);

        stage.setTitle("Hello world");
        stage.setScene(scene);
        stage.show();
    }
}
