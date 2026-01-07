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
import java.util.Arrays as Arrays

WebUI.callTestCase(findTestCase('Login/Login Positive - Admin'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Pengajuan Kontrak/Page_Contract Management System/span_Pengajuan-Kontrak'))

WebUI.click(findTestObject('Pengajuan Kontrak/Page_Contract Management System/a_Status-Kontrak'))

WebUI.setText(findTestObject('Pengajuan Kontrak/Konten Kontrak/Konten Kontrak Baru/Page_Contract Management System/input_Search_form-contract-status'), 
    'Testing Create New Contract')

WebUI.delay(3)

WebUI.click(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/i_Edit_Kontrak-Status'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/i_Lanjut-Edit_Kontrak-Status'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.delay(3)

WebUI.click(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/button_Next'), FailureHandling.STOP_ON_FAILURE)

WebUI.delay(3)

WebUI.scrollToElement(findTestObject('Pengajuan Kontrak/Konten Kontrak/Konten Kontrak Baru/Page_Contract Management System/button_Next-to-SupportingDocument'), 
    0)

WebUI.click(findTestObject('Pengajuan Kontrak/Konten Kontrak/Konten Kontrak Baru/Page_Contract Management System/button_Next-to-SupportingDocument'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.delay(3)

WebUI.executeJavaScript('window.scrollTo(0, document.body.scrollHeight)', [])

WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Button NEXT/Page_Contract Management System/button_Next-to-setup-matrix'))

'Manual Set Up Matrix Legal'
WebUI.delay(10)

'Manual Set Up Matrix User/Company'
WebUI.delay(10)

WebUI.scrollToElement(findTestObject('Pengajuan Kontrak/Setup Matrix/Page_Contract Management System/i_Next_to-preview'), 
    3)

WebUI.click(findTestObject('Pengajuan Kontrak/Setup Matrix/Page_Contract Management System/i_Next_to-preview'))

WebUI.takeFullPageScreenshot()

WebUI.click(findTestObject('Pengajuan Kontrak/Preview Kontrak/Page_Contract Management System/button_Submit_Contract'))

WebUI.delay(3)

WebUI.click(findTestObject('Pengajuan Kontrak/Preview Kontrak/Page_Contract Management System/i_Continue_Submit-Contract'))

WebUI.delay(3)

WebUI.takeFullPageScreenshot()

WebUI.click(findTestObject('Pengajuan Kontrak/Preview Kontrak/Page_Contract Management System/i_Done_Create-Contract'))

WebUI.delay(3)

