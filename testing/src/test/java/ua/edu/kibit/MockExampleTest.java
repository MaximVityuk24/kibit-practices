package ua.edu.kibit;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class MockExampleTest {

    @Test
    public void testMockList() {
        List<String> list = new ArrayList<>();
        String record = "Record 1";
        list.add(record);
        assertEquals(record, list.get(0));
        List<String> mockedList = mock(List.class);
        String recordForMock = "Record for mock";
        mockedList.add(recordForMock);
        assertEquals(null, mockedList.get(0));
        when(mockedList.get(0)).thenReturn(recordForMock);
        when(mockedList.get(1)).thenReturn(recordForMock  +1);
        assertEquals(recordForMock, mockedList.get(0));
        verify(mockedList, times(2)).get(0);
        assertEquals(recordForMock + 1, mockedList.get(1));
    }

    @Test
    public void testSpyList() {
        List<String> list = new ArrayList<>();
        List<String> spyList = spy(list);
        String recordValue = "Record value";
        spyList.add(recordValue);
        System.out.println(spyList.get(0));
        assertEquals(recordValue, spyList.get(0));
        String spiedRecordValue = "Spied record value";
        when(spyList.get(0)).thenReturn(spiedRecordValue);
        assertEquals(spiedRecordValue, spyList.get(0));
        assertEquals(1, spyList.size());
        verify(spyList).add(recordValue);
        verify(spyList, times(3)).get(0);
    }
}
