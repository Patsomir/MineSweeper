package gamecomponents;

public class MineField {
    private int heigth;
    private int width;
    private MineBox[][] box;
    private int mineCount;

    MineField(int heigth, int width) {
        this.heigth = heigth;
        this.width = width;
        box = new MineBox[heigth][width];
        for (int i = 0; i < heigth; i++) {
            for (int j = 0; j < width; j++) {
                box[i][j] = new MineBox();
            }
        }
        mineCount = 0;
    }
    
    int getMineCount() {
        return mineCount;
    }
    
    int getHeight() {
        return heigth;
    }
    
    int getWidth() {
        return width;
    }
}
