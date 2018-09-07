package gamecomponents;

public class MineField {
    private int width;
    private int heigth;
    private MineBox[][] box;
    private int mineCount;

    MineField(int width, int heigth) {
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
    
    boolean placeMine(int x, int y) {
        if(box[y][x].placeMine()) {
            mineCount++;
            for(int i = y - 1; i <= y + 1; i++) {
                for(int j = x - 1; j <= x + 1; j++) {
                    if(i >= 0 && i <= heigth - 1 && j >= 0 && j <= width - 1) {
                        box[i][j].increaseDangerLevel();
                    }
                }
            }
            return true;
        }
        return false;
    }
    
    boolean toggleFlag(int x, int y) {
        if(box[y][x].toggleFlag()) {
            return true;
        }
        return false;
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
