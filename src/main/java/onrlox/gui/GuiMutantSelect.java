package onrlox.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import onrlox.network.MutantPackets;

public class GuiMutantSelect extends GuiScreen {
    private static final String[] NAMES = {"OnrLox", "Bobby1545", "Chris1545", "BoraLo", "Catalina", "Great Master", "UnbraX"};

    @Override
    public void initGui() {
        this.buttonList.clear();
        int y = this.height / 2 - 60;
        for (int i = 0; i < NAMES.length; i++) {
            this.buttonList.add(new GuiButton(i, this.width / 2 - 100, y + i * 24, 200, 20, "Mutant: " + NAMES[i]));
        }
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        if (b.id >= 0 && b.id < NAMES.length) {
            MutantPackets.sendSelect(NAMES[b.id]);
            this.mc.displayGuiScreen(null);
        }
    }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRenderer, "\u00a75Mutant Sec", this.width / 2, this.height / 2 - 90, 0xFFFFFF);
        super.drawScreen(mx, my, pt);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
