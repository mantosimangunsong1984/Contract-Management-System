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

WebUI.click(findTestObject('Master Data/Type/Page_Contract Management System/span_Master-Data'))

WebUI.click(findTestObject('Master Data/Type/Page_Contract Management System/a_Type'))

WebUI.delay(2)

WebUI.click(findTestObject('Master Data/Type/Create Type/Page_Contract Management System/a_Create-Type'))

WebUI.setText(findTestObject('Master Data/Type/Create Type/Page_Contract Management System/input_TypeName'), 'Test Type QC')

WebUI.setText(findTestObject('Master Data/Type/Create Type/Page_Contract Management System/textarea_TypeDescription'), 'Test Contract Type')

WebUI.selectOptionByLabel(findTestObject('Master Data/Type/Create Type/Page_Contract Management System/select_Status_status'), 
    'ENABLE', false)

WebUI.click(findTestObject('Master Data/Type/Create Type/Page_Contract Management System/button_Save'), FailureHandling.STOP_ON_FAILURE)

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

