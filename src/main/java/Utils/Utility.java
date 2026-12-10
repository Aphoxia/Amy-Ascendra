package Utils;

import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;
import javafx.scene.text.Font;

import java.util.Random;

public class Utility {

    private static final Random rand = new Random();


    //MATH FUNCTION
    public static double Normalize(int x , int y){
        if (x == 0 && y == 0) return 1;
        return (double) (1 / (Math.sqrt(Math.pow(x,2) + Math.pow(y,2))));
        // IF THE RESULT IS NEGATIVE THEN I AM DONE
    }

    public static double Distance(double x , double y){
        return (double) Math.sqrt(Math.pow(x,2) + Math.pow(y,2));
    }

    public static double RandomDouble(double x , double y){
        return (double) (x + (Math.random() * (y - x)));
    }

    public static int RandomInt(int x , int y){
        return rand.nextInt(x , y + 1);
    }

    public static Image loadSprite(String resourcePath) {
        String image_path = ClassLoader.getSystemResource(resourcePath).toString();
        return new Image(image_path,false);
    }

    public static double shiftCordX(double x){
        return ((double )Settings.HORIZONTAL_RESOLUTION / 2 + x);
    }

    public static double shiftCordY(double y){
        return ((double )Settings.VERTICAL_RESOLUTION / 2 - y);
    }

    public static double smoothStep(double t) {
        t = Math.max(0.0, Math.min(1.0, t));
        return t * t * (3.0 - 2.0 * t);
    }

    public static double easeOutCubic(double t) {
        t = Math.max(0.0, Math.min(1.0, t));
        return 1.0 - Math.pow(1.0 - t, 3.0);
    }

    public static Font loadFont(String resourcePath , int Size){
        Font newFont = Font.loadFont(Utility.class.getResourceAsStream(resourcePath),
                Size);
        return newFont;
    }

    public static double fadeCurve(double t) {
        // 1. Fade in: t from 0.0 to 0.75 -> output rises 0.0 to 0.5
        if (t <= 0.0) {
            return 0.0;
        } else if (t < 0.75) {
            double u = t / 0.75; // Normalized progress [0, 1]
            return 0.5 * (1.0 - (1.0 - u) * (1.0 - u)); // Smooth ease-out curve
        }
        // 2. Hold: t from 0.75 to 1.25 -> output stays at 0.5
        else if (t <= 1.25) {
            return 0.5;
        }
        // 3. Fade out: t from 1.25 to 2.0 -> output drops 0.5 to 0.0
        else if (t < 2.0) {
            double u = (t - 1.25) / 0.75; // Normalized progress [0, 1]
            return 0.5 * (1.0 - u) * (1.0 - u); // Smooth ease-in-out taper
        }
        // 4. Finished
        else {
            return 0.0;
        }
    }





    //CURVE FUNCTION
}
