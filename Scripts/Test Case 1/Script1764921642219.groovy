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
import internal.GlobalVariable

import org.openqa.selenium.By
import org.openqa.selenium.By.ByXPath
import org.openqa.selenium.Keys as Keys

//Step 1: Launch browser
WebUI.openBrowser('http://automationexercise.com')

//Step 2: Navigate to the url
////WebUI.navigateToUrl('http://automationexercise.com')

//Step 3: Verify that home page is visible successfully
WebUI.verifyElementVisible(findTestObject('Object Repository/Home Page/slider'))

//Step 4: Click on 'Signup / Login' button
WebUI.click(findTestObject('Object Repository/Home Page/loginBtn'))

//Step 5: Verify 'Login to your account' is visible
WebUI.verifyElementVisible(findTestObject('Object Repository/Login Page/label_Login'))

//Step 6: Enter incorrect email address and password
//input email
WebUI.setText(findTestObject('Object Repository/Login Page/input_Login Email'), 'test@gmail.com')
//input password
WebUI.setEncryptedText(findTestObject('Object Repository/Login Page/input_Password'), '8SQVv/p9jVScEs4/2CZsLw==')

//Step 7: Click 'login' button
WebUI.click(findTestObject('Object Repository/Login Page/button_Login'))

//Step 8: Verify error 'Your email or password is incorrect!' is visible
WebUI.verifyElementVisible(findTestObject('Object Repository/Login Page/label_Login Fail'))

WebUI.closeBrowser()

//@TearDown
//def onFaillure() {
//	WebUI.closeBrowser()
//}
