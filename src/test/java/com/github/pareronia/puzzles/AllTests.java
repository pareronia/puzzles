package com.github.pareronia.puzzles;

import org.collegeboard.apcentral.ap23_frq_comp_sci_a.APCompSci2023Tests;
import org.collegeboard.apcentral.ap24_frq_comp_sci_a.APCompSci2024Tests;
import org.collegeboard.apcentral.ap25_frq_comp_sci_a.APCompSci2025Tests;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import com.cryptopals.CryptoPalsTests;
import com.tomdalling.toms_data_onion.TomsDataOnionTests;

@Suite
@SelectClasses({
    APCompSci2023Tests.class,
    APCompSci2024Tests.class,
    APCompSci2025Tests.class,
    CryptoPalsTests.class,
    TomsDataOnionTests.class
})
public class AllTests {}
