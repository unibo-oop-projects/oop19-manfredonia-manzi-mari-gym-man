package gymman.ui.app;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import org.junit.Before;
import org.junit.Test;

import gymman.ui.Controller;
import gymman.ui.Page;
import gymman.ui.navigation.NavigationService;

public class AppControllerTest {

    AppController appController;

    @Before
    public void setUp() throws Exception {
        NavigationService navService = mock(NavigationService.class);
        this.appController = new AppController(navService);
    }

    @Test
    public void testControllerOnDisplayIsCalledWhenNavigatingToPage() {
        fail();
        Controller ctrl = mock(Controller.class);
        Page page = mock(Page.class);
        page.setController(ctrl);

        // this.appController.display(page);

        verify(ctrl, times(1)).onDisplay();
    }

}
