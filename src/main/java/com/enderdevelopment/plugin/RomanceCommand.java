package com.enderdevelopment.plugin;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public final class RomanceCommand implements CommandExecutor, TabCompleter {
    private static final List<Companion> COMPANIONS = List.of(
            new Companion("akari", "Akari", "A confident sword dancer with a warm smile."),
            new Companion("mio", "Mio", "A clever shrine researcher who loves quiet evenings."),
            new Companion("yuna", "Yuna", "A cheerful skyship mechanic with a brave heart.")
    );
    private final Map<UUID, String> consents = new ConcurrentHashMap<>();
    private final Main plugin;

    public RomanceCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("This command is available to players only.");
            return true;
        }
        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            sendHelp(player);
            return true;
        }
        switch (args[0].toLowerCase(Locale.ROOT)) {
            case "list" -> listCompanions(player);
            case "meet" -> meet(player, args);
            case "consent" -> consent(player, args);
            case "intimacy" -> intimacy(player, args);
            default -> sendHelp(player);
        }
        return true;
    }

    private void sendHelp(Player player) {
        player.sendMessage(Component.text("Anime Romance", NamedTextColor.LIGHT_PURPLE));
        player.sendMessage(Component.text("All companions are adults. Every romantic interaction requires clear consent and can be stopped at any time.", NamedTextColor.GRAY));
        player.sendMessage(Component.text("/romance list", NamedTextColor.YELLOW));
        player.sendMessage(Component.text("/romance meet <name>", NamedTextColor.YELLOW));
        player.sendMessage(Component.text("/romance consent <name>", NamedTextColor.YELLOW));
        player.sendMessage(Component.text("/romance intimacy <name>", NamedTextColor.YELLOW));
    }

    private void listCompanions(Player player) {
        player.sendMessage(Component.text("Available adult companions:", NamedTextColor.LIGHT_PURPLE));
        for (Companion companion : COMPANIONS) {
            player.sendMessage(Component.text("• " + companion.name() + " — " + companion.description(), NamedTextColor.WHITE));
        }
    }

    private void meet(Player player, String[] args) {
        Companion companion = find(args);
        if (companion == null) {
            player.sendMessage(Component.text("Choose a companion with /romance list.", NamedTextColor.RED));
            return;
        }
        player.sendMessage(Component.text(companion.name() + " greets you with a friendly smile.", NamedTextColor.LIGHT_PURPLE));
        player.sendMessage(Component.text("Take your time getting to know each other. Use /romance consent " + companion.id() + " only when you both want to continue.", NamedTextColor.GRAY));
    }

    private void consent(Player player, String[] args) {
        Companion companion = find(args);
        if (companion == null) {
            player.sendMessage(Component.text("That companion was not found.", NamedTextColor.RED));
            return;
        }
        consents.put(player.getUniqueId(), companion.id());
        player.sendMessage(Component.text("You and " + companion.name() + " have confirmed mutual consent.", NamedTextColor.GREEN));
        player.sendMessage(Component.text("You may use /romance intimacy " + companion.id() + ". Use /romance intimacy stop to end the scene.", NamedTextColor.GRAY));
    }

    private void intimacy(Player player, String[] args) {
        if (args.length > 1 && args[1].equalsIgnoreCase("stop")) {
            consents.remove(player.getUniqueId());
            player.sendMessage(Component.text("The romantic scene has ended. Thank you for communicating clearly.", NamedTextColor.GREEN));
            return;
        }
        Companion companion = find(args);
        if (companion == null || !companion.id().equals(consents.get(player.getUniqueId()))) {
            player.sendMessage(Component.text("Mutual consent is required first: /romance consent <name>.", NamedTextColor.RED));
            return;
        }
        player.sendMessage(Component.text("You and " + companion.name() + " share a private, affectionate moment.", NamedTextColor.LIGHT_PURPLE));
        player.sendMessage(Component.text("The scene fades to black. Nothing graphic is shown; you can end it anytime with /romance intimacy stop.", NamedTextColor.GRAY));
        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
            if (player.isOnline() && companion.id().equals(consents.get(player.getUniqueId()))) {
                player.sendMessage(Component.text(companion.name() + " thanks you for the evening and gives you space to choose what happens next.", NamedTextColor.LIGHT_PURPLE));
            }
        }, 60L);
    }

    private Companion find(String[] args) {
        if (args.length < 2) {
            return null;
        }
        String id = args[1].toLowerCase(Locale.ROOT);
        return COMPANIONS.stream().filter(companion -> companion.id().equals(id)).findFirst().orElse(null);
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            return Arrays.asList("help", "list", "meet", "consent", "intimacy").stream()
                    .filter(value -> value.startsWith(args[0].toLowerCase(Locale.ROOT))).collect(Collectors.toList());
        }
        if (args.length == 2 && !args[0].equalsIgnoreCase("help") && !args[0].equalsIgnoreCase("list")) {
            return COMPANIONS.stream().map(Companion::id).filter(value -> value.startsWith(args[1].toLowerCase(Locale.ROOT))).collect(Collectors.toList());
        }
        return List.of();
    }

    private record Companion(String id, String name, String description) { }
}
