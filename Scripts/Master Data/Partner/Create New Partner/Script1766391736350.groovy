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

WebUI.click(findTestObject('Master Data/Partner/Page_Contract Management System/span_Master-Data'))

WebUI.click(findTestObject('Master Data/Partner/Page_Contract Management System/a_Partner'))

WebUI.delay(2)

WebUI.click(findTestObject('Master Data/Partner/Create Partner/Page_Contract Management System/a_Create-Partner'))

WebUI.setText(findTestObject('Master Data/Partner/Create Partner/Page_Contract Management System/input_Name_partnername'), 
    'PT. Maju Mundur')

WebUI.setText(findTestObject('Master Data/Partner/Create Partner/Page_Contract Management System/input_Business Field_partnerbusinessfield'), 
    'Technology')

WebUI.setText(findTestObject('Master Data/Partner/Create Partner/Page_Contract Management System/textarea_Address_partneraddress'), 
    'Jakarta Utara')

WebUI.setText(findTestObject('Master Data/Partner/Create Partner/Page_Contract Management System/input_Contact_partnercontact'), 
    '081298989898')

WebUI.setText(findTestObject('Master Data/Partner/Create Partner/Page_Contract Management System/input_Email_partneremail'), 
    'sharing.katalon.1@gmail.com')

WebUI.setText(findTestObject('Master Data/Partner/Create Partner/Page_Contract Management System/input_NPWP_partnernpwp'), 
    '0934324873246')

WebUI.setText(findTestObject('Master Data/Partner/Create Partner/Page_Contract Management System/input_NIB_partnernib'), 
    '09r0924783278')

WebUI.setText(findTestObject('Master Data/Partner/Create Partner/Page_Contract Management System/input_(Optional)_partner-number'), 
    '0219877663')

WebUI.selectOptionByLabel(findTestObject('Master Data/Partner/Create Partner/Page_Contract Management System/select_Status_status'), 
    'ENABLE', false)

WebUI.delay(2)

WebUI.click(findTestObject('Master Data/Partner/Create Partner/Page_Contract Management System/button_Save'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.closeBrowser()

