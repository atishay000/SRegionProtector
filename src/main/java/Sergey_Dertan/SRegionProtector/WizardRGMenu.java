package Sergey_Dertan.SRegionProtector;

import cn.nukkit.Player;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.EventPriority;
import cn.nukkit.event.Listener;
import cn.nukkit.event.player.PlayerCommandPreprocessEvent;
import cn.nukkit.event.player.PlayerFormRespondedEvent;
import cn.nukkit.form.element.ElementButton;
import cn.nukkit.form.element.ElementInput;
import cn.nukkit.form.response.FormResponseCustom;
import cn.nukkit.form.response.FormResponseSimple;
import cn.nukkit.form.window.FormWindowCustom;
import cn.nukkit.form.window.FormWindowSimple;

public class WizardRGMenu implements Listener {

    private static final int MAIN_MENU_ID = 982101;
    private static final int CREATE_MENU_ID = 982102;
    private static final int DELETE_MENU_ID = 982103;

    @EventHandler(priority = EventPriority.LOWEST)
    public void onCommand(PlayerCommandPreprocessEvent event) {
        String msg = event.getMessage().trim();
        if (msg.equalsIgnoreCase("/rg") || msg.equalsIgnoreCase("/region")) {
            event.setCancelled(true);
            openMainMenu(event.getPlayer());
        }
    }

    public void openMainMenu(Player player) {
        FormWindowSimple form = new FormWindowSimple(
                "§l§bRegion Protection Menu",
                "§7Apne ghar aur build ko protect karne ke liye neeche se option chuno:"
        );
        form.addButton(new ElementButton("§l§aCreate Region\n§r§8Naya region claim karein"));
        form.addButton(new ElementButton("§l§eSelect Pos 1\n§r§8Pehla corner set karein"));
        form.addButton(new ElementButton("§l§eSelect Pos 2\n§r§8Doosra corner + Border lines"));
        form.addButton(new ElementButton("§l§6Get Region Wand\n§r§8Selection axe lein"));
        form.addButton(new ElementButton("§l§dShow Border Lines\n§r§8Selected area ki lines dekhein"));
        form.addButton(new ElementButton("§l§7Hide Border Lines\n§r§8Border lines hatayein"));
        form.addButton(new ElementButton("§l§bMy Regions (GUI)\n§r§8Apne regions aur flags manage karein"));
        form.addButton(new ElementButton("§l§3Region Info\n§r§8Is jagah ki info dekhein"));
        form.addButton(new ElementButton("§l§cDelete Region\n§r§8Apna region hatayein"));

        player.showFormWindow(form, MAIN_MENU_ID);
    }

    private void openCreateForm(Player player) {
        FormWindowCustom form = new FormWindowCustom("§l§aCreate New Region");
        form.addElement(new ElementInput("§eRegion ka naam likhein:", "jaise: myhome"));
        player.showFormWindow(form, CREATE_MENU_ID);
    }

    private void openDeleteForm(Player player) {
        FormWindowCustom form = new FormWindowCustom("§l§cDelete Region");
        form.addElement(new ElementInput("§eJo region delete karna hai uska naam likhein:", "jaise: myhome"));
        player.showFormWindow(form, DELETE_MENU_ID);
    }

    @EventHandler
    public void onFormResponse(PlayerFormRespondedEvent event) {
        if (event.wasClosed() || event.getResponse() == null) {
            return;
        }

        Player player = event.getPlayer();
        int formId = event.getFormID();

        if (formId == MAIN_MENU_ID && event.getResponse() instanceof FormResponseSimple) {
            int button = ((FormResponseSimple) event.getResponse()).getClickedButtonId();
            switch (button) {
                case 0:
                    openCreateForm(player);
                    break;
                case 1:
                    player.getServer().dispatchCommand(player, "rg pos1");
                    break;
                case 2:
                    player.getServer().dispatchCommand(player, "rg pos2");
                    player.getServer().dispatchCommand(player, "rg showborder");
                    break;
                case 3:
                    player.getServer().dispatchCommand(player, "rg wand");
                    break;
                case 4:
                    player.getServer().dispatchCommand(player, "rg showborder");
                    break;
                case 5:
                    player.getServer().dispatchCommand(player, "rg removeborders");
                    break;
                case 6:
                    player.getServer().dispatchCommand(player, "rg gui");
                    break;
                case 7:
                    player.getServer().dispatchCommand(player, "rg info");
                    break;
                case 8:
                    openDeleteForm(player);
                    break;
            }
        } else if (formId == CREATE_MENU_ID && event.getResponse() instanceof FormResponseCustom) {
            String name = ((FormResponseCustom) event.getResponse()).getInputResponse(0);
            if (name != null && !name.trim().isEmpty()) {
                player.getServer().dispatchCommand(player, "rg create " + name.trim());
                player.getServer().dispatchCommand(player, "rg removeborders");
            }
        } else if (formId == DELETE_MENU_ID && event.getResponse() instanceof FormResponseCustom) {
            String name = ((FormResponseCustom) event.getResponse()).getInputResponse(0);
            if (name != null && !name.trim().isEmpty()) {
                player.getServer().dispatchCommand(player, "rg remove " + name.trim());
            }
        }
    }
}
