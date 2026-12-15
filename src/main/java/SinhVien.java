public class SinhVien {
    private String ma;
    private String ten;
    private  int tuoi;
    private float diemtb;
    private int hocky;
    private String chuyennnganh;

    public SinhVien(String ma, String ten, int tuoi, float diemtb, int hocky, String chuyennnganh) {
        this.ma = ma;
        this.ten = ten;
        this.tuoi = tuoi;
        this.diemtb = diemtb;
        this.hocky = hocky;
        this.chuyennnganh = chuyennnganh;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public float getDiemtb() {
        return diemtb;
    }

    public void setDiemtb(float diemtb) {
        this.diemtb = diemtb;
    }

    public int getHocky() {
        return hocky;
    }

    public void setHocky(int hocky) {
        this.hocky = hocky;
    }

    public String getChuyennnganh() {
        return chuyennnganh;
    }

    public void setChuyennnganh(String chuyennnganh) {
        this.chuyennnganh = chuyennnganh;
    }
}
