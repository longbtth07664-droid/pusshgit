import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class kiemtratuoiTest {
    kiemtratuoi ktra = new kiemtratuoi();
    @BeforeEach
    public void setup(){
        ktra = new kiemtratuoi();
    }
    @Test
    public void HL_tuoi18(){
        assertTrue(ktra.kiemtratuoi(18));
    }
    @Test
    public void HL_tuoi19(){
        assertTrue(ktra.kiemtratuoi(19));
    }
    @Test
    public void HL_tuoi60(){
        assertTrue(ktra.kiemtratuoi(60));
    }
    @Test
    public void KHL_tuoi17(){
        assertThrows(IllegalArgumentException.class, () -> ktra.kiemtratuoi(17));
    }
    @Test
    public void KHL_tuoi61(){
        assertThrows(IllegalArgumentException.class,() -> ktra.kiemtratuoi(61));
    }


}