package com.internship.day4.task1.suite;

import com.internship.day4.task1.service.StudentServiceTest;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        StudentServiceTest.class
})
public class StudentTestSuite {
}

