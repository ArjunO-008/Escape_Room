package game;

import render.GamePanel;

public class GameLoop implements Runnable{
    private final GamePanel gamePanel;

    private boolean running = false;

    public GameLoop(GamePanel gamePanel){
        this.gamePanel = gamePanel;
    }

    public void start(){
        if(running){
            return;
        }

        running = true;

        Thread thread = new Thread(this);
        thread.start();
    }

    @Override 
    public void run(){
        while (running) {

            gamePanel.update();
            gamePanel.repaint();

            try{
                Thread.sleep(16);
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
            }
            
        }
    }

    
}
