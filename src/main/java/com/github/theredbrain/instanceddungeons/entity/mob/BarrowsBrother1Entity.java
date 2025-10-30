package com.github.theredbrain.instanceddungeons.entity.mob;

import com.github.theredbrain.instanceddungeons.entity.mob.animation.BarrowsBrotherDispatcher;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import mod.azure.azurelib.common.util.MoveAnalysis;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.World;
import net.tslat.smartbrainlib.api.SmartBrainOwner;
import net.tslat.smartbrainlib.api.core.BrainActivityGroup;
import net.tslat.smartbrainlib.api.core.SmartBrainProvider;
import net.tslat.smartbrainlib.api.core.behaviour.FirstApplicableBehaviour;
import net.tslat.smartbrainlib.api.core.behaviour.OneRandomBehaviour;
import net.tslat.smartbrainlib.api.core.behaviour.custom.attack.AnimatableMeleeAttack;
import net.tslat.smartbrainlib.api.core.behaviour.custom.look.LookAtTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.misc.Idle;
import net.tslat.smartbrainlib.api.core.behaviour.custom.move.MoveToWalkTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.path.SetRandomWalkTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.path.SetWalkTargetToAttackTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.InvalidateAttackTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.SetPlayerLookTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.SetRandomLookTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.TargetOrRetaliate;
import net.tslat.smartbrainlib.api.core.sensor.ExtendedSensor;
import net.tslat.smartbrainlib.api.core.sensor.vanilla.HurtBySensor;
import net.tslat.smartbrainlib.api.core.sensor.vanilla.NearbyLivingEntitySensor;

import java.util.List;

public class BarrowsBrother1Entity extends BarrowsBrotherEntity implements SmartBrainOwner<BarrowsBrother1Entity> {
	public final BarrowsBrotherDispatcher<BarrowsBrother1Entity> dispatcher;
	public final MoveAnalysis moveAnalysis;
	private final ServerBossBar bossBar;

	public BarrowsBrother1Entity(EntityType<? extends BarrowsBrotherEntity> entityType, World world) {
		super(entityType, world);
		this.dispatcher = new BarrowsBrotherDispatcher<>(this);
		this.moveAnalysis = new MoveAnalysis(this);
		this.bossBar = (ServerBossBar) (new ServerBossBar(this.getDisplayName(), BossBar.Color.PURPLE, BossBar.Style.PROGRESS));
	}

	public static DefaultAttributeContainer.Builder createBarrowsBrother1Attributes() {
		return BarrowsBrotherEntity.createBarrowsBrotherAttributes()
//				.add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.63F)
//				.add(EntityAttributes.GENERIC_MAX_HEALTH, 30.0)
//				.add(EntityAttributes.GENERIC_FOLLOW_RANGE, 24.0)
//				.add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 3.0)
				;
	}

	@Override
	protected Brain.Profile<?> createBrainProfile() {
		return new SmartBrainProvider<>(this);
	}

	@Override
	protected void initDataTracker(DataTracker.Builder builder) {
		super.initDataTracker(builder);
	}

	@Override
	public void writeCustomDataToNbt(NbtCompound nbt) {

		super.writeCustomDataToNbt(nbt);

	}

	@Override
	public void readCustomDataFromNbt(NbtCompound nbt) {

		super.readCustomDataFromNbt(nbt);

	}

//	public ItemStack getHardCodedEquipmentForSlot(EquipmentSlot equipmentSlot) {
//		switch (equipmentSlot) {
//			case HEAD:
//				return Items.DIAMOND_HELMET.getDefaultStack();
//			case CHEST:
//				return Items.DIAMOND_CHESTPLATE.getDefaultStack();
//			case LEGS:
//				return Items.DIAMOND_LEGGINGS.getDefaultStack();
//			case FEET:
//				return Items.DIAMOND_BOOTS.getDefaultStack();
//			case MAINHAND:
//				return Items.DIAMOND_SWORD.getDefaultStack();
//			case OFFHAND:
//				return Items.SHIELD.getDefaultStack();
//			default:
//				return ItemStack.EMPTY;
//		}
//	}

//	@Override
//	protected SoundEvent getAmbientSound() {
//		return SoundEvents.ENTITY_BLAZE_AMBIENT;
//	}
//
//	@Override
//	protected SoundEvent getHurtSound(DamageSource source) {
//		return SoundEvents.ENTITY_BLAZE_HURT;
//	}
//
//	@Override
//	protected SoundEvent getDeathSound() {
//		return SoundEvents.ENTITY_BLAZE_DEATH;
//	}

	@Override
	public void mobTick() {
		super.mobTick();

		tickBrain(this);

		moveAnalysis.update();

		if (this.getWorld().isClient()) {
			boolean isMovingOnGround = moveAnalysis.isMovingHorizontally() && this.isOnGround();
			Runnable animationRunner;
			if (!this.isAlive()) { // if dead, play death animation
				animationRunner = dispatcher::death;
			} else if (isMovingOnGround) {
				if (this.isAttacking()) { // if moving and aggressive, play running
					animationRunner = dispatcher::run;
				} else { // if moving but not aggressive play walk
					animationRunner = dispatcher::walk;
				}
			} else { // Play the default idle animation
				animationRunner = dispatcher::idle;
			}
			animationRunner.run();
		}

		this.bossBar.setPercent(this.getHealth() / this.getMaxHealth());
	}

	@Override
	public void onStartedTrackingBy(ServerPlayerEntity player) {
		super.onStartedTrackingBy(player);
		this.bossBar.addPlayer(player);
	}

	@Override
	public void onStoppedTrackingBy(ServerPlayerEntity player) {
		super.onStoppedTrackingBy(player);
		this.bossBar.removePlayer(player);
	}

	@Override
	public List<ExtendedSensor<BarrowsBrother1Entity>> getSensors() {
		return ObjectArrayList.of(
				new NearbyLivingEntitySensor<>(), // This tracks nearby entities
				new HurtBySensor<>()                // This tracks the last damage source and attacker
		);
	}

	@Override
	public BrainActivityGroup<BarrowsBrother1Entity> getCoreTasks() { // These are the tasks that run all the time (usually)
		return BrainActivityGroup.coreTasks(
				new LookAtTarget<>(),                      // Have the entity turn to face and look at its current look target
				new MoveToWalkTarget<>());                 // Walk towards the current walk target
	}

	@Override
	public BrainActivityGroup<BarrowsBrother1Entity> getIdleTasks() { // These are the tasks that run when the mob isn't doing anything else (usually)
		return BrainActivityGroup.idleTasks(
				new FirstApplicableBehaviour<BarrowsBrother1Entity>(      // Run only one of the below behaviours, trying each one in order. Include the generic type because JavaC is silly
						new TargetOrRetaliate<>(),            // Set the attack target and walk target based on nearby entities
						new SetPlayerLookTarget<>(),          // Set the look target for the nearest player
						new SetRandomLookTarget<>()),         // Set a random look target
				new OneRandomBehaviour<>(                 // Run a random task from the below options
						new SetRandomWalkTarget<>(),          // Set a random walk target to a nearby position
						new Idle<>().runFor(entity -> entity.getRandom().nextBetween(30, 60)))); // Do nothing for 1.5->3 seconds
	}

	@Override
	public BrainActivityGroup<BarrowsBrother1Entity> getFightTasks() { // These are the tasks that handle fighting
		return BrainActivityGroup.fightTasks(
				new InvalidateAttackTarget<>(), // Cancel fighting if the target is no longer valid
				new SetWalkTargetToAttackTarget<>(),      // Set the walk target to the attack target
				new AnimatableMeleeAttack<>(0).whenStarting((entity) -> this.dispatcher.meleeAttackRegular()) // Melee attack the target if close enough
		);
	}
}
