package com.tomdalling.toms_data_onion;

import org.junit.platform.suite.api.ExcludeClassNamePatterns;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("Tom's Data Onion")
@SelectPackages("com.tomdalling.toms_data_onion")
@ExcludeClassNamePatterns({".*Tests"})
public class TomsDataOnionTests {

}
