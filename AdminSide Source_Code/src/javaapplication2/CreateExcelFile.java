package javaapplication2;
import  java.io.*;  
import  java.sql.*;
import  org.apache.poi.hssf.usermodel.HSSFSheet;  
import  org.apache.poi.hssf.usermodel.HSSFWorkbook; 
import  org.apache.poi.hssf.usermodel.HSSFRow;
import  org.apache.poi.hssf.usermodel.HSSFCell;  

public class CreateExcelFile{
    connecting db =new connecting();
    public  void export(String Date, String path){
try{
String filename= path ;
HSSFWorkbook hwb=new HSSFWorkbook();
HSSFSheet sheet =  hwb.createSheet("new sheet");

HSSFRow rowhead=   sheet.createRow((short)0);
rowhead.createCell((short) 0).setCellValue("PriorityNumber");
rowhead.createCell((short) 1).setCellValue("Name");
rowhead.createCell((short) 2).setCellValue("LastName");
rowhead.createCell((short) 3).setCellValue("Gender");
rowhead.createCell((short) 4).setCellValue("Gmail");
rowhead.createCell((short) 5).setCellValue("Status");
rowhead.createCell((short) 6).setCellValue("Time_Appointing");
rowhead.createCell((short) 7).setCellValue("Time_Start");
rowhead.createCell((short) 8).setCellValue("Time_Finnish");

ResultSet rs = db.dat(Date);
int i=1;
while(rs.next()){
HSSFRow row=   sheet.createRow((short)i);
row.createCell((short) 0).setCellValue(Integer.toString(rs.getInt(1)));
row.createCell((short) 1).setCellValue(rs.getString(2));
row.createCell((short) 2).setCellValue(rs.getString(3));
row.createCell((short) 3).setCellValue(rs.getString(4));
row.createCell((short) 4).setCellValue(rs.getString(6));
row.createCell((short) 5).setCellValue(rs.getString(7));
row.createCell((short) 6).setCellValue(rs.getString(8));
row.createCell((short) 7).setCellValue(rs.getString(9));
row.createCell((short) 8).setCellValue(rs.getString(1));

i++;
}
    try (FileOutputStream fileOut = new FileOutputStream(filename)) {
        hwb.write(fileOut);
    }
System.out.println("Your excel file has been generated!");

} catch ( IOException | SQLException ex ) {
    System.out.println(ex);

}
    }
}