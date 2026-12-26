package org.bitbucket.thinbus.junitjs.examples;

import org.bitbucket.thinbus.junitjs.JSRunner;
import org.bitbucket.thinbus.junitjs.Tests;
import org.junit.runner.RunWith;

/**
 * Note this test has deliberate failures so its name does not match the Maven Surefire plugin includes.
 */
@Tests({
	"ExampleTestOne.js",
	"ExampleTestTwo.js",
	"TestFileUnderTest.js"
})
@RunWith(JSRunner.class)
public class ExampleTestSuiteManual {
	
}
