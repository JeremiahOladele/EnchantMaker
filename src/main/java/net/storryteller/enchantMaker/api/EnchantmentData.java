package net.storryteller.enchantMaker.api;

import net.storryteller.enchantMaker.api.enums.EnchantTriggers;

import java.util.List;

public class EnchantmentData {
    private String enchantmentName;
    private int maxEnchantmentLevel;
    private List<EnchantTriggers> triggers;

    public EnchantmentData() {}

    public EnchantmentData(String enchantmentName, int maxEnchantmentLevel, List<EnchantTriggers> triggers) {
        this.enchantmentName = enchantmentName;
        this.maxEnchantmentLevel = maxEnchantmentLevel;
        this.triggers = triggers;
    }

    public String getEnchantmentName() {
        return enchantmentName;
    }

    public void setEnchantmentName(String enchantmentName) {
        this.enchantmentName = enchantmentName;
    }

    public int getMaxEnchantmentLevel() {
        return maxEnchantmentLevel;
    }

    public void setMaxEnchantmentLevel(int maxEnchantmentLevel) {
        this.maxEnchantmentLevel = maxEnchantmentLevel;
    }

    public List<EnchantTriggers> getTriggers() {
        return triggers;
    }

    public void setTriggers(List<EnchantTriggers> triggers) {
        this.triggers = triggers;
    }
}
