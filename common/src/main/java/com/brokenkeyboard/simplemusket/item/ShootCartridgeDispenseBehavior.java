package com.brokenkeyboard.simplemusket.item;

import com.brokenkeyboard.simplemusket.Constants;
import com.brokenkeyboard.simplemusket.platform.Services;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.Vec3;

public record ShootCartridgeDispenseBehavior() implements DispenseBehavior {

    public static final ShootCartridgeDispenseBehavior INSTANCE = new ShootCartridgeDispenseBehavior();
    public static final MapCodec<ShootCartridgeDispenseBehavior> MAP_CODEC = MapCodec.unit(new ShootCartridgeDispenseBehavior());
    private static final Vec3 POSITION_OFFSET = new Vec3(0, 0.1, 0);

    @Override
    public DispenseResult execute(BlockSource source, ItemStack dispensed) {
        ServerLevel level = source.level();
        Direction direction = source.state().getValue(DispenserBlock.FACING);
        Position position = DispenserBlock.getDispensePosition(source, 0.7, POSITION_OFFSET);
        Item dispensedItem = dispensed.getItem();
        if (dispensedItem instanceof BulletItem bulletItem) {
            Projectile.spawnProjectileUsingShoot(bulletItem.asProjectile(level, position, dispensed, direction), level, dispensed, direction.getStepX(), direction.getStepY(), direction.getStepZ(), Constants.BULLET_VELOCITY, 0.5F);
            dispensed.shrink(1);
            return DispenseResult.success(dispensed);
        } else {
            return DispenseResult.failure();
        }
    }

    @Override
    public void playSuccessSound(BlockSource source) {
        Services.PLATFORM.playSound(SoundSource.BLOCKS, source.level(), source.center());
    }

    @Override
    public void playAnimation(BlockSource source, Direction direction) {
        MusketItem.spawnParticles(source.level(),
                new Vec3(source.pos().getX(), source.pos().getY(), source.pos().getZ()),
                new Vec3(direction.getStepX(), direction.getStepY(), direction.getStepZ()));
    }

    @Override
    public MapCodec<? extends DispenseBehavior> codec() {
        return MAP_CODEC;
    }
}
