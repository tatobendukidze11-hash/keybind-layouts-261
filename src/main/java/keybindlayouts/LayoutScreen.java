package keybindlayouts;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;

public class LayoutScreen extends Screen {
    private EditBox nameField;

    public LayoutScreen() {
        super(Component.literal("Keybind Layouts"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = 40;

        for (String name : new ArrayList<>(LayoutManager.all().keySet())) {
            addRenderableWidget(Button.builder(Component.literal(name), b -> {
                LayoutManager.apply(name);
                onClose();
            }).bounds(cx - 100, y, 170, 20).build());

            addRenderableWidget(Button.builder(Component.literal("X"), b -> {
                LayoutManager.delete(name);
                rebuildWidgets();
            }).bounds(cx + 75, y, 25, 20).build());

            y += 24;
        }

        int bottom = this.height - 55;
        nameField = new EditBox(this.font, cx - 100, bottom, 200, 20, Component.literal("Name"));
        nameField.setHint(Component.literal("Layout name..."));
        addRenderableWidget(nameField);

        addRenderableWidget(Button.builder(Component.literal("Save current keybinds"), b -> {
            String n = nameField.getValue().trim();
            if (!n.isEmpty()) {
                LayoutManager.saveCurrent(n);
                rebuildWidgets();
            }
        }).bounds(cx - 100, bottom + 24, 200, 20).build());
    }
}
