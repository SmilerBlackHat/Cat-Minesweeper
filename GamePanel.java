import javax.imageio.ImageIO;
import javax.swing.*;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.HashSet;
import java.util.Random;
import static javax.swing.SwingUtilities.paintComponent;


/**
 Nothing = 0|
 Mine = -1|
 1, 2, 3, ect. = Surrounding minds|
 */

/**
 Easy = 9x9
 Medium = 15x15
 Hard = 21x21
 */
public class GamePanel {
    boolean Spawn = true;
    int[][] matrix; // A 3x4 matrix (3 rows, 4 columns)
    HashSet<String> Locations = new HashSet<String>();
    HashSet<String> flags = new HashSet <>();
    JPanel Panel;
    String mode = "Menu";
    int CheckGrid = 0;

    HashSet<String> SurroundingZeros = new HashSet <>();
    File imageFile = new File("src/AnotherPlunger_flag.PNG");
    BufferedImage bufferedImage = ImageIO.read(imageFile);


    File CatFile = new File("src/FunnyCats.PNG");
    BufferedImage catImage = ImageIO.read(CatFile);

    File AngryCatFile = new File ("src/GrumpyCat.jpg");
    BufferedImage angryCatImage = ImageIO.read(AngryCatFile);

    File ReallyAngryCatFile = new File ("src/reallyAngryCats.jpg");
    BufferedImage reallyAngryCatImage = ImageIO.read(ReallyAngryCatFile);

    File WinImage = new File("src/CatWinImage.jpg");
    BufferedImage CatWinImage = ImageIO.read(WinImage);

    File HardFile = new File("src/HardButton.png");
    BufferedImage hardImage = ImageIO.read(HardFile);

    File MediumFile = new File("src/MediumButton.png");
    BufferedImage mediumImage = ImageIO.read(MediumFile);

    File EasyFile = new File("src/EasyButton.png");
    BufferedImage easyImage = ImageIO.read(EasyFile);

    File ImageIGuess = new File("src/ImagesIguess.png");
    BufferedImage IGuessCat = ImageIO.read(ImageIGuess);

  Font customFont = Font.createFont(Font.TRUETYPE_FONT, new File("src/Cattie-Regular.ttf"));

    public GamePanel() throws IOException, FontFormatException {
        JFrame Window = new JFrame();
        Window.setResizable(false);
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        ge.registerFont(customFont);
        customFont = customFont.deriveFont(55f);
        Window.setBounds(600,600,500,500);
        Window.setVisible(true);
        Panel = new JPanel(){
            @Override

            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                g.setColor(Color.RED);
                if(mode == "Easy") {
                   g.drawImage(catImage, 250-(200/2), 250-(200/2), 200, 200, null);


                   g.drawImage(catImage, 0, 0, 500, 500, null);
                    for (int i = 0; i < 10; i++) {
                        g.drawLine(i * 50, 500, i * 50, 1);
                        g.drawLine(500, i * 50, 1, i * 50);
                        DrawClickedNumbers(g);
                    }
                    DrawFlag(g);
                }
                if(mode == "Medium") {
                    g.drawImage(angryCatImage, 0, 0, 750, 750, null);
                    for (int i = 0; i < 16; i++) {
                        g.drawLine(i * 50, 750, i * 50, 1);
                        g.drawLine(750, i * 50, 1, i * 50);
                        DrawClickedNumbers(g);
                    }
                    DrawFlag(g);
                }
                if(mode == "Spicy") {
                    g.drawImage(reallyAngryCatImage, 0, 0, 1000, 1000, null);
                    for (int i = 0; i < 21; i++) {
                        g.drawLine(i * 50, 1000, i * 50, 1);
                        g.drawLine(1000, i * 50, 1, i * 50);
                        DrawClickedNumbers(g);
                    }
                }
                if(mode == "Menu"){
                    g.drawImage(IGuessCat, 0, 0, 500, 500, null);
                g.drawImage(hardImage,200, 300,100,100, null);
                g.drawImage(mediumImage,200, 200,100,100, null);
                g.drawImage(easyImage,200, 100,100,100, null);
            }


                if(mode == "Win"){
                    g.drawImage(CatWinImage, 0, 0,500,500,null);
                }
            }
        };
        Window.add(Panel);
        Window.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if(mode != "Menu"){
                if (SwingUtilities.isRightMouseButton(e)) {
                    System.out.println("Right click pressed!");
                    if(!flags.contains(((e.getX()-9)/50)+" "+((e.getY()-32)/50)))
                    flags.add((((e.getX()-9)/50)+" "+((e.getY()-32)/50)));
                    else
                        flags.remove((((e.getX()-9)/50)+" "+((e.getY()-32)/50)));
                    System.out.println(flags);
                } else {
                System.out.println(((e.getX()-9)/50)+" "+((e.getY()-32)/50));
               if(Spawn){
                   spawnMines((e.getX()-9)/50, (e.getY()-32)/50);
                 signNumbers();
                   System.out.println("matrix.length " + matrix.length);
               }
                Spawn = false;
              checkNeighbors((e.getX()-9)/50, ((e.getY()-32)/50));
                printGrid();
               if(!flags.contains((e.getX()-9)/50 + " " + (e.getY()-32)/50)) Locations.add((e.getX()-9)/50 + " " + (e.getY()-32)/50);
                System.out.println("These are the items and locations");
                System.out.println(Locations);
                System.out.println("This is the end of locations");
                if(Locations.size() == 71){
                    System.out.println("Darn-it, you win...");
                    mode = "Win";
                }}
                if(matrix[(e.getX()-9)/50][(e.getY()-32)/50] == 0){
                    System.out.println("You have clicked on a zero!");
                    CheckSurroundingZeros((e.getX()-9)/50,(e.getY()-32)/50);
                    System.out.println("These are the surrounding zeros!");
                    printSurroundingZeros();
                    Locations.addAll(SurroundingZeros);
                }
                Panel.repaint();
            } else{
                    if(e.getX() > 200 && e.getX() < 300 && e.getY() > 100 && e.getY() < 200){
                        System.out.println("WE HAVETH PRESSED THE EASYE BUTTON!!!");
                        mode = "Easy";
                        matrix = new int[9][9];
                        CheckGrid = 9;
                        Window.setBounds(600,600,467,490);
                        Panel.repaint();
                    }
                    if(e.getX() > 200 && e.getX() < 300 && e.getY() > 200 && e.getY() < 300) {
                        System.out.println("Medium mode has been activateddddd!");
                        mode = "Medium";
                        matrix = new int[15][15];
                        CheckGrid = 15;
                        Window.setBounds(600,600,767,790);
                        Panel.repaint();
                }
                    if(e.getX() > 200 && e.getX() < 300 && e.getY() > 300 && e.getY() < 400) {
                        System.out.println("MMMmmmm, spicy meatball");
                        mode = "Spicy";
                        matrix = new int[20][20];
                        CheckGrid = 20;
                        Window.setBounds(200,20,1017,1040);
                        Panel.repaint();
                    }
                    System.out.println("WE ARE IN THE MENU FOLKS!!!");
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }
        });
    }
    public void printGrid(){
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                System.out.print(matrix[j][i] + " ");
            }
            System.out.println();
        }

    }
    public void spawnMines(int startX, int startY){
        Random r = new Random();
        System.out.println(r.nextInt(matrix.length));
        if(mode == "Easy"){
            for (int i = 0; i < 10; i++) {
                int x = r.nextInt(matrix.length);
                int y = r.nextInt(matrix.length);
                if (matrix[x][y] == -1 || (x == startX && y == startY)){
                    i--;
                    continue;
                }
                matrix[x][y] = -1;
            }
        }
        if(mode == "Medium"){
            for (int i = 0; i < 30; i++) {
                int x = r.nextInt(matrix.length);
                int y = r.nextInt(matrix.length);
                if (matrix[x][y] == -1 || (x == startX && y == startY)){
                    i--;
                    continue;
                }
                matrix[x][y] = -1;
            }
        }
        if(mode == "Spicy"){
            for (int i = 0; i < 60; i++) {
                int x = r.nextInt(matrix.length);
                int y = r.nextInt(matrix.length);
                if (matrix[x][y] == -1 || (x == startX && y == startY)){
                    i--;
                    continue;
                }
                matrix[x][y] = -1;
            }
        }
    }
    public int checkNeighbors(int x, int y){
        int surroundingMines = 0;
        if (x>0 && matrix[x-1][y] == -1) surroundingMines++;
        if (x>0 && y>0 && matrix[x-1][y-1] == -1) surroundingMines++;
        if (y>0 && matrix[x][y-1] == -1) surroundingMines++;
        if (x<8 && y<8 && matrix[x+1][y+1] == -1) surroundingMines++;
        if (x>0 && y<8 && matrix[x-1][y+1] == -1) surroundingMines++;
        if (x<8 && y>0 && matrix[x+1][y-1] == -1) surroundingMines++;
        if (x<8 && matrix[x+1][y] == -1) surroundingMines++;
        if (y<8 && matrix[x][y+1] == -1) surroundingMines++;
        System.out.println("surroundingMines:" + surroundingMines );
        return surroundingMines;
    }
    public void signNumbers(){
        for(int i=0; i<matrix.length; i++) {
            for(int j=0; j<matrix.length; j++){
               if(matrix[j][i] != -1)matrix[j][i] = checkNeighbors(j, i);
            }
        }
    }
    public void drawNumbers(Graphics f){
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j <9; j++) {
                f.drawString(String.valueOf(matrix[i][j]), i*50+15, j*50+35);
            }
        }
    }
    public void DrawClickedNumbers(Graphics f){
        f.setFont(customFont);
 /*     for (int i = 0; i < Locations.size(); i++) {
            int ii = Integer.parseInt(Locations.get(i).split(" ")[0]);
            int jj = Integer.parseInt(Locations.get(i).split(" ")[1]);
            System.out.println(ii+" : "+jj);
            if(matrix[ii][jj] == -1){
                System.out.println("HAHA, YOU LOST NEWBIE!!!");
                System.exit(0);}
            f.drawString(String.valueOf(matrix[ii][jj]),ii*50+15, jj*50+35); */

    //    }
        for(String s:Locations){
            int ii = Integer.parseInt(s.split(" ")[0]);
            int jj = Integer.parseInt(s.split(" ")[1]);
            if(matrix[ii][jj] == -1){
                System.out.println("HAHA, YOU LOST NEWBIE!!!");
                System.exit(0);}
            f.drawString(String.valueOf(matrix[ii][jj]),ii*50+15, jj*50+45);
        }
    }
    public void DrawFlag(Graphics g){
        for(String s:flags){
            int ii = Integer.parseInt(s.split(" ")[0]);
            int jj = Integer.parseInt(s.split(" ")[1]);
            g.drawImage(bufferedImage, ii*50, jj*50, 50, 50,null);
        }
    }
    public void CheckSpaces (){

    }
    public void printSurroundingZeros(){
        for(String s : SurroundingZeros){
            System.out.println(s);
        }
    }
    public void CheckSurroundingZeros (int x, int y){

        if(x < 0 || x >= CheckGrid  || y < 0 || y >= CheckGrid ){
            return;
        }
        String Z = x + " " + y;
        if(SurroundingZeros.contains(Z)) return;
        SurroundingZeros.add(Z);
        if(matrix[x][y] != 0) return;
        CheckSurroundingZeros(x - 1, y);
        CheckSurroundingZeros(x + 1, y);
        CheckSurroundingZeros(x ,y + 1);
        CheckSurroundingZeros(x ,y - 1);

    }
}