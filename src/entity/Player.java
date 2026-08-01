package entity;

public class Player extends Entity {

    private double speed = 3;

    public double getSpeed() {
        return speed;
    }

    public void move(double dx, double dy) {
        x += dx;
        y += dy;
    }

    public void update(){
        
    }

    public void moveUp() {
        y -= speed;
    }

    public void moveDown() {
        y += speed;
    }

    public void moveLeft() {
        x -= speed;
    }

    public void moveRight() {
        x += speed;
    }

}
