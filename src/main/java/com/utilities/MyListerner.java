package com.utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.Base.BaseClass;

public class MyListerner extends BaseClass implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test Case Execution is started "+result.getName());
	}
	@Override
	public void onTestSuccess(ITestResult result) {
     System.out.println("Test case passed "+result.getName());
	}
	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test case failed "+result.getName());
		String path=System.getProperty("user.dir")+"/target/"+result.getName()+".png";
		TakesScreenshot tks=(TakesScreenshot)driver;
		File source =tks.getScreenshotAs(OutputType.FILE);
		File target= new File(path);
		
		try {
			FileUtils.copyFile(source, target);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test case Skipped "+result.getName());
	}
	@Override
	public void onFinish(ITestContext context) {
		System.out.println("All Test case execution is finished");
	}
	
	
}
