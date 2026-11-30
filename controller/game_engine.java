package breakout.controller;
import breakout.config.constants;
import breakout.model.*;
import breakout.storage.*;
public class game_engine {
    private HighScoreStorage highScoreStorage = new InMemoryScoreStorage();
    private int highScore = 0;
    private int lives;
    int score;
    bricks bricks=new bricks();
    ball ball=new ball();        
    paddle paddle=new paddle();
    public game_engine() {
        highScore = highScoreStorage.loadHighScore();
        score=0;
        lives=3;
    }
    public void update(){

        if(state == READY){
            ball.place_on_paddle(
                paddle.getX(),
                paddle.getY(),
                paddle.getwidth()
            );
            return;
        }

        if(state != RUNNING){
            return;
        }
        if (ball.getvx() == 0 && ball.getvy() == 0) {
            ball.place_on_paddle(paddle.getX(),paddle.getY(),paddle.getwidth());
            return;
        }
        ball.update_position();
        ball.hitx();
        ball.hity();
        if (paddle.paddle_hit(ball.getX(), ball.getY(), ball.getd())) {
            double offset = ball.paddle_offset(paddle.getX(), paddle.getwidth());
            ball.bounce_paddle(offset);
            ball.place_above_paddle(paddle.getY());
        }
        if(ball_out(ball.getY())){
            lives--;

            if(lives <= 0){
                state = GAME_OVER;
                return;
            }

            paddle.reset_paddle();
            ball.reset_ball();
            state = READY;
            return;
    
        }
        boolean hit=false;
        for(int i=0;i<5&&!hit;i++){
            for(int j=0;j<8;j++){
                if(bricks.getBricks()[i][j].isactive()){
                    if(bricks.getBricks()[i][j].check(ball.getX(),ball.getY(),ball.getd())){
                        ball.sb_brick(bricks.getBricks()[i][j].getoverlapX(),bricks.getBricks()[i][j].getoverlapY());
                        bricks.getBricks()[i][j].destroy();
                        score=score+100;
                        if(score > highScore){
                            highScore = score;
                            highScoreStorage.saveHighScore(highScore);
                        }
                        if(bricks.nbrick() == 0){
                            state = VICTORY;
                            return;
                        }
                        hit=true;
                        break;
                    }
                }
            }

        }

    }
    public boolean ball_out(double by){
        if(by>=constants.WIDOW_HEIGHT){
            return true;
        }
        else{
            return false;                
        }
    }    
    public boolean game_over(){
        if(lives==0){
            return true;
        }
        else{
            return false;
        }
    }
    public paddle getPaddle(){
        return paddle;
    }
    public ball getBall(){
        return ball;
    }
    public bricks getBricks(){
        return bricks;
    }
    public void launch_ball(){
        if(state == READY){
        ball.launch();
        state = RUNNING;
        }

    }
    public void toggle_pause(){
        if(state == RUNNING){
            state = PAUSED;
        }
        else if(state == PAUSED){
            state = RUNNING;
        }
    }
    public int getScore(){
        return score;
    }

    public int getHighScore(){
        return highScore;
    }

    public int getLives(){
        return lives;
    }
    public static final int READY = 0;
    public static final int RUNNING = 1;
    public static final int PAUSED = 2;
    public static final int GAME_OVER = 3;
    public static final int VICTORY = 4;
    private int state = READY;



    public void reset_game(){
        score = 0;
        lives = 3;
        bricks = new bricks();
        paddle.reset_paddle();
        ball.reset_ball();
        state = READY;
    }
    public int getState(){
        return state;
    }
}







    
