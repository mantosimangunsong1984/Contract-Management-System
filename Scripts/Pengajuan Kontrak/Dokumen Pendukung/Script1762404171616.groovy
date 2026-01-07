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

WebUI.setText(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/input_Cari_Status-Kontrak'), 
    'Testing pembuatan kontrak baru')

WebUI.click(findTestObject('null'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('null'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.delay(3)

WebUI.click(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/button_Next'), FailureHandling.STOP_ON_FAILURE)

WebUI.delay(3)

WebUI.scrollToElement(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/button_Next'), 0)

WebUI.click(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/button_Next'), FailureHandling.STOP_ON_FAILURE)

WebUI.delay(3)

not_run: WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Page_Contract Management System/button_Upload_Test-1'), 
    FailureHandling.STOP_ON_FAILURE)

not_run: WebUI.setText(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Page_Contract Management System/input_Test 1_ChooseFile'), 
    'C:\\\\Users\\\\manto.manto\\\\Downloads\\\\5mb.pdf')

not_run: WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Page_Contract Management System/button_SIMPAN_Upload-Dok-baru'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.executeJavaScript('window.scrollTo(0, document.body.scrollHeight)', [])

not_run: WebUI.scrollToElement(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Add-Document-from-Vendor/Page_Contract Management System/button_Add-Doc-from-Vendor'), 
    3)

not_run: WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Add-Document-from-Vendor/Page_Contract Management System/i_Add-Doc-Temp-Dok-Fr-Vendor'), 
    FailureHandling.STOP_ON_FAILURE)

not_run: WebUI.setText(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Add-Document-from-Vendor/Page_Contract Management System/input_Judul-Dok_Add-Doc-fr-Vendor'), 
    'Testing Buat Dok From Vendor Rev 2')

not_run: WebUI.selectOptionByLabel(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Add-Document-from-Vendor/Page_Contract Management System/select_Tipe File_typeDocument'), 
    'pdf', false)

not_run: WebUI.scrollToElement(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Add-Document-from-Vendor/Page_Contract Management System/button_File Type_btn btn-success btnForm'), 
    2)

not_run: WebUI.waitForElementClickable(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Add-Document-from-Vendor/Page_Contract Management System/button_File Type_btn btn-success btnForm'), 
    2)

not_run: WebUI.enhancedClick(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Add-Document-from-Vendor/Page_Contract Management System/button_File Type_btn btn-success btnForm'))

WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Upload Dok Template Doc From Vendor/Page_Contract Management System/button_Upload_Temp-Doc-Fr-Vendor'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Upload Dok Template Doc From Vendor/Page_Contract Management System/input_File_Upload_Temp-Doc-Fr-Vendor'), 
    'C:\\\\Users\\\\manto.manto\\\\Downloads\\\\5mb.pdf')

WebUI.scrollToElement(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Upload Dok Template Doc From Vendor/Page_Contract Management System/button_Save_Upload_VendorDocTemplate'), 
    2)

WebUI.waitForElementClickable(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Upload Dok Template Doc From Vendor/Page_Contract Management System/button_Save_Upload_VendorDocTemplate'), 
    5)

WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Upload Dok Template Doc From Vendor/Page_Contract Management System/button_Save_Upload_VendorDocTemplate'))

WebUI.delay(5)

WebUI.refresh(FailureHandling.STOP_ON_FAILURE)

not_run: WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Upload Dok Template Doc From Vendor/Page_Contract Management System/button_Next-Dokumen-Pendukung'), 
    FailureHandling.STOP_ON_FAILURE)

