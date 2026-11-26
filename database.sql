CREATE DATABASE QuanLySinhVien;
GO
USE QuanLySinhVien;
GO

CREATE TABLE Lop (
    MaLop VARCHAR(15) PRIMARY KEY,
    TenLop NVARCHAR(100) NOT NULL,
    Khoa NVARCHAR(100)
);

CREATE TABLE SinhVien (
    MaSV VARCHAR(15) PRIMARY KEY,
    HoTen NVARCHAR(100) NOT NULL,
    NgaySinh DATE,
    GioiTinh NVARCHAR(10),
    DiaChi NVARCHAR(200),
    SDT VARCHAR(15),
    MaLop VARCHAR(15),
    CONSTRAINT FK_SinhVien_Lop FOREIGN KEY (MaLop) REFERENCES Lop(MaLop)
);

INSERT INTO Lop(MaLop,TenLop,Khoa) VALUES
('CNTT01',N'Công nghệ thông tin 01',N'Công nghệ thông tin'),
('CNTT02',N'Công nghệ thông tin 02',N'Công nghệ thông tin');

INSERT INTO SinhVien(MaSV,HoTen,NgaySinh,GioiTinh,DiaChi,SDT,MaLop) VALUES
('SV001',N'Nguyễn Văn An','2005-01-15',N'Nam',N'Hà Nội','0900000001','CNTT01'),
('SV002',N'Trần Thị Bình','2005-05-20',N'Nữ',N'Hà Nội','0900000002','CNTT01'),
('SV003',N'Lê Văn Cường','2004-11-03',N'Nam',N'Bắc Ninh','0900000003','CNTT02');
GO
