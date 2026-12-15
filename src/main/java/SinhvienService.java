import java.util.ArrayList;
import java.util.List;

public class SinhvienService {
    List<SinhVien> dssv = new ArrayList<>();
    public void Validate(SinhVien sv){
        if(sv==null){
            throw new IllegalArgumentException("sv trong");

        }if(sv.getMa()==null||sv.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("ma trong");
        }if(sv.getTen()==null||sv.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("ten trong");
        }if(sv.getChuyennnganh()==null||sv.getChuyennnganh().trim().isEmpty()){
            throw new IllegalArgumentException("chuyen nganh trong");
        }if(sv.getDiemtb()<0||sv.getDiemtb()>10){
            throw new IllegalArgumentException("diem khong hop le");
        }
    }
    public boolean themsv(SinhVien sv){
        Validate(sv);
        for(SinhVien ex: dssv){
            if(ex.getMa().equals(sv.getMa())){
                throw new IllegalArgumentException("ma trung");
            }

        }
        dssv.add(sv);
        return true;
    }
    public boolean suasv(SinhVien sv){
        Validate(sv);
        for(SinhVien ex : dssv){
            if(ex.getMa().equals(sv.getMa())){
                ex.setTen(sv.getTen());
                ex.setTuoi(sv.getTuoi());
                ex.setChuyennnganh(sv.getChuyennnganh());
                ex.setDiemtb(sv.getDiemtb());
                ex.setChuyennnganh(sv.getChuyennnganh());
                return true;
            }
        }
        throw new IllegalArgumentException("ma khong ton tai");
    }
}
