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

WebUI.callTestCase(findTestCase('Login/Login Legal Dept'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Contract Review And Drafting/Page_Contract Management System/span_contract-review-drafting'))

WebUI.setText(findTestObject('Contract Review And Drafting/Page_Contract Management System/input_Search_Data'), 'Coba buat kontrak baru')

WebUI.click(findTestObject('Contract Review And Drafting/WFLC-1 (Setelah User Selesai Buat Kontrak)/Page_Contract Management System/i_Process_WFLC-1'))

WebUI.delay(3)

WebUI.selectOptionByLabel(findTestObject('Contract Review And Drafting/Menunggu Finalisasi Kontrak/Page_Contract Management System/select_Signer_contractsigntype'), 
    'Vendor signs first', false)

WebUI.delay(3)

WebUI.selectOptionByLabel(findTestObject('Contract Review And Drafting/Menunggu Finalisasi Kontrak/Page_Contract Management System/select_Initials -Signature'), 
    'Initials and Wet Signature', false)

WebUI.delay(3)

WebUI.click(findTestObject('Contract Review And Drafting/Menunggu Finalisasi Kontrak/Page_Contract Management System/button_Finalization'))

WebUI.setText(findTestObject('Contract Review And Drafting/Menunggu Finalisasi Kontrak/Page_Contract Management System/input_contract_number_mmsgi'), 
    'MMSGI_001_99')

WebUI.setText(findTestObject('Contract Review And Drafting/Menunggu Finalisasi Kontrak/Page_Contract Management System/input_contract_number_vendor'), 
    'Vendor_099787')

WebUI.click(findTestObject('Contract Review And Drafting/Menunggu Finalisasi Kontrak/Page_Contract Management System/button_Save_ContractNumberData'))

WebUI.click(findTestObject('Contract Review And Drafting/Menunggu Finalisasi Kontrak/Page_Contract Management System/button_Yes,Save-and-Finalize_Kontrak'))

WebUI.delay(3)

WebUI.takeFullPageScreenshot()

WebUI.delay(3)

WebUI.closeBrowser()

