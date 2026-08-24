package com.example;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppInfoTest {

    @Test
    public void testAppName() {
        AppInfo app = new AppInfo();
        assertEquals("Travel Website", app.getAppName());
    }

    @Test
    public void testAdd() {
        AppInfo app = new AppInfo();
        assertEquals(5, app.add(2, 3));
    }
}
