package juloo.keyboard2;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class KeyEventHandlerTest
{
  @Test
  public void composition_is_before_cursor()
  {
    assertTrue(KeyEventHandler.is_before_cursor("안녕", "안녕"));
    assertTrue(KeyEventHandler.is_before_cursor("안녕", null));
    // The app cleared its text
    assertFalse(KeyEventHandler.is_before_cursor("안녕", ""));
    // The cursor was moved
    assertFalse(KeyEventHandler.is_before_cursor("안녕", "안"));
    assertFalse(KeyEventHandler.is_before_cursor("안녕", "하세"));
  }
}
