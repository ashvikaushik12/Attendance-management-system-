/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utility;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.Image;
import java.util.HashMap;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
/**
 *
 * @author tanuj
 */
public class BDUtility {
    public static void setImage(JFrame frame,String imagePath, int newWidth, int newHeight)
    {
        try
        {
            BufferedImage orignalImage=ImageIO.read(BDUtility.class.getResourceAsStream(imagePath));
            BufferedImage resizedImage=new BufferedImage(newWidth,newHeight, BufferedImage.TYPE_INT_RGB);
            resizedImage.createGraphics().drawImage(orignalImage.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH), 0,0,null);
            ImageIcon backgroundImgae=new ImageIcon(resizedImage);
            JLabel backgroundLabel=new JLabel(backgroundImgae);
            backgroundLabel.setBounds(0, 0, newWidth, newHeight);
            frame.getContentPane().add(backgroundLabel, BorderLayout.CENTER);
            frame.validate();
            
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
    }
    private static HashMap<String, JFrame> formsMap=new HashMap<>();
    public static void openForm(String formName,JFrame formInstance)
    {
        JFrame existingForm =formsMap.get(formName);
        if(existingForm==null || !existingForm.isVisible())
        {
            formsMap.put(formName, formInstance);
            formInstance.setVisible(true);
        }
        else
        {
            existingForm.toFront();
        }
    }
    
    public static String getPath(String finalPath)
    {
        String projectPath=System.getProperty("user.dir");
        return projectPath + "\\src\\" + finalPath;
    }
    
    public static String getFileExtension(String fileName)
    {
        int lastDotIndex=fileName.lastIndexOf(".");
        if(lastDotIndex!=-1)
        {
            return fileName.substring(lastDotIndex + 1);
        }
        return "";
    }
    
    public static BufferedImage scaleImage(BufferedImage orignalImage, BufferedImage selectedImage)
    {
        int width=selectedImage.getWidth();
        int height=selectedImage.getHeight();
        BufferedImage scaledImage=new BufferedImage(width,height,orignalImage.getType());
        scaledImage.createGraphics().drawImage(orignalImage.getScaledInstance(width, height, Image.SCALE_SMOOTH), 0,0,null);
        return scaledImage;
    }
    
}
