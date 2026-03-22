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

WebUI.openBrowser(GlobalVariable.saucedemo)

WebUI.sendKeys(findTestObject('login/field_username'), findTestData('login').getValue(1, 1))

WebUI.sendKeys(findTestObject('login/field_password'), findTestData('login').getValue(2, 1))

WebUI.click(findTestObject('login/btn_submit'))

WebUI.verifyElementPresent(findTestObject('inventory/static_logo'), 0)

WebUI.click(findTestObject('inventory/btn_addToCart'))

WebUI.verifyElementPresent(findTestObject('inventory/shopping_badge'), 0)

WebUI.click(findTestObject('inventory/btn_cart'))

WebUI.verifyElementPresent(findTestObject('checkout/title_yourCart'), 0)

WebUI.click(findTestObject('checkout/btn_checkout'))

WebUI.sendKeys(findTestObject('checkout/field_firstName'), findTestData('information').getValue(1, 1))

WebUI.sendKeys(findTestObject('checkout/field_lastName'), findTestData('information').getValue(2, 1))

WebUI.sendKeys(findTestObject('checkout/field_postalCode'), findTestData('information').getValue(3, 1))

WebUI.click(findTestObject('checkout/btn_continue'))

WebUI.click(findTestObject('checkout/btn_finish'))

WebUI.click(findTestObject('checkout/btn_backHome'))

WebUI.verifyElementPresent(findTestObject('inventory/static_logo'), 0)

WebUI.closeBrowser()

