package ua.zeros.softwind.client;

import com.mojang.blaze3d.platform.NativeImage;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.zeros.softwind.SoftWind;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;

public class ScreenshotToClipboard {
    private static final Logger LOGGER = LoggerFactory.getLogger(SoftWind.MODID + "/ScreenshotToClipboard");

    // Вимикає headless режим для того, щоб був доступ до getSystemClipboard()
    public static void init() {
        String osName = System.getProperty("os.name").toLowerCase();
        boolean isSupportOS = osName.contains("win") || osName.contains("linux");
        if (isSupportOS) {
            System.setProperty("java.awt.headless", "false");
        }
    }

    public static void copyImage(NativeImage image) {
        if (image == null) return;

        new Thread(() -> {
            try {
                BufferedImage bufferedImage = ImageIO.read(new ByteArrayInputStream(image.asByteArray()));

                // Конвертація зображення в зображення без прозорості
                BufferedImage imageWithoutAlpha = new BufferedImage(bufferedImage.getWidth(), bufferedImage.getHeight(), BufferedImage.TYPE_INT_RGB);
                Graphics2D graphics = imageWithoutAlpha.createGraphics();
                graphics.drawImage(bufferedImage, 0, 0, Color.WHITE, null);
                graphics.dispose();

                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new ImageTransferable(imageWithoutAlpha), null);

            } catch (IOException e) {
                LOGGER.error(e.getMessage());
            }
        }).start();
    }

    public record ImageTransferable(Image image) implements Transferable {
        @Override
        public DataFlavor[] getTransferDataFlavors() {
            return new DataFlavor[]{DataFlavor.imageFlavor};
        }

        @Override
        public boolean isDataFlavorSupported(DataFlavor flavor) {
            return DataFlavor.imageFlavor.equals(flavor);
        }

        @Override
        public @NotNull Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException {
            if (DataFlavor.imageFlavor.equals(flavor)) {
                return image;
            }
            throw new UnsupportedFlavorException(flavor);
        }
    }
}
