package net.mateo.duckmod.entity.custom;

import net.mateo.duckmod.entity.ModEntities;
import net.mateo.duckmod.entity.ai.DuckAttackGoal;
import net.mateo.duckmod.entity.behavior.goose.GooseAnimationBehavior;
import net.mateo.duckmod.entity.ai.DuckFlockGoal;
import net.mateo.duckmod.entity.ai.DuckGoToLandGoal;
import net.mateo.duckmod.entity.ai.DuckGoToWaterGoal;
import net.mateo.duckmod.entity.ai.DuckSwimToDeepWaterGoal;
import net.mateo.duckmod.item.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class GooseEntity extends DuckEntity implements PlayerRideable {

    private final GooseAnimationBehavior gooseAnimationBehavior;

    public GooseEntity(EntityType<? extends TamableAnimal> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.gooseAnimationBehavior = new GooseAnimationBehavior(this);
    }

    public GooseAnimationBehavior getGooseAnimationBehavior() {
        return gooseAnimationBehavior;
    }

    @Override
    protected void setupAnimationStatesForTick() {
        gooseAnimationBehavior.setupAnimationStates();
    }

    @Override
    public void handleEntityEvent(byte pId) {
        super.handleEntityEvent(pId);
        if (pId == 18 && this.level().isClientSide) {
            gooseAnimationBehavior.clientLoveTimer = 600;
        }
    }

    @Override
    protected void updateWalkAnimation(float pPartialTick) {
        gooseAnimationBehavior.updateWalkAnimation(pPartialTick);
    }

    @Override
    public void triggerHissAnimation() {
        gooseAnimationBehavior.triggerHissAnimation();
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pPose) {
        if (this.isBaby()) {
            return EntityDimensions.scalable(0.6F, 0.7F);
        }
        return EntityDimensions.scalable(0.75F, 0.8F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return TamableAnimal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 6.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 1.0D)
                .add(Attributes.FOLLOW_RANGE, 16.0D)
                .add(Attributes.ATTACK_KNOCKBACK, 1.5D);
    }

    @Override
    public void setTame(boolean pTamed, boolean pApplyTamingSideEffects) {
        super.setTame(pTamed, pApplyTamingSideEffects);
        if (pTamed) {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(10.0D);
            this.setHealth(10.0F);
        } else {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(6.0D);
        }
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();

        this.goalSelector.getAvailableGoals()
                .removeIf(w -> w.getGoal() instanceof DuckFlockGoal);

        this.targetSelector.getAvailableGoals()
                .removeIf(w -> w.getPriority() == 4 && w.getGoal() instanceof NearestAttackableTargetGoal);
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Player.class,
                5, true, false,
                entity -> {
                    if (!(entity instanceof Player player)) return false;
                    if (this.isTame()) return this.isAngryAt(player);
                    return !player.isCreative() && !player.isSpectator();
                }) {
            @Override public boolean canUse() {
                return !isPreparingNest() && super.canUse();
            }
        });
    }

    @Override
    @Nullable
    protected SoundEvent getAmbientSound() {
        return null;
    }

    @Override
    @Nullable
    protected SoundEvent getHurtSound(DamageSource pDamageSource) {
        return null;
    }

    @Override
    @Nullable
    protected SoundEvent getDeathSound() {
        return null;
    }

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource pSource, boolean pRecentlyHit) {
        super.dropCustomDeathLoot(level, pSource, pRecentlyHit);

        int duckAmount = 2 + this.random.nextInt(2);
        if (this.isOnFire()) {
            ItemEntity item = this.spawnAtLocation(ModItems.COOKED_DUCK.get(), duckAmount);
            if (item != null) item.setPos(this.getX(), this.getY() + 0.2, this.getZ());
        } else {
            ItemEntity item = this.spawnAtLocation(ModItems.RAW_DUCK.get(), duckAmount);
            if (item != null) item.setPos(this.getX(), this.getY() + 0.2, this.getZ());
        }

        int featherAmount = this.random.nextInt(3);
        if (featherAmount > 0) {
            ItemEntity featherItem = this.spawnAtLocation(Items.FEATHER, featherAmount);
            if (featherItem != null) featherItem.setPos(this.getX(), this.getY() + 0.2, this.getZ());
        }
    }

    @Override
    @Nullable
    public GooseEntity getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) {
        GooseEntity baby = ModEntities.GOOSE.get().create(pLevel);
        if (baby != null) {
            baby.setVariant(this.getVariant());

            if (this.isTame()) {
                UUID uuid = this.getOwnerUUID();
                if (uuid != null) {
                    baby.setOwnerUUID(uuid);
                    baby.setTame(true, true);
                }
            } else {
                baby.setTame(false, false);
            }
        }
        return baby;
    }

    @Override
    public boolean canMate(Animal pOtherAnimal) {
        if (pOtherAnimal == this) {
            return false;
        } else if (!(pOtherAnimal instanceof GooseEntity)) {
            return false;
        } else {
            GooseEntity otherGoose = (GooseEntity) pOtherAnimal;

            if (this.isTame() != otherGoose.isTame()) {
                return false;
            }

            if (this.isTame() && otherGoose.isOrderedToSit()) {
                return false;
            }

            return this.isInLove() && otherGoose.isInLove();
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (itemstack.isEmpty() && this.isTame() && this.isOwnedBy(player) && !this.isBaby()) {
            if (!this.level().isClientSide) {
                player.startRiding(this);
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }

        if (!itemstack.isEmpty() && this.isTame() && !isFood(itemstack) && this.isOwnedBy(player)) {
            if (!this.level().isClientSide) {
                this.setOrderedToSit(!this.isOrderedToSit());
                this.setJumping(false);
                this.getNavigation().stop();
                this.setTarget(null);
            }
            return InteractionResult.SUCCESS;
        }

        return super.mobInteract(player, hand);
    }

    @Override
    protected double getDefaultGravity() {
        return 0.08D;
    }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger() {
        Entity passenger = this.getFirstPassenger();
        if (passenger instanceof Player player && this.isTame() && this.isOwnedBy(player)) {
            return player;
        }
        return null;
    }

    @Override
    public void travel(Vec3 pTravelVector) {
        if (this.isAlive() && this.isVehicle()) {
            LivingEntity rider = this.getControllingPassenger();
            if (rider instanceof Player) {
                this.getNavigation().stop();

                this.setYRot(rider.getYRot());
                this.yRotO = this.getYRot();
                this.setXRot(rider.getXRot() * 0.5F);
                this.setRot(this.getYRot(), this.getXRot());
                this.yBodyRot = this.getYRot();
                this.yHeadRot = this.yBodyRot;

                float strafe = rider.xxa * 0.5F;
                float forward = rider.zza;
                if (forward <= 0.0F) forward *= 0.25F;

                float baseSpeed = (float) this.getAttributeValue(Attributes.MOVEMENT_SPEED);

                if (this.isInWater()) {
                    double rawWaterLevel = this.getWaterBehavior().getWaterLevel();
                    double targetY = (rawWaterLevel > -1e100) ? rawWaterLevel - 0.1875D : this.getY();
                    double dy = targetY - this.getY();

                    double vy;
                    boolean exitingWater = false;
                    if (dy > 0.02D) {
                        vy = Math.min(dy * 0.5D, 0.15D);
                    } else {
                        Vec3 look = this.getLookAngle();
                        BlockPos bankPos = BlockPos.containing(
                                this.getX() + look.x * 0.4D,
                                this.getY(),
                                this.getZ() + look.z * 0.4D);
                        double bankTop = bankPos.getY() + 1.0D;
                        boolean nearBank = this.level().getBlockState(bankPos).isSolid()
                                && !this.level().getBlockState(bankPos.above()).isSolid()
                                && bankTop > this.getY()
                                && (bankTop - this.getY()) <= 0.5D;

                        if (nearBank && forward > 0.0F) {
                            vy = 0.3D;
                            exitingWater = true;
                        } else {
                            vy = 0.0D;
                        }
                    }
                    this.setDeltaMovement(this.getDeltaMovement().x, vy, this.getDeltaMovement().z);

                    float waterSpeed = baseSpeed * 0.35F;
                    this.moveRelative(waterSpeed, new Vec3(strafe, 0.0F, forward));
                    this.move(MoverType.SELF, this.getDeltaMovement());

                    Vec3 motion = this.getDeltaMovement();
                    if (exitingWater) {
                        this.setDeltaMovement(motion.x * 0.8D, motion.y - 0.08D, motion.z * 0.8D);
                    } else {
                        this.setDeltaMovement(motion.x * 0.8D, 0.0D, motion.z * 0.8D);
                    }
                } else {
                    if (this.onGround() && forward > 0.0F) {
                        Vec3 look = this.getLookAngle();
                        BlockPos obstaclePos = BlockPos.containing(
                                this.getX() + look.x * 0.7D,
                                this.getY(),
                                this.getZ() + look.z * 0.7D);
                        double obstacleTop = obstaclePos.getY() + 1.0D;
                        boolean hasObstacle = this.level().getBlockState(obstaclePos).isSolid()
                                && !this.level().getBlockState(obstaclePos.above()).isSolid()
                                && (obstacleTop - this.getY()) > 0.05D
                                && (obstacleTop - this.getY()) <= 1.1D;
                        if (hasObstacle) {
                            this.setDeltaMovement(this.getDeltaMovement().x, 0.42D, this.getDeltaMovement().z);
                        }
                    }
                    this.setSpeed(baseSpeed * 0.40F);
                    super.travel(new Vec3(strafe, pTravelVector.y, forward));
                }

                this.calculateEntityAnimation(false);
                return;
            }
        }

        super.travel(pTravelVector);
    }

    public boolean boost() {
        return false;
    }

    @Override
    protected Vec3 getPassengerAttachmentPoint(Entity pPassenger, EntityDimensions dimensions, float partialTick) {
        return new Vec3(0.0D, dimensions.height() * 0.75D, 0.0D);
    }
}
