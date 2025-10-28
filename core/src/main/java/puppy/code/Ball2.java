package puppy.code;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class Ball2 {
    private float x;
    private float y;
    private float xSpeed;
    private float ySpeed;
    private Sprite spr;

    public Ball2(int x, int y, int size, float xSpeed, float ySpeed, Texture tx) { // Recibe float
        spr = new Sprite(tx);

        this.x = (float)x;
        this.y = (float)y;

        if (x-size < 0) this.x = x+size;
        if (x+size > Gdx.graphics.getWidth())this.x = x-size;
        if (y-size < 0) this.y = y+size;
        if (y+size > Gdx.graphics.getHeight())this.y = y-size;

        spr.setPosition(this.x, this.y);
        this.setXSpeed(xSpeed);
        this.setySpeed(ySpeed);
    }

    // <<< LA MAGIA DE DELTA >>>
    public void update(float delta) {
        x += getXSpeed() * delta;
        y += getySpeed() * delta;

        if (x < 0) {
            x = 0;
            setXSpeed(getXSpeed() * -1);
        } else if (x + spr.getWidth() > Gdx.graphics.getWidth()) {
            x = Gdx.graphics.getWidth() - spr.getWidth();
            setXSpeed(getXSpeed() * -1);
        }

        if (y < 0) {
            y = 0;
            setySpeed(getySpeed() * -1);
        } else if (y + spr.getHeight() > Gdx.graphics.getHeight()) {
            y = Gdx.graphics.getHeight() - spr.getHeight();
            setySpeed(getySpeed() * -1);
        }

        spr.setPosition(x, y);
    }

    public Rectangle getArea() {
        return spr.getBoundingRectangle();
    }
    public void draw(SpriteBatch batch) {
        spr.draw(batch);
    }

    public void checkCollision(Ball2 b2) {
        if(spr.getBoundingRectangle().overlaps(b2.spr.getBoundingRectangle())){
            // Rebote simple
            setXSpeed(getXSpeed() * -1);
            b2.setXSpeed(b2.getXSpeed() * -1);
            setySpeed(getySpeed() * -1);
            b2.setySpeed(b2.getySpeed() * -1);
        }
    }

    // <<< GETTERS Y SETTERS USAN FLOAT >>>
    public float getXSpeed() {
        return xSpeed;
    }
    public void setXSpeed(float xSpeed) { // <<< float
        this.xSpeed = xSpeed;
    }
    public float getySpeed() { // <<< float
        return ySpeed;
    }
    public void setySpeed(float ySpeed) { // <<< float
        this.ySpeed = ySpeed;
    }
}
