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

WebUI.delay(2)

WebUI.click(findTestObject('Master Data/File Category/Page_Contract Management System/span_master-Data'))

WebUI.click(findTestObject('Master Data/File Category/Page_Contract Management System/a_File-Category'))

WebUI.delay(2)

WebUI.click(findTestObject('Master Data/File Category/Create Category FIle/Page_Contract Management System/button_CreateCategoryFiles'))

WebUI.setText(findTestObject('Master Data/File Category/Create Category FIle/Page_Contract Management System/input_Category Name (ID)_filescategoryname'), 
    'File Category Staging')

WebUI.setText(findTestObject('Master Data/File Category/Create Category FIle/Page_Contract Management System/input_Category Name (EN)_filescategorynameeng'), 
    'Kategori File di Staging')

WebUI.setText(findTestObject('Master Data/File Category/Create Category FIle/Page_Contract Management System/textarea_Category Description_filescategorydesc'), 
    'Kategori File di Staging untuk keperluan testing saja')

WebUI.click(findTestObject('Master Data/File Category/Create Category FIle/Page_Contract Management System/button_Save'))

WebUI.takeFullPageScreenshot()

WebUI.delay(2)

WebUI.closeBrowser()

