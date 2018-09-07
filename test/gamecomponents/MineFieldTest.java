package gamecomponents;

import org.junit.Assert;
import org.junit.Test;

public class MineFieldTest {

    @Test
    public void MineField_withArguments10and8_HeigthIs10() {
        MineField newField = new MineField(10, 8);
        Assert.assertEquals(10, newField.getHeight());
    }

    @Test
    public void MineField_withArguments10and8_WidthIs8() {
        MineField newField = new MineField(10, 8);
        Assert.assertEquals(8, newField.getWidth());
    }

    @Test
    public void MineField_withArbitraryArguments_MineCountIsZero() {
        MineField newField = new MineField(10, 8);
        Assert.assertEquals(0, newField.getMineCount());
    }
}
