package com.evandev.remi.feature.creativemodetab.gui.itemtab;

import com.evandev.remi.config.ReliableEmiConfig;
import com.evandev.remi.feature.creativemodetab.CreativeModeTabManager;
import com.evandev.remi.feature.creativemodetab.gui.CreativeModeTabGui;
import com.evandev.remi.integration.emi.ScreenManager;
import com.google.common.collect.ImmutableList;
import dev.emi.emi.config.SidebarTheme;
import dev.emi.emi.screen.EmiScreenManager;
import dev.emi.emi.screen.RecipeScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.GuiGraphics;
//? if >=1.21 {
import net.minecraft.client.gui.components.AbstractContainerWidget;
//?} else {
/*import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
*///?}
import net.minecraft.client.gui.components.TabButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.navigation.FocusNavigationEvent;
import net.minecraft.client.gui.navigation.ScreenAxis;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

//? if >=1.21 {
public class ItemTabNavigationBar extends AbstractContainerWidget {
//?} else
//public class ItemTabNavigationBar extends AbstractWidget implements ContainerEventHandler {
    private final ItemTabManager tabManager;
    private final boolean isVertical;
    private final boolean isRightSide;
    public List<ItemTabButton> tabButtons = new ArrayList<>();
    public List<ItemTab> visibleTabs = new ArrayList<>();
    private GridLayout layout = new GridLayout();
    //? if <1.21 {
    /*private @Nullable GuiEventListener focused;
    private boolean isDragging;
    *///?}

    public ItemTabNavigationBar(ItemTabManager tabManager, boolean isVertical, boolean isRightSide) {
        super(0, 0, 0, 0, Component.empty());
        this.tabManager = tabManager;
        this.isVertical = isVertical;
        this.isRightSide = isRightSide;
    }

    public void pos(int x, int y) {
        this.setX(x);
        this.setY(y);
        arrangeElements();
    }

    public void setTabs(List<ItemTab> tabs) {
        this.visibleTabs = new ArrayList<>(tabs);
        if (tabs.isEmpty()) {
            this.tabButtons = ImmutableList.of();
            this.layout = new GridLayout();
            arrangeElements();
            return;
        }
        GridLayout newLayout = new GridLayout();
        newLayout.defaultCellSetting().padding(0);
        EmiScreenManager.SidebarPanel panel = ScreenManager.getTargetCreativeTabPanel();
        SidebarTheme panelTheme = panel != null ? panel.theme : SidebarTheme.TRANSPARENT;
        ImmutableList.Builder<ItemTabButton> buttonBuilder = ImmutableList.builder();

        int leftoverHeight = height % tabs.size();
        int leftoverWidth = width % tabs.size();

        for (int i = 0; i < tabs.size(); i++) {
            ItemTab tab = tabs.get(i);
            ItemTabButton.ButtonStyle buttonStyle = !isVertical ? ItemTabButton.ButtonStyle.TOP
                    : isRightSide ? ItemTabButton.ButtonStyle.RIGHT : ItemTabButton.ButtonStyle.LEFT;
            int w = isVertical ? ReliableEmiConfig.verticalTabsWidth + (panel != null ? panel.theme.horizontalPadding : 0) : ReliableEmiConfig.horizontalTabsWidth;
            int h = isVertical ? ReliableEmiConfig.verticalTabsHeight : ReliableEmiConfig.horizontalTabsHeight + (panel != null ? panel.theme.verticalPadding : 0);

            if (ReliableEmiConfig.tabAlignment == CreativeModeTabGui.TabAlignment.STRETCH) {
                if (isVertical) {
                    h = height / tabs.size();
                    if (leftoverHeight > 0) {
                        h += 1;
                        leftoverHeight--;
                    }
                } else {
                    w = width / tabs.size();
                    if (leftoverWidth > 0) {
                        w += 1;
                        leftoverWidth--;
                    }
                }
            }

            ItemTabButton.TabPosition tabPosition = ItemTabButton.TabPosition.MIDDLE;

            // Soooo many conditions. This could be nicer but I'm tired and it works!
            if (!CreativeModeTabGui.showScrollButtons || panelTheme != SidebarTheme.VANILLA) {
                if (i == 0 && (panelTheme != SidebarTheme.VANILLA || ReliableEmiConfig.tabAlignment == CreativeModeTabGui.TabAlignment.STRETCH || ReliableEmiConfig.tabAlignment == CreativeModeTabGui.TabAlignment.START)) {
                    tabPosition = ItemTabButton.TabPosition.FIRST;
                }
                if (i == tabs.size() - 1 && (panelTheme != SidebarTheme.VANILLA || ReliableEmiConfig.tabAlignment == CreativeModeTabGui.TabAlignment.STRETCH || ReliableEmiConfig.tabAlignment == CreativeModeTabGui.TabAlignment.END)) {
                    tabPosition = ItemTabButton.TabPosition.LAST;
                }
            }

            ItemTabButton button = new ItemTabButton(tabManager, tab, w, h, buttonStyle, tabPosition);
            buttonBuilder.add(button);
            if (isVertical) newLayout.addChild(button, i, 0);
            else newLayout.addChild(button, 0, i);
        }
        this.tabButtons = buttonBuilder.build();
        this.layout = newLayout;
        arrangeElements();
    }

    //? if <1.21 {
    /*public void setHeight(int height) {
        this.height = height;
    }

    *///?}
    public void arrangeElements() {
        EmiScreenManager.SidebarPanel panel = ScreenManager.getTargetCreativeTabPanel();

        layout.setX(getX());
        layout.setY(getY());
        layout.arrangeElements();
        if (isVertical) {
            width = ReliableEmiConfig.verticalTabsWidth + (panel != null ? panel.theme.horizontalPadding : 0);
        } else {
            height = ReliableEmiConfig.horizontalTabsHeight + (panel != null ? panel.theme.verticalPadding : 0);
        }
    }

    @Override
    public List<? extends GuiEventListener> children() {
        return this.tabButtons;
    }

    @Override
    public void renderWidget(@NotNull GuiGraphics raw, int mouseX, int mouseY, float partialTick) {
        if (EmiScreenManager.isDisabled()) return;
        tabButtons.forEach(b -> b.render(raw, mouseX, mouseY, partialTick));
    }

    //? if >=1.21 {
    @Override
    public void setFocused(@Nullable GuiEventListener child) {
        super.setFocused(child);
        if (child instanceof TabButton tb) {
            tabManager.setCurrentTab(tb.tab(), false);
        }
    }
    //?} else {
    /*@Override
    public final boolean isDragging() {
        return this.isDragging;
    }

    @Override
    public final void setDragging(boolean dragging) {
        this.isDragging = dragging;
    }

    @Override
    public @Nullable GuiEventListener getFocused() {
        return this.focused;
    }

    @Override
    public void setFocused(@Nullable GuiEventListener child) {
        if (this.focused != null) {
            this.focused.setFocused(false);
        }
        if (child != null) {
            child.setFocused(true);
        }
        this.focused = child;
        if (child instanceof TabButton tb) {
            tabManager.setCurrentTab(tb.tab(), false);
        }
    }

    @Override
    public void setFocused(boolean focused) {
        super.setFocused(focused);
        if (!focused) setFocusedChild(null);
    }
    *///?}

    public void setFocusedChild(GuiEventListener child) {
        setFocused(child);
    }

    @Override
    public @Nullable ComponentPath nextFocusPath(@NotNull FocusNavigationEvent event) {
        Screen screen = Minecraft.getInstance().screen;
        if (!visible || screen == null || screen instanceof RecipeScreen || EmiScreenManager.isDisabled()) return null;

        boolean focused = screen.getFocused() == this;
        if (event instanceof FocusNavigationEvent.ArrowNavigation arrow
                && arrow.direction().getAxis() == (isVertical ? ScreenAxis.VERTICAL : ScreenAxis.HORIZONTAL)) {
            CreativeModeTabManager.selectAdjacentTab(arrow.direction().isPositive() ? 1 : -1);
        } else if (focused) {
            return null;
        }
        GuiEventListener button = getFocused();
        return button == null ? null : ComponentPath.path(this, ComponentPath.leaf(button));
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (TabButton child : tabButtons) {
            if (child.mouseClicked(mouseX, mouseY, button)) {
                setFocused(child);
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void updateWidgetNarration(@NotNull NarrationElementOutput narrationElementOutput) {
    }
}
