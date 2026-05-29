package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	private static ExtentReports extents;

	public static ExtentReports getInstance() {
		if (extents == null) {
			ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/ExtentReport.html");
			extents = new ExtentReports();
			extents.attachReporter(reporter);
		}
		return extents;
	}
}
