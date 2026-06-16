package net.mateo.duckmod.entity.behavior.goose;

import net.mateo.duckmod.entity.custom.GooseEntity;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;

public class GooseAnimationBehavior {
    private final GooseEntity goose;

    public final AnimationState runAnimationState       = new AnimationState();
    public final AnimationState walkRunTransitionState  = new AnimationState();
    public int walkRunTransitionTimeout = 0;
    public final AnimationState runWalkTransitionState  = new AnimationState();
    public int runWalkTransitionTimeout = 0;

    public final AnimationState jumpAnimationState      = new AnimationState();
    public int jumpAnimationTimeout = 0;

    public final AnimationState attackAnimationState    = new AnimationState();
    public int attackAnimationTimeout = 0;

    public final AnimationState hissAnimationState      = new AnimationState();
    public int hissAnimationTimeout = 0;

    public final AnimationState eatAnimationState       = new AnimationState();
    public final AnimationState loveAnimationState      = new AnimationState();
    // Animal.loveTime is server-only; GooseEntity.handleEntityEvent sets this on the client.
    public int clientLoveTimer = 0;

    public final AnimationState idleAnimationState      = new AnimationState();
    public int idleAnimationTimeout = 0;
    public int idleVariant = 0;

    public GooseAnimationBehavior(GooseEntity goose) {
        this.goose = goose;
    }

    public void setupAnimationStates() {
        // JUMP — force always applies; animation is suppressed when ridden so run continues
        if (goose.getWaterBehavior().shouldPlayWaterJump()
                && !jumpAnimationState.isStarted()
                && !goose.isDuckSitting()) {
            this.jumpAnimationTimeout = 16;
            goose.getWaterBehavior().activateJumpCooldown();
            Vec3 viewVec = goose.getViewVector(1.0F);
            goose.setDeltaMovement(viewVec.x * 0.4D, 0.4D, viewVec.z * 0.4D);
            if (goose.getControllingPassenger() == null) {
                this.jumpAnimationState.start(goose.tickCount);
            }
        }
        if (this.jumpAnimationTimeout > 0) this.jumpAnimationTimeout--;
        else if (jumpAnimationState.isStarted()) jumpAnimationState.stop();

        // WALK→RUN TRANSITION + RUN + RUN→WALK TRANSITION
        boolean wasInRun = runAnimationState.isStarted() || walkRunTransitionState.isStarted();
        boolean nowRunning = isRunning();
        if (nowRunning) {
            // Cancel any in-progress run→walk deceleration
            runWalkTransitionState.stop();
            runWalkTransitionTimeout = 0;

            if (!runAnimationState.isStarted() && !walkRunTransitionState.isStarted()) {
                // GOOSE_WALK_RUN is 0.1667 s; give it ~4 ticks then switch to full run
                this.walkRunTransitionTimeout = 4;
                this.walkRunTransitionState.start(goose.tickCount);
            }
            if (walkRunTransitionTimeout > 0) {
                walkRunTransitionTimeout--;
            } else {
                walkRunTransitionState.stop();
                runAnimationState.startIfStopped(goose.tickCount);
            }
        } else {
            if (wasInRun) {
                // Just stopped running — play reverse transition (GOOSE_RUN_WALK, 0.1 s = 2 ticks)
                walkRunTransitionState.stop();
                runAnimationState.stop();
                walkRunTransitionTimeout = 0;
                runWalkTransitionTimeout = 2;
                runWalkTransitionState.start(goose.tickCount);
            }
            if (runWalkTransitionTimeout > 0) {
                runWalkTransitionTimeout--;
            } else {
                runWalkTransitionState.stop();
            }
        }

        // EAT
        if (goose.isEating()) eatAnimationState.startIfStopped(goose.tickCount);
        else eatAnimationState.stop();

        // LOVE — clientLoveTimer is set via GooseEntity.handleEntityEvent(18) and counts down here
        if (clientLoveTimer > 0) {
            clientLoveTimer--;
            loveAnimationState.startIfStopped(goose.tickCount);
        } else {
            loveAnimationState.stop();
        }

        // ATTACK
        if (goose.isAttacking() && attackAnimationTimeout <= 0) {
            attackAnimationTimeout = 20;
            attackAnimationState.start(goose.tickCount);
        } else {
            --this.attackAnimationTimeout;
        }
        if (!goose.isAttacking()) attackAnimationState.stop();

        // HISS (timeout-driven, triggered via triggerHissAnimation)
        if (hissAnimationTimeout > 0) hissAnimationTimeout--;
        else hissAnimationState.stop();

        // IDLE CHILL — random variant, only when truly still
        boolean isIdle = !nowRunning
                && !runWalkTransitionState.isStarted()
                && !goose.isEating()
                && clientLoveTimer == 0
                && !jumpAnimationState.isStarted()
                && !goose.isDuckSitting()
                && goose.getDeltaMovement().horizontalDistanceSqr() < 1.0E-4;
        if (isIdle) {
            if (idleAnimationState.isStarted()) {
                if (--idleAnimationTimeout <= 0) {
                    idleAnimationState.stop();
                    idleAnimationTimeout = 20 + goose.getRandom().nextInt(80);
                }
            } else if (idleAnimationTimeout > 0) {
                idleAnimationTimeout--;
            } else {
                idleVariant = goose.getRandom().nextInt(3);
                idleAnimationState.start(goose.tickCount);
                idleAnimationTimeout = 20; // all CHILL animations are 1.0 s = 20 ticks
            }
        } else {
            idleAnimationState.stop();
            idleAnimationTimeout = 0;
        }
    }

    public void triggerHissAnimation() {
        if (goose.level().isClientSide) {
            hissAnimationTimeout = 50;
            hissAnimationState.start(goose.tickCount);
        }
    }

    public boolean isRunning() {
        if (goose.isDuckSitting() || goose.isPreparingNest() || goose.isOrderedToSit()) return false;
        double motionSq = goose.getDeltaMovement().horizontalDistanceSqr();
        if (goose.getControllingPassenger() != null) {
            // When ridden: use speed threshold so the run animation matches player movement
            return motionSq > 0.01;
        }
        // When free: only show run animation while actively chasing/attacking, not during normal walking
        boolean isAggressive = goose.isAttacking() || goose.getTarget() != null;
        return isAggressive && motionSq > 1.0E-4;
    }

    public void updateWalkAnimation(float pPartialTick) {
        float f;
        if (goose.getPose() == Pose.STANDING
                && !goose.isDuckSitting()
                && !goose.isPreparingNest()
                && !jumpAnimationState.isStarted()
                && !goose.isOrderedToSit()) {
            f = Math.min(pPartialTick * 6F, 1f);
        } else {
            f = 0f;
        }
        goose.walkAnimation.update(f, 0.2f);
    }
}
