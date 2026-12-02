package dev.anvilcraft.addon.geore.registry;

import java.util.List;

public final class ModMaterials {
    public static final List<Material> MATERIALS = List.of(
        new Material("coal", "Coal Geode", "煤炭晶洞", 0x2E2E2E),
        new Material("copper", "Copper Geode", "铜晶洞", 0xC26B4C),
        new Material("diamond", "Diamond Geode", "钻石晶洞", 0x239698),
        new Material("emerald", "Emerald Geode", "绿宝石晶洞", 0x1C9829),
        new Material("gold", "Gold Geode", "金晶洞", 0xEB9D0E),
        new Material("iron", "Iron Geode", "铁晶洞", 0x887455),
        new Material("lapis", "Lapis Geode", "青金石晶洞", 0x2A53C8),
        new Material("quartz", "Quartz Geode", "石英晶洞", 0xB6A48E),
        new Material("redstone", "Redstone Geode", "红石晶洞", 0x960606),
        new Material("glowstone", "Glowstone Geode", "荧石晶洞", 0xB8956C),
        new Material("ancient_debris", "Ancient Debris Geode", "远古残骸晶洞", 0x5D342C),
        new Material("ruby", "Ruby Geode", "红宝石晶洞", 0xC81D2E),
        new Material("sapphire", "Sapphire Geode", "蓝宝石晶洞", 0x0E00E0),
        new Material("topaz", "Topaz Geode", "黄玉晶洞", 0xFFB856),
        new Material("zinc", "Zinc Geode", "锌晶洞", 0xA7BDAC),
        new Material("uraninite", "Uraninite Geode", "晶质铀矿晶洞", 0x00D512),
        new Material("black_quartz", "Black Quartz Geode", "黑石英晶洞", 0x415764),
        new Material("monazite", "Monazite Geode", "独居石晶洞", 0x91358B),
        new Material("aluminum", "Aluminum Geode", "铝晶洞", 0x8FB2CB),
        new Material("lead", "Lead Geode", "铅晶洞", 0x797285),
        new Material("nickel", "Nickel Geode", "镍晶洞", 0x8B8E68),
        new Material("osmium", "Osmium Geode", "锇晶洞", 0x7A9E96),
        new Material("platinum", "Platinum Geode", "铂晶洞", 0x5F6C80),
        new Material("silver", "Silver Geode", "银晶洞", 0x727272),
        new Material("tin", "Tin Geode", "锡晶洞", 0xB0C4BD),
        new Material("tungsten", "Tungsten Geode", "钨晶洞", 0x584A73),
        new Material("uranium", "Uranium Geode", "铀晶洞", 0x00FC15),
        new Material("allthemodium", "Allthemodium Geode", "寰宇金属晶洞", 0xF2A61D),
        new Material("vibranium", "Vibranium Geode", "振金晶洞", 0x26DE88),
        new Material("unobtainium", "Unobtainium Geode", "难得素晶洞", 0xA82CE3),
        new Material("titanium", "Titanium Geode", "钛晶洞", 0x8F9AA6)
    );

    private ModMaterials() {
    }

    public record Material(String name, String englishName, String chineseName, int color) {
    }
}
