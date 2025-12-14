package utils

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable
import models.Employee

import org.apache.poi.xssf.usermodel.XSSFWorkbook

import java.math.BigDecimal
import java.nio.file.Files
import java.nio.file.Paths
import java.text.SimpleDateFormat
import groovy.json.JsonOutput
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Row

public class JsonUtil {

	private static boolean isRowEmpty(Row row) {
		row.cellIterator().every { cell ->
			cell == null || cell.toString().trim().isEmpty()
		}
	}

	static List<Employee> readEmployeeFromExcel(String excelPath, String sheetName) {
		InputStream is = Files.newInputStream(Paths.get(excelPath))
		XSSFWorkbook workbook = new XSSFWorkbook(is)
		def sheet = workbook.getSheet(sheetName)

		List<Employee> employeeList = []

		(1..sheet.lastRowNum).each { i ->
			def row = sheet.getRow(i)
			if (!row  || isRowEmpty(row)) return

				Employee emp = new Employee(
						name: row.getCell(0)?.toString(),
						position: row.getCell(1)?.toString(),
						office: row.getCell(2)?.toString(),
						age: row.getCell(3)?.numericCellValue?.intValue(),
						startDate: row.getCell(4)?.dateCellValue,
						salary: row.getCell(5)?.numericCellValue
						)
			employeeList << emp
		}

		workbook.close()
		return employeeList
	}

	static void toJson(List<Employee> list) {
		println JsonOutput.prettyPrint(JsonOutput.toJson(list))
	}

	static BigDecimal getUsdToVndRate(String excelPath) {

		InputStream is = Files.newInputStream(Paths.get(excelPath))
		XSSFWorkbook workbook = new XSSFWorkbook(is)

		def sheet = workbook.getSheet("exchange rate")

		def row = sheet.getRow(1)

		BigDecimal usd = row.getCell(0).numericCellValue
		BigDecimal vnd = row.getCell(1).numericCellValue

		workbook.close()

		return vnd / usd
	}
}
