package psychodreams.optimizer.command;

import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;

public class EnableCommand
{
    public static boolean fCrystal = true;
    public void initializeToggleCommands()
    {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                dispatcher.register(ClientCommands.literal("PsychodreamsCrystal").executes(context ->
                {
                    if (fCrystal)
                    {
                        fCrystal = false;
                        displayMessage("disabled | Bye!");
                    }

                    else if (!fCrystal)
                    {
                        fCrystal = true;
                        displayMessage("enabled | GL");
                    }
                    return 1;
                }))
        );
    }

    public static void displayMessage(String message)
    {
        if (!inGame()) return;
        Minecraft client = Minecraft.getInstance();
        ChatComponent chatHud = client.gui.getChat();
        chatHud.addClientSystemMessage(Component.literal(message));
    }

    public static Boolean inGame()
    {
        Minecraft client = Minecraft.getInstance();
        return client.player != null && client.getConnection() != null;
    }
}
