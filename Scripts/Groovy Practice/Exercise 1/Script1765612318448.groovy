import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import java.nio.file.Files
import java.nio.file.Paths
import java.text.SimpleDateFormat
import groovy.json.JsonOutput
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Row

class Employee {
    String name
    String position
    String office
    Integer age
    Date startDate
    BigDecimal salary
	
	@Override
	String toString() {
		return """Employee(
  name=$name,
  position=$position,
  office=$office,
  age=$age,
  startDate=$startDate,
  salary=$salary
)"""
	}
}

def excelPath = "../../Downloads/Data.xlsx"
InputStream is = Files.newInputStream(Paths.get(excelPath))
XSSFWorkbook workbook = new XSSFWorkbook(is)

def sheet1 = workbook.getSheet("employee")

def sheet2 = workbook.getSheet("exchange rate")

List<Employee> employees = []

(1..sheet1.lastRowNum).each {
    i ->
        def row = sheet1.getRow(i)
        if (!row) return
//		row.cellIterator().each { cell ->
//			employees << new Employee(
//				name: row.getCell(0).toString(),
//				position: row.getCell(1).toString(),
//				office: row.getCell(2).toString(),
//
//				age: row.getCell(3)?.numericCellValue?.intValue(),
//				startDate: row.getCell(4)?.getDateCellValue(),
//				salary: row.getCell(5)?.numericCellValue
//		)		
//		}
//		
		row.cellIterator(){
			employees << new Employee(
				name: row.getCell(0)?.toString(),
				position: row.getCell(1)?.toString(),
				office: row.getCell(2)?.toString(),
				age: row.getCell(3)?.numericCellValue?.intValue(),
				startDate: row.getCell(4)?.dateCellValue,
				salary: row.getCell(5)?.numericCellValue
			)
		}
		
		
       
}

// Print Bradley Salary
//employees.each { emp ->
//	if (emp.name?.contains("Bradley")) {
//		println emp
//	}
//}

//employees.each { emp ->
//    println emp
//}
//
//
println JsonOutput.prettyPrint(
	JsonOutput.toJson(employees)
)