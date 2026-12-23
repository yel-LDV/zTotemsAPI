package mx.angelDL_.api.ability;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class TotemAbility {
    @SerializedName("cooldownMessage")
    private String cooldownMessage = "&cHabilidad en cooldown: &f{X}s";

    @SerializedName("effects")
    private List<AbilityEffect> effects = new ArrayList<>();

    public TotemAbility() {}

    public TotemAbility(List<AbilityEffect> effects) {
        this.effects = effects;
    }

    public TotemAbility(String cooldownMessage, List<AbilityEffect> effects) {
        this.cooldownMessage = cooldownMessage;
        this.effects = effects;
    }

    public String getCooldownMessage() {
        return cooldownMessage;
    }

    public void setCooldownMessage(String cooldownMessage) {
        this.cooldownMessage = cooldownMessage;
    }

    public List<AbilityEffect> getEffects() {
        return effects;
    }

    public void setEffects(List<AbilityEffect> effects) {
        this.effects = effects;
    }

    public void addEffect(AbilityEffect effect) {
        this.effects.add(effect);
    }

    public boolean hasPassiveEffects() {
        for (AbilityEffect effect : effects) {
            if (effect.isPassive()) return true;
        }
        return false;
    }

    public boolean hasActiveEffects() {
        for (AbilityEffect effect : effects) {
            if (!effect.isPassive()) return true;
        }
        return false;
    }

    public List<AbilityEffect> getPassiveEffects() {
        List<AbilityEffect> passive = new ArrayList<>();
        for (AbilityEffect effect : effects) {
            if (effect.isPassive()) passive.add(effect);
        }
        return passive;
    }

    public List<AbilityEffect> getActiveEffects() {
        List<AbilityEffect> active = new ArrayList<>();
        for (AbilityEffect effect : effects) {
            if (!effect.isPassive()) active.add(effect);
        }
        return active;
    }

    public boolean isEmpty() {
        return effects == null || effects.isEmpty();
    }

    public String formatCooldownMessage(int remainingSeconds) {
        if (cooldownMessage == null) {
            return "&cHabilidad en cooldown: &f" + remainingSeconds + "s";
        }
        return cooldownMessage.replace("{X}", String.valueOf(remainingSeconds));
    }
}