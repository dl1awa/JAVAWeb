package com.dl1_;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

// 测试UserService类
public class UserServiceTest {

    @BeforeEach//在每个测试方法执行前执行一次
    public void beforeEach() {
        System.out.println("before each test");
    }
    @AfterEach//在每个测试方法执行后执行一次
    public void afterEach() {
        System.out.println("after each test");
    }
    @BeforeAll//在所有测试方法执行前执行一次
    public static void beforeAll() {
        System.out.println("before all test");
    }
    @AfterAll//在所有测试方法执行后执行一次
    public static void afterAll() {
        System.out.println("after all test");
    }


    @Test
    public void testGetAge() {
        UserService userService = new UserService();
        System.out.println(userService.getAge("100002200503120123"));
    }

    @Test
    public void testGetGender() {
        UserService userService = new UserService();
        System.out.println(userService.getGender("100002200503120113"));
    }

    //断言
    @Test
    public void testGenderWithAssert() {
        UserService us = new UserService();
        Assertions.assertEquals("男", us.getGender("100002200503120113"), "性别获取逻辑有问题");
    }

    @Test
    public void testGenderWithAssert2() {
        UserService us = new UserService();
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            us.getGender("123456");
        }, "性别获取逻辑有问题");
    }

    //参数化测试
    @DisplayName("测试用户性别")
    @ParameterizedTest
    @ValueSource(strings = {"100002200503120113", "100002200503120133", "100002200503120153"})
    public void testGerGender2(String idCard){
        UserService us = new UserService();
        Assertions.assertEquals("男", us.getGender(idCard), "性别获取逻辑有问题");
    }
}
