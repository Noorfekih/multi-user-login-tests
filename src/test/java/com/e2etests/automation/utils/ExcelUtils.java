package com.e2etests.automation.utils;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	private static XSSFSheet ExcelWSheet;
	private static XSSFWorkbook ExcelWBook;
	private static XSSFCell Cell;
	/**
	 * This method is to set the File path and to open the Excel file, Pass Excel
	 * Path and Sheetname as Arguments to this method
	 */

	public static void setExcelFile(String Path, String SheetName) throws Exception {

		try {

			// Open the Excel file

			FileInputStream ExcelFile = new FileInputStream(Path);

			// Access the required test data sheet

			ExcelWBook = new XSSFWorkbook(ExcelFile);

			ExcelWSheet = ExcelWBook.getSheet(SheetName);

		} catch (Exception e) {

			throw (e);

		}

	}

	// This method is to read the test data from the Excel cell, in this we are
	// passing parameters as Row num and Col num

	public static String getCellData(int RowNum, int ColNum) throws Exception {

		try {
			Cell = ExcelWSheet.getRow(RowNum).getCell(ColNum);

			switch (Cell.getCellType()) {
			case STRING:
				return Cell.getStringCellValue();

			case NUMERIC:
				// If numeric, convert to String
				return String.valueOf((long) Cell.getNumericCellValue());

			case BOOLEAN:
				return String.valueOf(Cell.getBooleanCellValue());

			case BLANK:
				return "";

			default:
				return "";
			}

		} catch (Exception e) {
			return "";
		}

	}

	public static int getRowCount() throws Exception {
		if (ExcelWSheet == null) {
			throw new Exception("Excel sheet not initialized. Check file path and sheet name.");
		}
		return ExcelWSheet.getLastRowNum();
	}

	

	public static int getColumnCount() throws Exception {
		if (ExcelWSheet == null) {
			throw new Exception("Excel sheet not initialized. Check file path and sheet name.");
		}
		return ExcelWSheet.getRow(0).getLastCellNum(); // nb colonnes dans l'entête
	}
}
