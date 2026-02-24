package org.example;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class DVDLogo {
    private String color;
    private ImageView dvdImageView;
    private double velocityX;
    private double velocityY;

    public DVDLogo () {
        this.color = "black";
        this.dvdImageView = new ImageView("dvd-" + this.color + ".png");
        this.dvdImageView.setFitHeight(100);
        this.dvdImageView.setPreserveRatio(true);
        this.dvdImageView.setX(100);
        this.dvdImageView.setY(100);
        this.velocityX = 5;
        this.velocityY = 5;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public ImageView getDvdImageView() {
        return dvdImageView;
    }

    public void setDvdImageView() {
        this.dvdImageView.setImage(new Image("dvd-" + this.color + ".png"));
    }

    private void changeColor() {
        this.color = switch(this.color) {
            case "black"->"blue";
            case "blue"->"green";
            case "green"->"pink";
            case "pink"->"red";
            default -> "black";
        };
    }

    public void moveLogo() {
        // update position
        getDvdImageView().setX(getDvdImageView().getX() + velocityX);
        getDvdImageView().setY(getDvdImageView().getY() + velocityY);

        // check if hit edge of screen
        if(getDvdImageView().getX() >= 650 || getDvdImageView().getX() <= 0) {
            velocityX *= -1;
            changeColor();
            setDvdImageView();
        }
        if(getDvdImageView().getY() >= 700 || getDvdImageView().getY() <= 0) {
            velocityY *= -1;
            changeColor();
            setDvdImageView();
        }

    }
}
