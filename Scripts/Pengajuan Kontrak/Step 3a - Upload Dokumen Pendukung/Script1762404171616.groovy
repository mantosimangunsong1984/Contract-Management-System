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

WebUI.setText(findTestObject('null'), 
    'Testing Buat Kontrak Baru - DEV')

WebUI.delay(3)

WebUI.click(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/i_Edit_Kontrak-Status'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/i_Lanjut-Edit_Kontrak-Status'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.delay(3)

WebUI.click(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/button_Next'), FailureHandling.STOP_ON_FAILURE)

WebUI.delay(3)

WebUI.scrollToElement(findTestObject('null'), 
    0)

WebUI.click(findTestObject('null'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.delay(3)

WebUI.executeJavaScript('window.scrollTo(0, document.body.scrollHeight)', [])

not_run: WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Additional Doc/Page_Contract Management System/button_Upload1'), 
    FailureHandling.STOP_ON_FAILURE)

not_run: WebUI.setText(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Additional Doc/Page_Contract Management System/input_Testing Additional Docs_1'), 
    'C:\\\\Users\\\\manto.manto\\\\Downloads\\\\5mb.pdf')

not_run: WebUI.scrollToElement(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Upload Dok Template Doc From Vendor/Page_Contract Management System/button_Save_Upload_VendorDocTemplate'), 
    2)

not_run: WebUI.waitForElementClickable(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Additional Doc/Page_Contract Management System/button_Save_1-Additional-Docs'), 
    5)

not_run: WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Additional Doc/Page_Contract Management System/button_Save_1-Additional-Docs'))

WebUI.delay(5)

WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Upload Vendor CDT/Page_Contract Management System/button_Upload_vendorCDT'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Upload Vendor CDT/Page_Contract Management System/input_VendorDocTemplate'), 
    'C:\\\\Users\\\\manto.manto\\\\Downloads\\\\5mb.pdf')

WebUI.scrollToElement(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Upload Vendor CDT/Page_Contract Management System/button_Save_VendorCDT'), 
    2)

WebUI.waitForElementClickable(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Upload Vendor CDT/Page_Contract Management System/button_Save_VendorCDT'), 
    5)

WebUI.enhancedClick(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Upload Vendor CDT/Page_Contract Management System/button_Save_VendorCDT'))

WebUI.delay(5)

