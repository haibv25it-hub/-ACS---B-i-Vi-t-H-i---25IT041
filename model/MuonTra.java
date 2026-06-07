package model;

import java.util.Date;

public class MuonTra {
    private String maMuon;
    private String maDocGia;
    private String maSach;
    private Date ngayMuon;
    private Date ngayHenTra;
    private Date ngayTra;
    private String tinhTrang;
    private double tienPhat;

    public MuonTra() {}

    public MuonTra(String maMuon, String maDocGia, String maSach, Date ngayMuon,
                   Date ngayHenTra, Date ngayTra, String tinhTrang, double tienPhat) {
        this.maMuon = maMuon;
        this.maDocGia = maDocGia;
        this.maSach = maSach;
        this.ngayMuon = ngayMuon;
        this.ngayHenTra = ngayHenTra;
        this.ngayTra = ngayTra;
        this.tinhTrang = tinhTrang;
        this.tienPhat = tienPhat;
    }

    // Getters and Setters
    public String getMaMuon() { return maMuon; }
    public void setMaMuon(String maMuon) { this.maMuon = maMuon; }

    public String getMaDocGia() { return maDocGia; }
    public void setMaDocGia(String maDocGia) { this.maDocGia = maDocGia; }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public Date getNgayMuon() { return ngayMuon; }
    public void setNgayMuon(Date ngayMuon) { this.ngayMuon = ngayMuon; }

    public Date getNgayHenTra() { return ngayHenTra; }
    public void setNgayHenTra(Date ngayHenTra) { this.ngayHenTra = ngayHenTra; }

    public Date getNgayTra() { return ngayTra; }
    public void setNgayTra(Date ngayTra) { this.ngayTra = ngayTra; }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) { this.tinhTrang = tinhTrang; }

    public double getTienPhat() { return tienPhat; }
    public void setTienPhat(double tienPhat) { this.tienPhat = tienPhat; }
}
