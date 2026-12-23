package mx.angelDL_.api.ability;

import com.google.gson.annotations.SerializedName;

public class AbilityEffect {
    @SerializedName("type")
    private EffectType type;

    @SerializedName("amplifier")
    private int amplifier;

    @SerializedName("durationTicks")
    private int durationTicks;

    @SerializedName("isPassive")
    private boolean isPassive;

    @SerializedName("cooldownTicks")
    private int cooldownTicks;

    public AbilityEffect() {}

    public AbilityEffect(EffectType type, int amplifier, int durationTicks, boolean isPassive, int cooldownTicks) {
        this.type = type;
        this.amplifier = amplifier;
        this.durationTicks = durationTicks;
        this.isPassive = isPassive;
        this.cooldownTicks = cooldownTicks;
    }

    public EffectType getType() {
        return type;
    }

    public void setType(EffectType type) {
        this.type = type;
    }

    public int getAmplifier() {
        return amplifier;
    }

    public void setAmplifier(int amplifier) {
        this.amplifier = amplifier;
    }

    public int getDurationTicks() {
        return durationTicks;
    }

    public void setDurationTicks(int durationTicks) {
        this.durationTicks = durationTicks;
    }

    public boolean isPassive() {
        return isPassive;
    }

    public void setPassive(boolean passive) {
        isPassive = passive;
    }

    public int getCooldownTicks() {
        return cooldownTicks;
    }

    public void setCooldownTicks(int cooldownTicks) {
        this.cooldownTicks = cooldownTicks;
    }

    public boolean hasCooldown() {
        return cooldownTicks > 0;
    }

    public boolean isInfinite() {
        return durationTicks == 0;
    }
}