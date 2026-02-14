package com.lpu.test;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.lpu.service.StudentService;

public class StudentServiceTest {

    static StudentService service;

    @BeforeAll
    public static void setUp() {
        service = new StudentService();
    }

    @Test
    public void testService() {
        System.out.println("JUnit Running Successfully!");
    }
}
