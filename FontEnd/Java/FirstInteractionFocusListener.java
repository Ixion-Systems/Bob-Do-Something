
package bobds;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.text.JTextComponent;

public class FirstInteractionFocusListener extends FocusAdapter {
    private boolean isFirstInteraction = true;

    @Override
    public void focusGained(FocusEvent e) {
        if (isFirstInteraction) {
            JTextComponent component = (JTextComponent) e.getComponent();
            component.setText(""); 
            isFirstInteraction = false;
        }
    }
}
