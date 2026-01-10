package dev.wap.utils.block;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;

import java.util.ArrayList;

public class BlockRegion {

    ArrayList<Location> locations;
    Location loc1;
    Location loc2;
    int minX;
    int minY;
    int minZ;
    int maxX;
    int maxZ;
    int maxY;

    public BlockRegion(Location location1, Location location2) {
        this.loc1 = location1;
        this.loc2 = location2;

        minX = Math.min(loc1.getBlockX(), loc2.getBlockX());
        maxX = Math.max(loc1.getBlockX(), loc2.getBlockX());
        minY = Math.min(loc1.getBlockY(), loc2.getBlockY());
        maxY = Math.max(loc1.getBlockY(), loc2.getBlockY());
        minZ = Math.min(loc1.getBlockZ(), loc2.getBlockZ());
        maxZ = Math.max(loc1.getBlockZ(), loc2.getBlockZ());

        locations = new ArrayList<Location>();
        for(int x = minX; x <= maxX; x++) {
            for(int y = minY; y <= maxY; y++) {
                for(int z = minZ; z <= maxZ; z++) {
                    Location currentLoc = new Location(loc1.getWorld(), x, y ,z);
                    locations.add(currentLoc);
                }
            }
        }
    }

    public BlockRegion getInnerRegion() {
        return new BlockRegion(new Location(loc1.getWorld(), minX, minY, minZ).add(1, 1, 1), new Location(loc1.getWorld(), maxX, maxY, maxZ).add(-1, -1, -1));
    }

    public BlockRegion getOuterRegion() {
        return new BlockRegion(new Location(loc1.getWorld(), minX, minY, minZ).add(-1, -1, -1), new Location(loc1.getWorld(), maxX, maxY, maxZ).add(1, 1, 1));

    }

    public void set(Material type) {
        if(loc1.getWorld().getName() != loc2.getWorld().getName()) return;

        int minX = Math.min(loc1.getBlockX(), loc2.getBlockX());
        int maxX = Math.max(loc1.getBlockX(), loc2.getBlockX());
        int minY = Math.min(loc1.getBlockY(), loc2.getBlockY());
        int maxY = Math.max(loc1.getBlockY(), loc2.getBlockY());
        int minZ = Math.min(loc1.getBlockZ(), loc2.getBlockZ());
        int maxZ = Math.max(loc1.getBlockZ(), loc2.getBlockZ());

        for(int x = minX; x <= maxX; x++) {
            for(int y = minY; y <= maxY; y++) {
                for(int z = minZ; z <= maxZ; z++) {
                    Location currentLoc = new Location(loc1.getWorld(), x, y ,z);
                    Block block = currentLoc.getBlock();
                    block.setType(type);
                }
            }
        }
    }

    public void replace(Material toReplace, Material replaceWith) {
        if(loc1.getWorld().getName() != loc2.getWorld().getName()) return;

        int minX = Math.min(loc1.getBlockX(), loc2.getBlockX());
        int maxX = Math.max(loc1.getBlockX(), loc2.getBlockX());
        int minY = Math.min(loc1.getBlockY(), loc2.getBlockY());
        int maxY = Math.max(loc1.getBlockY(), loc2.getBlockY());
        int minZ = Math.min(loc1.getBlockZ(), loc2.getBlockZ());
        int maxZ = Math.max(loc1.getBlockZ(), loc2.getBlockZ());

        for(int x = minX; x <= maxX; x++) {
            for(int y = minY; y <= maxY; y++) {
                for(int z = minZ; z <= maxZ; z++) {
                    Location currentLoc = new Location(loc1.getWorld(), x, y ,z);
                    Block block = currentLoc.getBlock();
                    if(block.getType() == toReplace) {
                        block.setType(replaceWith);
                    }
                }
            }
        }
    }

    public ArrayList<Location> getLocations() {
        return locations;
    }

    public int getMaxX() {
        return maxX;
    }

    public int getMaxY() {
        return maxY;
    }

    public int getMaxZ() {
        return maxZ;
    }

    public int getMinX() {
        return minX;
    }

    public int getMinY() {
        return minY;
    }

    public int getMinZ() {
        return minZ;
    }

    public World getWorld() {
        return loc1.getWorld();
    }

    public Location getMinLocation() {
        return new Location(getWorld(), minX, minY, minZ);
    }

    public Location getMaxLocation() {
        return new Location(getWorld(), maxX, maxY, maxZ);
    }
}