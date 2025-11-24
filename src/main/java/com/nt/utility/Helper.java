package com.nt.utility;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;

import com.nt.entity.EmployeeExcel;

public class Helper {

	public static boolean checkExcel(MultipartFile file) {
		
		return file.getContentType().equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
		
	}
	
	public static List<EmployeeExcel> execelStoreIntoDB(InputStream io) throws IOException {
		
		List<EmployeeExcel> list = new ArrayList<>();
		
		Set<String> unique = new HashSet<>();
		
		XSSFWorkbook work = new XSSFWorkbook(io);
		
		XSSFSheet sheetAt = work.getSheetAt(0);
		
		Iterator<Row> iteratorRows = sheetAt.iterator();
		
		if(iteratorRows.hasNext()) {
			iteratorRows.next();
		}
		
		while(iteratorRows.hasNext()) {
			
			Row iteratorRow = iteratorRows.next();
			
			Iterator<Cell> iteratorCells = iteratorRow.iterator();
			
			EmployeeExcel empExcelFile = new EmployeeExcel();
			
			while((iteratorCells.hasNext())) {
				
				Cell cell = iteratorCells.next();
				
				switch (cell.getColumnIndex()) {
				
				case 0:
					empExcelFile.setEmp_id(cell.getStringCellValue());
					
					break;
                 
				case 1:
					empExcelFile.setName(cell.getStringCellValue());
					
					break;
					
				case 2:
					empExcelFile.setDepart(cell.getStringCellValue());
					
					break;
				case 3:
					empExcelFile.setSalary(cell.getNumericCellValue());
					
					break;
				case 4:
					empExcelFile.setExperience_years(cell.getNumericCellValue());
					
					break;
					
				
				default:
					break;
				}
				
				if(unique.add(empExcelFile.getEmp_id())) {
					list.add(empExcelFile);
				}
			}
		}
		
		return list;
		
	}
}
