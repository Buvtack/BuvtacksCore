package com.buvtack.buvtackscore.client.gui.screens;

import com.buvtack.buvtackscore.client.gui.ModRenderAction;
import com.buvtack.buvtackscore.client.gui.ModTask;
import com.buvtack.buvtackscore.client.gui.ModTaskManager;
import com.buvtack.buvtackscore.client.gui.ModTickAction;
import com.buvtack.buvtackscore.client.gui.components.ModWidget;
import com.buvtack.buvtackscore.client.util.ClientModHelper;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public abstract class ModScreen extends Screen {

    public ModTaskManager<ModTickAction> tickTasks;
    public ModTaskManager<ModRenderAction> renderTasks;

    public List<ModWidget> modWidgets;

    protected ModScreen(Component title) {
        super(title);
        tickTasks = new ModTaskManager<>();
        renderTasks = new ModTaskManager<>();
        modWidgets = new ArrayList<>();
    }

    @Override
    public void init() {
        super.init();
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);

        for (ModTask<ModRenderAction> task : renderTasks.sortedTasks)
            task.action.render(graphics);

        for (ModWidget widget : modWidgets)
            widget.render(graphics);
    }

    @Override
    public void tick() {
        super.tick();

        for (ModTask<ModTickAction> task : tickTasks.sortedTasks)
            task.action.tick();

        for (ModWidget widget : modWidgets)
            widget.tick();

        ClientModHelper.resetInputChar();
        ClientModHelper.resetKeyPressed();
    }
}
