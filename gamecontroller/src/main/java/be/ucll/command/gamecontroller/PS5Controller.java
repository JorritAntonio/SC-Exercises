package main.java.be.ucll.command.gamecontroller;

public class PS5Controller {

    private Command crossButton;
    private Command triangleButton;
    private Command squareButton;
    private Command circleButton;

    public PS5Controller() {
    }

    public Command getCrossButton() {
        return crossButton;
    }

    public void setCrossButton(Command crossButton) {
        this.crossButton = crossButton;
    }

    public Command getTriangleButton() {
        return triangleButton;
    }

    public void setTriangleButton(Command triangleButton) {
        this.triangleButton = triangleButton;
    }

    public Command getSquareButton() {
        return squareButton;
    }

    public void setSquareButton(Command squareButton) {
        this.squareButton = squareButton;
    }

    public Command getCircleButton() {
        return circleButton;
    }

    public void setCircleButton(Command circleButton) {
        this.circleButton = circleButton;
    }

    public void pressCross() {
        crossButton.execute();
    }

    public void pressSquare() {
        squareButton.execute();
    }

    public void pressTriangle() {
        triangleButton.execute();
    }

    public void pressCircle() {
        circleButton.execute();
    }

}
