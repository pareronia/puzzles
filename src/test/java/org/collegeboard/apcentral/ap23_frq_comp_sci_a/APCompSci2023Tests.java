package org.collegeboard.apcentral.ap23_frq_comp_sci_a;

import org.junit.platform.suite.api.ExcludeClassNamePatterns;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("AP Computer Science A 2023")
@SelectPackages("org.collegeboard.apcentral.ap23_frq_comp_sci_a")
@ExcludeClassNamePatterns({".*Tests"})
public class APCompSci2023Tests {

}
