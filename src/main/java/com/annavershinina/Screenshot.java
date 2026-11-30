package com.annavershinina;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class Screenshot {

    public static void takeScreenshot() throws Exception {
        Robot robot = new Robot();

        Rectangle screenRect = new Rectangle(
                Toolkit.getDefaultToolkit().getScreenSize()
        );

        BufferedImage screenshot = robot.createScreenCapture(screenRect);

        ImageIO.write(screenshot, "png", new File("screenshot.png"));
    }
}
