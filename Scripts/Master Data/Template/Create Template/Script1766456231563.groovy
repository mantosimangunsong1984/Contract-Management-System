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

WebUI.callTestCase(findTestCase('Login/Login Positive - Admin'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Master Data/Template/Page_Contract Management System/span_Master-Data'))

WebUI.click(findTestObject('Master Data/Template/Page_Contract Management System/a_Template'))

WebUI.delay(2)

WebUI.click(findTestObject('Master Data/Template/Create Template/Page_Contract Management System/a_Create-Template'))

WebUI.delay(2)

WebUI.setText(findTestObject('Master Data/Template/Create Template/Page_Contract Management System/input_Template Name (ID)_templatename'), 
    'Kontrak Perpanjangan')

WebUI.setText(findTestObject('Master Data/Template/Create Template/Page_Contract Management System/input_Template Name (EN)_templatenameeng'), 
    'Extending Contract')

WebUI.click(findTestObject('Master Data/Template/Create Template/Page_Contract Management System/span_Status_select2-status-container'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Master Data/Template/Create Template/Page_Contract Management System/input_Status_Select'), 
    'ENABLE')

WebUI.sendKeys(findTestObject('Master Data/Template/Create Template/Page_Contract Management System/input_Status_Select'), 
    Keys.chord(Keys.ENTER))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

