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

WebUI.callTestCase(findTestCase('Login/Login User MMSGI - Manto'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Pengajuan Kontrak/Page_Contract Management System/span_Pengajuan-Kontrak'))

WebUI.click(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/a_Buat-Kontrak-Baru'))

WebUI.setText(findTestObject('Pengajuan Kontrak/Buat Kontrak Baru/Page_Contract Management System/input__contractpurpose'), 
    'Coba buat kontrak baru')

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

WebUI.delay(3)

WebUI.setText(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/Input_Data-Vendor'), 'PT. MAJU MUNDUR SEJAHTERA')

WebUI.setText(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/Input_ScopeOfWork'), 'PEMBUATAN APLIKASI MMSGI')

WebUI.setText(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/Input_TermOfPayment'), '30 HARI')

WebUI.setText(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/Input_Spesifikasi-Barang-Jasa'), 
    'JASA PEMBUATAN APLIKASI ')

WebUI.click(findTestObject('Pengajuan Kontrak/Konten Kontrak/Page_Contract Management System/button_Simpan-Draft'), FailureHandling.STOP_ON_FAILURE)

WebUI.takeFullPageScreenshot()

WebUI.click(findTestObject('Pengajuan Kontrak/Konten Kontrak/Konten Kontrak Baru/Page_Contract Management System/button_Next-to-SupportingDocument'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.delay(3)

WebUI.executeJavaScript('window.scrollTo(0, document.body.scrollHeight)', [])

WebUI.waitForElementVisible(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Doc Required/Page_Contract Management System/button_upload_Doc-Required-1'), 
    3)

not_run: WebUI.uploadFile(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Doc Required/Page_Contract Management System/button_upload_Doc-Required-1'), 
    'C:\\\\Users\\\\manto.manto\\\\Downloads\\\\Test-Dok.pdf')

WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Doc Required/Page_Contract Management System/button_upload_Doc-Required-1'), 
    FailureHandling.STOP_ON_FAILURE)

'MANUAL IMPORT DATA PDF'
WebUI.delay(15)

WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Doc Required/Page_Contract Management System/button_upload_doc-Required-2'), 
    FailureHandling.STOP_ON_FAILURE)

'MANUAL IMPORT DATA DOC'
WebUI.delay(15)

WebUI.click(findTestObject('Pengajuan Kontrak/Dokumen Pendukung/Button NEXT/Page_Contract Management System/button_Next-to-setup-matrix'))

'Set Up Matrix Legal'
WebUI.delay(10)

'Set Up Matrix User/Company'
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

WebUI.closeBrowser()

