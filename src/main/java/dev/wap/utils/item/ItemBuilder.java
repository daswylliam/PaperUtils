package dev.wap.utils.item;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.*;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionType;
import org.bukkit.profile.PlayerTextures;

public class ItemBuilder {

    private final ItemStack item;
    private final ItemMeta meta;

    public ItemBuilder(Material material) {
        this.item = new ItemStack(material);
        this.meta = item.getItemMeta();
    }

    public ItemBuilder(ItemStack item) {
        this.item = item.clone();
        this.meta = this.item.getItemMeta();
    }

    public ItemBuilder setName(Component component) {
        // Deaktiviert Italic nur, wenn es nicht explizit in der Component gesetzt wurde
        meta.displayName(component.decorationIfAbsent(TextDecoration.ITALIC, TextDecoration.State.FALSE));
        return this;
    }

    public ItemBuilder setLore(Component... lore) {
        meta.lore(Arrays.asList(lore));
        return this;
    }

    public ItemBuilder setAmount(int amount) {
        item.setAmount(amount);
        return this;
    }

    // --- Spezial-Methoden direkt im Builder ---

    /**
     * Färbt Leder-Rüstung. Wird ignoriert, wenn das Item kein Leder-Teil ist.
     */
    public ItemBuilder setLeatherColor(Color color) {
        if (meta instanceof LeatherArmorMeta armorMeta) {
            armorMeta.setColor(color);
        }
        return this;
    }

    /**
     * Setzt den Kopf-Besitzer. Funktioniert nur bei PLAYER_HEAD.
     */
    public ItemBuilder setSkullOwner(OfflinePlayer player) {
        if (meta instanceof SkullMeta skullMeta) {
            skullMeta.setOwningPlayer(player);
        }
        return this;
    }

    /**
     * Setzt die Kopf-Texture nach einem Base64 String. Funktioniert nur bei PLAYER_HEAD.
     */
    public ItemBuilder setCustomSkull(String base64) {
        if (meta instanceof SkullMeta skullMeta) {
            PlayerProfile profile = Bukkit.createProfile(UUID.randomUUID());
            profile.setProperty(new ProfileProperty("textures", base64));
            skullMeta.setPlayerProfile(profile);
        }
        return this;
    }

    public ItemBuilder setBasePotionType(PotionType potionType) {
        if(meta instanceof PotionMeta potionMeta) {
            potionMeta.setBasePotionType(potionType);
        }
        return this;
    }

    public ItemBuilder addCustomPotionEffect(PotionEffect effect, boolean overwrite) {
        if(meta instanceof PotionMeta potionMeta) {
            potionMeta.addCustomEffect(effect, overwrite);
        }
        return this;
    }

    public ItemBuilder setPotionColor(Color color) {
        if(meta instanceof PotionMeta potionMeta) {
            potionMeta.setColor(color);
        }
        return this;
    }

    /**
     * Nutzt den modernen 1.21+ Glint-Override (Glow ohne Verzauberung)
     */
    public ItemBuilder setGlow(boolean glow) {
        meta.setEnchantmentGlintOverride(glow);
        return this;
    }

    // --- Standard-Methoden ---

    public ItemBuilder addFlag(ItemFlag... flags) {
        meta.addItemFlags(flags);
        return this;
    }

    public ItemBuilder addEnchant(Enchantment ench, int level) {
        meta.addEnchant(ench, level, true);
        return this;
    }

    public ItemBuilder setCustomModelDataFloat(float value) {
        CustomModelDataComponent customModelData = meta.getCustomModelDataComponent();
        customModelData.setFloats(List.of(value));
        meta.setCustomModelDataComponent(customModelData);
        return this;
    }

    public <T> ItemBuilder setData(
            NamespacedKey key,
            PersistentDataType<?, T> type,
            T value
    ) {
        meta.getPersistentDataContainer().set(key, type, value);
        return this;
    }

    public ItemStack build() {
        item.setItemMeta(meta);
        return item;
    }
}