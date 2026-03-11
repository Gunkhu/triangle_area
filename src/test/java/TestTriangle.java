import org.testng.Assert;
import org.testng.annotations.Test;

import com.example.Triangle;

public class TestTriangle {
    @Test
    public void testcalcArea_30_35_525(){
        //Assert.assertTrue(true);
        double actual = Triangle.calcArea(30, 35);
        double expected = 525.0;
        Assert.assertEquals(actual, expected);
    }
    
    @Test
    public void testcalcArea_130_135_8775(){
        double actual = Triangle.calcArea(130, 135);
        double expected = 8775.0;
        Assert.assertEquals(actual, expected);        
    }
}
