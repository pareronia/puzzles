package com.cryptopals;

import org.junit.platform.suite.api.ExcludeClassNamePatterns;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("CryptoPals")
@SelectPackages("com.cryptopals")
@ExcludeClassNamePatterns({".*Tests"})
public class CryptoPalsTests {

}
