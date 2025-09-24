package com.e2etests.automation.page_objects;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.e2etests.automation.utils.ExcelUtils;
public class BulkLoginManagerPage {

	private AuthentificationPage authPage = new AuthentificationPage();
	private BufferedWriter csvWriter;

	public BulkLoginManagerPage(String csvPath) throws IOException {
		csvWriter = new BufferedWriter(new FileWriter(csvPath, true));
		// écrire l'entête si fichier vide
		if (new java.io.File(csvPath).length() == 0) {
			csvWriter.write("row,email,status");
			csvWriter.newLine();
			csvWriter.flush();
		}
	}

	public void loginUsersInRange(String excelPath, String sheetName, int start, int end) throws Exception {
		ExcelUtils.setExcelFile(excelPath, sheetName);

		int rowCount = ExcelUtils.getRowCount();
		int colCount = ExcelUtils.getColumnCount();

		// détecter email & password
		int emailCol = -1, pwdCol = -1;
		for (int col = 0; col < colCount; col++) {
			String header = ExcelUtils.getCellData(0, col).trim().toLowerCase();
			if (header.contains("email"))
				emailCol = col;
			if (header.contains("password") || header.contains("pwd"))
				pwdCol = col;
		}
		if (emailCol == -1 || pwdCol == -1)
			throw new Exception("❌ Colonnes email/password introuvables");

		List<String> failedUsers = new ArrayList<>();

		for (int i = start; i <= end && i <= rowCount; i++) {
			try {
				String email = ExcelUtils.getCellData(i, emailCol);
				String pwd = ExcelUtils.getCellData(i, pwdCol);

				if (email == null || email.isEmpty() || pwd == null || pwd.isEmpty()) {
					logToCsv(i, email, "MISSING DATA");
					continue;
				}

				authPage.login(email, pwd);
				new ProductsPage().waitForProductsToBeVisible();

				logToCsv(i, email, "PASSED");
				authPage.forceLogout();

			} catch (Exception e) {
				String failedEmail = ExcelUtils.getCellData(i, emailCol);
				logToCsv(i, failedEmail, "FAILED");
				failedUsers.add(failedEmail);
				authPage.forceLogout();
			}
		}

		csvWriter.flush(); // s'assurer que tout est écrit
		System.out.println("⚠️ Tests échoués: " + failedUsers.size());
	}

	private void logToCsv(int row, String email, String status) throws IOException {
		csvWriter.write(row + "," + email + "," + status);
		csvWriter.newLine();
		csvWriter.flush();
	}

	public void closeCsv() throws IOException {
		if (csvWriter != null)
			csvWriter.close();
	}
}
