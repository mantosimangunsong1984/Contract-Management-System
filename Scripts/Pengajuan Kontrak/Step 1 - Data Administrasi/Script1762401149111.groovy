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

WebUI.click(findTestObject('Pengajuan Kontrak/Page_Contract Management System/span_Pengajuan-Kontrak'))

WebUI.click(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/a_Buat-Kontrak-Baru'))

WebUI.setText(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/input__contractpurpose'), 
    'Testing Create New Contract')

WebUI.click(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/span_-- Pilih partner --_select2-selection__arrow'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/input_select-partner'), 
    'PT. KAKA SEJAHTERA')

WebUI.delay(2, FailureHandling.STOP_ON_FAILURE)

WebUI.sendKeys(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/input_select-partner'), 
    Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/span_-- Choose Entity --_select2-selection__arrow'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/input_Entity'), 'MMSGI')

WebUI.delay(2, FailureHandling.STOP_ON_FAILURE)

WebUI.sendKeys(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/input_Entity'), Keys.chord(
        Keys.ENTER))

WebUI.delay(5, FailureHandling.STOP_ON_FAILURE)

WebUI.selectOptionByLabel(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/select_contract-type'), 
    'KMS', false)

WebUI.setText(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/input_contract-value'), 
    '100000', FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/input_endDate-kontrak-2'), 
    '31/12/2025', FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/input_startDate-kontrak_2'), 
    '01/12/2025', FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/input_Signer-Division'), 
    'IT', FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/input_Signer-Name'), 'Manto', 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/button_Save-Draft'))

WebUI.takeFullPageScreenshot()

WebUI.click(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/button_Next'))

