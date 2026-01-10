package dev.wap.utils.configuration;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.Objects;

public class LocationUtil {

    public static void saveLocation(PaperFile file, String root, Location location) {
        FileConfiguration config = file.config();
        config.set(root + ".world", location.getWorld().getName());
        config.set(root + ".x", location.getX());
        config.set(root + ".y", location.getY());
        config.set(root + ".z", location.getZ());
        config.set(root + ".pitch", location.getPitch());
        config.set(root + ".yaw", location.getYaw());
        file.save();
    }

    public static Location loadLocation(PaperFile file, String root) {
        FileConfiguration config = file.config();
        if(config.contains(root)) {
            World world = Bukkit.getWorld(Objects.requireNonNull(config.getString(root + ".world")));
            double x = config.getDouble(root + ".x");
            double y = config.getDouble(root + ".y");
            double z = config.getDouble(root + ".z");
            float pitch = (float) config.getDouble(root + ".pitch");
            float yaw = (float) config.getDouble(root + ".yaw");
            return new Location(world, x, y, z, yaw, pitch);
        } else
            return null;
    }

}
