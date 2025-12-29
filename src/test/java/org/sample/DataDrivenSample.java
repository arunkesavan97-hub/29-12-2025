package org.sample;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDrivenSample {

	 public static void main(String[] args) throws IOException {
		//to locate file where we have to create
		 File file=new File("C:\\New\\Book2.xlsx");
		 
	  Workbook book=new XSSFWorkbook();
	  
	  Sheet sheet = book.createSheet("List");
	  
	  Row row = sheet.createRow(6);
		
	  Cell cell = row.createCell(5);
	  
	  cell.setCellValue("Dale steyn");
	  
	  FileOutputStream out=new FileOutputStream(file);
	  
	  book.write(out);
		}
	}
	
		 
		 
		 
		 
