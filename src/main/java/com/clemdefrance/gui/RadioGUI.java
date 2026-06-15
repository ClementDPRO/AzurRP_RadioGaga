package com.clemdefrance.gui;

import com.clemdefrance.Radiogaga;
import com.clemdefrance.packet.PacketRadio;
import com.clemdefrance.proxy.CommonProxy;
import com.clemdefrance.voice.Radiocall;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;
import java.util.UUID;

public class RadioGUI extends GuiScreen {

    private static final ResourceLocation BACKGROUND_TEXTURE = new ResourceLocation(Radiogaga.MODID, "textures/gui/radiogui.png");

    private final int xSize = 256;
    private final int ySize = 256;

    private String ecranTexte = "";

    private static final int ID_MENU = 100;
    private static final int ID_STAR = 10;
    private static final int ID_HASH = 11;

    @Override
    public void initGui() {
        this.buttonList.clear();

        int guiLeft = (this.width - this.xSize) / 2;
        int guiTop = (this.height - this.ySize) / 2;

        int topBtnW = 16;
        int topBtnH = 10;
        int topSpacingX = 20;

        int btnW = 20;
        int btnH = 10;
        int spacingX = 24;

        int topRowX = guiLeft + 89;
        int topRowY = guiTop + 172;
        int gridStartX = guiLeft + 93;

        this.buttonList.add(new ButtonInvisible(ID_MENU, topRowX, topRowY, topBtnW, topBtnH));
        this.buttonList.add(new ButtonInvisible(101, topRowX + topSpacingX, topRowY, topBtnW, topBtnH));
        this.buttonList.add(new ButtonInvisible(102, topRowX + (topSpacingX * 2), topRowY, topBtnW, topBtnH));

        this.buttonList.add(new ButtonInvisible(103, topRowX + (topSpacingX * 3), topRowY - 2, topBtnW, topBtnH));
        this.buttonList.add(new ButtonInvisible(500, topRowX + (topSpacingX * 3 - 5), topRowY - 160, topBtnW + 5, topBtnH + 15));

        int yLigne1 = guiTop + 185;
        this.buttonList.add(new ButtonInvisible(1, gridStartX, yLigne1, btnW, btnH));
        this.buttonList.add(new ButtonInvisible(2, gridStartX + spacingX, yLigne1, btnW, btnH));
        this.buttonList.add(new ButtonInvisible(3, gridStartX + (spacingX * 2), yLigne1, btnW, btnH));

        int yLigne2 = yLigne1 + 14;
        this.buttonList.add(new ButtonInvisible(4, gridStartX, yLigne2, btnW, btnH));
        this.buttonList.add(new ButtonInvisible(5, gridStartX + spacingX, yLigne2, btnW, btnH));
        this.buttonList.add(new ButtonInvisible(6, gridStartX + (spacingX * 2), yLigne2, btnW, btnH));

        int yLigne3 = yLigne2 + 13;
        this.buttonList.add(new ButtonInvisible(7, gridStartX, yLigne3, btnW, btnH));
        this.buttonList.add(new ButtonInvisible(8, gridStartX + spacingX, yLigne3, btnW, btnH));
        this.buttonList.add(new ButtonInvisible(9, gridStartX + (spacingX * 2), yLigne3, btnW, btnH));

        int yLigne4 = yLigne3 + 13;
        this.buttonList.add(new ButtonInvisible(ID_STAR, gridStartX, yLigne4, btnW, btnH));
        this.buttonList.add(new ButtonInvisible(0, gridStartX + spacingX, yLigne4, btnW, btnH));
        this.buttonList.add(new ButtonInvisible(ID_HASH, gridStartX + (spacingX * 2), yLigne4, btnW, btnH));

        super.initGui();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();

        this.mc.getTextureManager().bindTexture(BACKGROUND_TEXTURE);
        int guiLeft = (this.width - this.xSize) / 2;
        int guiTop = (this.height - this.ySize) / 2;

        this.drawTexturedModalRect(guiLeft, guiTop, 0, 0, this.xSize, this.ySize);

        int ecranX = guiLeft + 114;
        int ecranY = guiTop + 144;
        int couleurTexte = 0x00FF00;

        if (this.ecranTexte.isEmpty()) {
            this.fontRenderer.drawString("---", ecranX, ecranY, couleurTexte);
        } else {
            this.fontRenderer.drawString(this.ecranTexte, ecranX, ecranY, couleurTexte);
        }

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private int getCanalActuel(UUID uuid) {
        de.maxhenkel.voicechat.api.VoicechatConnection conn = Radiocall.serverApi.getConnectionOf(uuid);

        if (conn != null && conn.isInGroup() && conn.getGroup() != null) {
            try {
                return Integer.parseInt(conn.getGroup().getName());
            } catch (NumberFormatException e) {
                String nom = conn.getGroup().getName().replaceAll("[^0-8]", "");
                if (!nom.isEmpty()) return Integer.parseInt(nom);
            }
        }

        if (!this.ecranTexte.isEmpty() && !this.ecranTexte.equals("---")) {
            return Integer.parseInt(this.ecranTexte);
        }
        return 100;
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        System.out.println("[Radio] touched " + button.id);

        net.minecraft.client.entity.EntityPlayerSP player = this.mc.player;
        if (player == null) return;

        if (button.id >= 0 && button.id <= 9) {
            if (this.ecranTexte.length() < 7) {
                this.ecranTexte += button.id;
            }
        }
        else if (button.id == ID_STAR) { // Bouton Retour/Effacer
            if (this.ecranTexte != null && !this.ecranTexte.isEmpty()) {
                this.ecranTexte = this.ecranTexte.substring(0, this.ecranTexte.length() - 1);
            }
        }


        else if (button.id == ID_MENU) {
            if (!this.ecranTexte.isEmpty()) {
                int canalId = Integer.parseInt(this.ecranTexte);
                CommonProxy.network.sendToServer(new PacketRadio(1, canalId));
                this.mc.player.closeScreen();
            }
        }
        else if (button.id == ID_HASH) {
            CommonProxy.network.sendToServer(new PacketRadio(2, 0));
            this.ecranTexte = "";
            this.mc.player.closeScreen();
        }
        else if (button.id == 500) {
            CommonProxy.network.sendToServer(new PacketRadio(3, 0));
        }
        else if (button.id == 101) {
            int canalDeDepart = 100;
            if (!this.ecranTexte.isEmpty() && !this.ecranTexte.equals("---")) {
                canalDeDepart = Integer.parseInt(this.ecranTexte);
            }

            CommonProxy.network.sendToServer(new PacketRadio(5, canalDeDepart));

            int nouveauCanal = canalDeDepart - 1;
            if (nouveauCanal < 0) nouveauCanal = 0;
            this.ecranTexte = String.valueOf(nouveauCanal);
            this.mc.player.closeScreen();
        }

        else if (button.id == 102) {
            int canalDeDepart = 100;
            if (!this.ecranTexte.isEmpty() && !this.ecranTexte.equals("---")) {
                canalDeDepart = Integer.parseInt(this.ecranTexte);
            }

            CommonProxy.network.sendToServer(new PacketRadio(4, canalDeDepart));

            int nouveauCanal = canalDeDepart + 1;
            this.ecranTexte = String.valueOf(nouveauCanal);
            this.mc.player.closeScreen();
        }
    }
}