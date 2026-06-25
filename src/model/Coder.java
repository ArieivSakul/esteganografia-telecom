package model;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Coder {

    public BufferedImage hide(String message, BufferedImage img, String new_url) throws IOException {
        message = message + "*";

        int[] vector = new int[message.length()];
        char cChar;
        for (int i = 0; i < message.length(); i++) {
            cChar = message.charAt(i);
            vector[i] = cChar;
        }

        int k = 0;
        for (int i = 0; i < img.getWidth(); i++) {
            for (int j = 0; j < img.getHeight(); j++) {
                if (k < vector.length) {
                    img.setRGB(i, j, vector[k]);
                    k++;
                }
            }
        }
        ImageIO.write(img, "BMP", new File(new_url + ".bmp"));
        return img;
    }

    public String reveal(BufferedImage img) {

        int count = 0;

        String message = "";

        for (int i = 0; i < img.getWidth(); i++) {
            for (int j = 0; j < img.getHeight(); j++) {

                char test = (char) img.getRGB(i, j);
                if (test == 42) {
                    count++;
                }
                if (count == 0) {
                    message += test;
                } else {
                    break;
                }
            }
        }
        return message;
    }
}
