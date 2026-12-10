package ru.dimaskama.voicemessages.client.screen;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.dimaskama.voicemessages.mixin.client.ScreenAccessor;

public abstract class OverlayScreen extends Screen {

    public final Screen parent;
    private boolean firstInit = true;

    protected OverlayScreen(Component title, Screen parent) {
        super(title);
        this.parent = parent;
    }

    @Override
    protected void init() {
        if (firstInit) {
            parent.init(width, height);
            firstInit = false;
        } else {
            ((ScreenAccessor) parent).voicemessages_init();
        }
        super.init();
    }

    @Override
    protected void rebuildWidgets() {
        ((ScreenAccessor) parent).voicemessages_rebuildWidgets();
        super.rebuildWidgets();
    }

    @Override
    public void tick() {
        parent.tick();
        super.tick();
    }

    @Override
    public void added() {
        parent.added();
        super.added();
    }

    @Override
    public void update(DeltaTracker deltaTracker) {
        parent.update(deltaTracker);
        super.update(deltaTracker);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphics) {
        parent.extractRenderState(guiGraphics);
        actualRender(guiGraphics);
    }

    protected void actualRender(GuiGraphicsExtractor guiGraphics) {
        super.extractRenderState(guiGraphics);
    }

    @Override
    public void onClose() {
        minecraft.gui.setScreen(parent);
    }

    @Override
    public void removed() {
        super.removed();
        parent.removed();
    }

}
