package com.cognizant.mockito;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class MyServiceTest {

    @Test
    void testFetchData() {

        // Create Mock Object
        ExternalApi mockApi = mock(ExternalApi.class);

        // Stubbing
        when(mockApi.getData()).thenReturn("Mock Data");

        // Inject Mock
        MyService service = new MyService(mockApi);

        // Test
        String result = service.fetchData();

        // Assertion
        assertEquals("Mock Data", result);
    }
}