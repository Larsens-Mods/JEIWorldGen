package de.larsensmods.jeiworldgen.client.utils;

import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.Locale;

public record BiomeLabel(String id, String name) {

    public static BiomeLabel of(ResourceLocation biome){
        String id = biome.toString();
        String name = Component.translatableWithFallback(Util.makeDescriptionId("biome", biome), id).getString();
        return new BiomeLabel(id, name);
    }

    public String withId(){
        return name.equals(id) ? id : name + " (" + id + ")";
    }

    public boolean matches(String lowerCaseQuery){
        return id.contains(lowerCaseQuery) || name.toLowerCase(Locale.ROOT).contains(lowerCaseQuery);
    }
}
