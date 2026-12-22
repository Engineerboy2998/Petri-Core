package petrifiedworld.common;

import com.gregtechceu.gtceu.api.item.tool.behavior.IToolBehavior;

import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SpearBehaviour implements IToolBehavior {

    public static final SpearBehaviour INSTANCE = new SpearBehaviour();

    @Override
    public void hitEntity(@NotNull ItemStack stack, @NotNull LivingEntity target, @NotNull LivingEntity attacker) {
        if (!target.level().isClientSide) {
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40), attacker);
        }
    }

    @Override
    public void addInformation(@NotNull ItemStack stack, @Nullable Level world,
                               @NotNull List<Component> tooltip, @NotNull TooltipFlag flag) {
        tooltip.add(Component.translatable("item.petri.tool.spear.tooltip"));
    }
}
