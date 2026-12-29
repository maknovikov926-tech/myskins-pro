package myskins;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class SkinScreen extends Screen {
    private static final String[] NAMES = {"Обычный", "Рубин", "Изумруд", "Аметист",
            "Золотой", "Лёд", "Пламя", "Ночь", "Сакура"};

    public SkinScreen() {
        super(Component.literal("MySkins: мечи"));
    }

    private int cardX(int i) { return width / 2 - 155 + (i % 3) * 105; }
    private int cardY(int i) { return 40 + (i / 3) * 50; }

    @Override
    protected void init() {
        for (int i = 0; i <= Config.SWORDS; i++) {
            int id = i;
            addRenderableWidget(Button.builder(label(id), b -> {
                Config.setSword(id);
                rebuildWidgets();
            }).bounds(cardX(i), cardY(i) + 20, 100, 20).build());
        }
        addRenderableWidget(Button.builder(Component.literal("Готово"), b -> onClose())
                .bounds(width / 2 - 50, 195, 100, 20).build());
    }

    private Component label(int id) {
        return Component.literal((Config.sword == id ? "> " : "") + NAMES[id]);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(font, title, width / 2, 20, 0xFFFFFFFF);
        for (int i = 0; i <= Config.SWORDS; i++) {
            ItemStack stack = new ItemStack(Items.DIAMOND_SWORD);
            // у карточки "Обычный" показываем железный меч без замены
            String path = i == 0 ? "preview_default" : "sword_" + i;
            stack.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("myskins", path));
            g.renderItem(stack, cardX(i) + 42, cardY(i) + 2);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
