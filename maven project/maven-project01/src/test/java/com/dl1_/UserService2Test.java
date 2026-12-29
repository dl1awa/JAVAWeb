package com.dl1_;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("用户信息测试类")
public class UserService2Test {
    private UserService userService;
    @BeforeEach
    public void setUp() {
        userService = new UserService();
    }
    @Test
    @DisplayName("获取性别-null")
    public void testGetGender1() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            userService.getGender(null);
        }, "性别获取逻辑有问题");
    }
    @Test
    @DisplayName("获取性别-''")
    public void testGetGender2() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            userService.getGender("");
        }, "性别获取逻辑有问题");
    }
    @Test
    @DisplayName("获取性别-长度不足")
    public void testGetGender3() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            userService.getGender("123");
        }, "性别获取逻辑有问题");
    }
    @Test
    @DisplayName("获取性别-长度超出")
    public void testGetGender4() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            userService.getGender("12345678901234560000");
        }, "性别获取逻辑有问题");
    }
    @Test
    @DisplayName("获取性别-正常男性身份证号")
    public void testGetGender5() {
        Assertions.assertEquals("男", userService.getGender("100002200503120113"), "性别获取逻辑有问题");
    }
    @Test
    @DisplayName("获取性别-正常女性身份证号")
    public void testGetGender6() {
        Assertions.assertEquals("女", userService.getGender("100002200503120123"), "性别获取逻辑有问题");
    }
    @Test
    @DisplayName("获取年龄-null")
    public void testGetAge1() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            userService.getAge(null);
        }, "年龄获取逻辑有问题");
    }
    @Test
    @DisplayName("获取年龄-''")
    public void testGetAge2() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            userService.getAge("");
        }, "年龄获取逻辑有问题");
    }
    @Test
    @DisplayName("获取年龄-长度不足")
    public void testGetAge3() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            userService.getAge("123");
        }, "年龄获取逻辑有问题");
    }
    @Test
    @DisplayName("获取年龄-长度超出")
    public void testGetAge4() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            userService.getAge("12345678901234560000");
        }, "年龄获取逻辑有问题");
    }
    @Test
    @DisplayName("获取年龄-正常身份证号")
    public void testGetAge5() {
        Assertions.assertEquals(21, userService.getAge("100002200503120113"), "年龄获取逻辑有问题");
    }
}
