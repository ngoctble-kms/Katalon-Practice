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
import org.apache.poi.xssf.usermodel.XSSFWorkbook as XSSFWorkbook
import java.nio.file.Files as Files
import java.nio.file.Paths as Paths
import java.text.SimpleDateFormat as SimpleDateFormat
import groovy.json.JsonOutput as JsonOutput
import models.Employee as Employee
import services.EmployeeServices as EmployeeServices
import services.ExchangeServices as ExchangeServices
import utils.JsonUtil as JsonUtil
import org.apache.poi.ss.usermodel.CellType as CellType
import org.apache.poi.ss.usermodel.Row as Row


def excelPath = '../../Downloads/Data.xlsx'

String sheet1 = 'employee'
String sheet2 ='exchange rate'

List<Employee> employeeList = JsonUtil.readEmployeeFromExcel(excelPath, sheet1)
BigDecimal rate = JsonUtil.getUsdToVndRate(excelPath)

EmployeeServices empService = new EmployeeServices()
ExchangeServices exchService = new ExchangeServices()

//// Print Bradley Salary
def cau1 = empService.getSalaryByName(employeeList, 'Bradley')
println("Bradley's Salary")
JsonUtil.toJson(cau1)


////People with Salary > $400
List<Employee> cau2 = empService.salaryGreaterThan(employeeList, 400)
println("People with Salary > 400")
JsonUtil.toJson(cau2)


////First 3 people with office in Tokyo
List<Employee> cau3 = empService.topNFromOffice(employeeList, 3, "Tokyo")
println("First 3 people with office in Tokyo")
JsonUtil.toJson(cau3)


////People <= 40 years old
List<Employee> cau4 = empService.youngerThanOrEqualTo(employeeList, 40)
println("People <= 40 years old")
JsonUtil.toJson(cau4)


////People with the number 3 in their age
List<Employee> cau5 = empService.ageContainsNum(employeeList, "3")
println("People with the number 3 in their age")
JsonUtil.toJson(cau5)


////People with start date from 1/1/2011 onwards
List<Employee> cau6 = empService.startDateFromAndOnwards(employeeList, "1/1/2011")
println("People with start date from 1/1/2011 onwards")
JsonUtil.toJson(cau6)


////People with position as Accountant or Software Engineer and salary < 5 million VND
String[] posFilter = ["Accountant", "Software Engineer"]
List<Employee> cau7 = empService.getEmpByPositionAndSalaryBelow(employeeList, posFilter, rate, 5000000)
println("People with position as Accountant or Software Engineer and salary < 5 million VND")
JsonUtil.toJson(cau7)

