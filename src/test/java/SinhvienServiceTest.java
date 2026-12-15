import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhvienServiceTest {
    SinhvienService service = new SinhvienService();
    @BeforeEach
    public void setup(){
        service= new SinhvienService();
        service.themsv(new SinhVien("sv1","long",19,9,1,"IT"));
    }
    @Test
    public void HL_bien0(){
        SinhVien svmoi = new SinhVien("sv1","long",19,9,1,"IT");
        assertTrue(service.suasv(svmoi));
    }
    @Test
    public void HLbien10(){
        SinhVien svmoi = new SinhVien("sv1","long",19,10,1,"IT");
        assertTrue(service.suasv(svmoi));
    }
    @Test
    public void HL_bien2(){
        SinhVien svmoi = new SinhVien("sv1","long",19,2,1,"IT");
        assertTrue(service.suasv(svmoi));
    }
    @Test
    public void KHL_bienam(){
        SinhVien svmoi = new SinhVien("sv1","long",19,-1,1,"IT");
        assertThrows(IllegalArgumentException.class,() -> service.suasv(svmoi));
    }
    @Test
    public void KHl_bien11(){
        SinhVien svmoi = new SinhVien("sv1","long",19,11,1,"IT");
        assertThrows(IllegalArgumentException.class,() -> service.suasv(svmoi));
    }


}