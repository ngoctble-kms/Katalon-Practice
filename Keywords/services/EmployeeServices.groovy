package services

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static org.assertj.core.api.InstanceOfAssertFactories.map

import java.text.SimpleDateFormat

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

import constant.CommonConstant
import internal.GlobalVariable
import models.Employee

public class EmployeeServices {
	public List<Employee> getSalaryByName(List<Employee> list, String name){
		//		list.each { e ->
		//			if (e.name.contains(name)) {
		//				println("${e.name}'s salary: ${e.salary}")
		//			}
		//		}
		return list.findAll{ e ->
			e.name.contains(name)
		}
	}

	public List<Employee> salaryGreaterThan(List<Employee> list, int num) {
		//		List<Employee> salaryGreater = []
		//		list.each { e->
		//			if(e.salary > num) {
		//				salaryGreater << e
		//			}
		//		}
		//		return salaryGreater
		return list.findAll{ e ->
			e.salary > num
		}
	}

	public List<Employee> topNFromOffice(List<Employee> list, int n, String office){
		return list.findAll{ e ->
			e.office == office
		}.take(n)
	}

	public List<Employee> youngerThanOrEqualTo(List<Employee> list, int age){
		return list.findAll{ e ->
			e.age <= age
		}
	}

	public List<Employee> ageContainsNum (List<Employee> list, String num){
		return list.findAll{ e ->
			e.age.toString().contains(num)
		}
	}

	public List<Employee> startDateFromAndOnwards(List<Employee> list, String date){
		def sdf = new SimpleDateFormat(CommonConstant.DATE_PATTERN_MM_DD_YYYY)
		def fromDate = sdf.parse(date)
		return list.findAll{ e ->
			e.startDate >= fromDate
		}
	}

	public List<Employee> getEmpByPositionAndSalaryBelow(List<Employee> list, String[] posFilter, BigDecimal rate, BigDecimal salaryVND){
		return list.findAll{ e ->
			e.position in posFilter &&  e.salary*rate < salaryVND
		}
	}
}
