public class kiemtratuoi {
    public boolean kiemtratuoi(int tuoi){
        if(tuoi<18||tuoi>60){
            throw new IllegalArgumentException("tuoi khong hop le");
        }
        return true;
    }
}
