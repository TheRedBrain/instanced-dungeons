package com.github.theredbrain.instanceddungeons.entity.mob;

import com.github.theredbrain.instanceddungeons.entity.mob.animation.BarrowsBrother1Dispatcher;
import mod.azure.azurelib.common.util.MoveAnalysis;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class BarrowsBrother1Entity extends BarrowsBrotherEntity {
	public final BarrowsBrother1Dispatcher dispatcher;
	public final MoveAnalysis moveAnalysis;
	private final ServerBossBar bossBar;

//	private static final TrackedData<Integer> NO_INTERACTION_DISPLAY_TIME_LEFT;
//	private static final TrackedData<Integer> HEAD_ROLLING_TIME_LEFT;
//	private static final TrackedData<VillagerData> VILLAGER_DATA;
//	private static final ImmutableList<MemoryModuleType<?>> MEMORY_MODULES = ImmutableList.of(
//			MemoryModuleType.NEAREST_PLAYERS,
//			MemoryModuleType.NEAREST_VISIBLE_PLAYER,
//			MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER
//	);
//	private static final ImmutableList<SensorType<? extends Sensor<? super FakeVillagerEntity>>> SENSORS = ImmutableList.of(
//			SensorType.NEAREST_PLAYERS
//	);

	public BarrowsBrother1Entity(EntityType<? extends BarrowsBrotherEntity> entityType, World world) {
		super(entityType, world);
		this.dispatcher = new BarrowsBrother1Dispatcher(this);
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

//	@Override
//	public Brain<FakeVillagerEntity> getBrain() {
//		return (Brain<FakeVillagerEntity>)super.getBrain();
//	}
//
//	@Override
//	protected Brain.Profile<FakeVillagerEntity> createBrainProfile() {
//		return Brain.createProfile(MEMORY_MODULES, SENSORS);
//	}
//
//	@Override
//	protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
//		Brain<FakeVillagerEntity> brain = this.createBrainProfile().deserialize(dynamic);
//		this.initBrain(brain);
//		return brain;
//	}
//
//	public void reinitializeBrain(ServerWorld world) {
//		Brain<FakeVillagerEntity> brain = this.getBrain();
//		brain.stopAllTasks(world, this);
//		this.brain = brain.copy();
//		this.initBrain(this.getBrain());
//	}
//
//	private void initBrain(Brain<FakeVillagerEntity> brain) {
//		VillagerProfession villagerProfession = this.getVillagerData().getProfession();
//
//			brain.setSchedule(Schedule.VILLAGER_DEFAULT);
//			brain.setTaskList(
//					Activity.WORK,
//					VillagerTaskListProvider.createWorkTasks(villagerProfession, 0.5F),
//					ImmutableSet.of(Pair.of(MemoryModuleType.JOB_SITE, MemoryModuleState.VALUE_PRESENT))
//			);
//
//		brain.setTaskList(Activity.CORE, VillagerTaskListProvider.createCoreTasks(villagerProfession, 0.5F));
//		brain.setTaskList(
//				Activity.MEET,
//				VillagerTaskListProvider.createMeetTasks(villagerProfession, 0.5F),
//				ImmutableSet.of(Pair.of(MemoryModuleType.MEETING_POINT, MemoryModuleState.VALUE_PRESENT))
//		);
//		brain.setTaskList(Activity.REST, VillagerTaskListProvider.createRestTasks(villagerProfession, 0.5F));
//		brain.setTaskList(Activity.IDLE, VillagerTaskListProvider.createIdleTasks(villagerProfession, 0.5F));
//		brain.setTaskList(Activity.PANIC, VillagerTaskListProvider.createPanicTasks(villagerProfession, 0.5F));
//		brain.setTaskList(Activity.PRE_RAID, VillagerTaskListProvider.createPreRaidTasks(villagerProfession, 0.5F));
//		brain.setTaskList(Activity.RAID, VillagerTaskListProvider.createRaidTasks(villagerProfession, 0.5F));
//		brain.setTaskList(Activity.HIDE, VillagerTaskListProvider.createHideTasks(villagerProfession, 0.5F));
//		brain.setCoreActivities(ImmutableSet.of(Activity.CORE));
//		brain.setDefaultActivity(Activity.IDLE);
//		brain.doExclusively(Activity.IDLE);
//		brain.refreshActivities(this.getWorld().getTimeOfDay(), this.getWorld().getTime());
//	}
//
//	@Override
//	protected void mobTick() {
//		this.getWorld().getProfiler().push("fakeVillagerBrain");
//		this.getBrain().tick((ServerWorld) this.getWorld(), this);
//		this.getWorld().getProfiler().pop();
//	}

	@Override
	protected void initDataTracker(DataTracker.Builder builder) {
		super.initDataTracker(builder);
//		builder.add(NO_INTERACTION_DISPLAY_TIME_LEFT, 0);
//		builder.add(HEAD_ROLLING_TIME_LEFT, 0);
//		builder.add(VILLAGER_DATA, new VillagerData(VillagerType.PLAINS, VillagerProfession.NONE, 1));
	}

	@Override
	public void writeCustomDataToNbt(NbtCompound nbt) {
		super.writeCustomDataToNbt(nbt);

//		DataResult<NbtElement> var10000 = VillagerData.CODEC.encodeStart(NbtOps.INSTANCE, this.getVillagerData());
//		Logger var10001 = LOGGER;
//		Objects.requireNonNull(var10001);
//		var10000.resultOrPartial(var10001::error).ifPresent((nbtElement) -> {
//			nbt.put("VillagerData", nbtElement);
//		});

	}

	@Override
	public void readCustomDataFromNbt(NbtCompound nbt) {
		super.readCustomDataFromNbt(nbt);
//		if (nbt.contains("VillagerData", NbtElement.COMPOUND_TYPE)) {
//			DataResult<VillagerData> dataResult = VillagerData.CODEC.parse(new Dynamic<>(NbtOps.INSTANCE, nbt.get("VillagerData")));
//			Logger var10001 = LOGGER;
//			Objects.requireNonNull(var10001);
//			dataResult.resultOrPartial(var10001::error).ifPresent(this::setVillagerData);
//		}
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return SoundEvents.ENTITY_BLAZE_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return SoundEvents.ENTITY_BLAZE_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEvents.ENTITY_BLAZE_DEATH;
	}

	@Override
	public void mobTick() {
		super.mobTick();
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

//	@Override
//	protected ActionResult interactMob(PlayerEntity player, Hand hand) {
//		ActionResult actionResult = super.interactMob(player, hand);
////		if (this.getNoInteractionDisplayTimeLeft() <= 0 && !this.getWorld().isClient) {
////			this.setNoInteractionDisplayTimeLeft(30);
////			if (actionResult.isAccepted()) {
////				this.playSound(SoundEvents.ENTITY_VILLAGER_YES);
////			} else {
////				this.setHeadRollingTimeLeft(20);
////				this.playSound(SoundEvents.ENTITY_VILLAGER_NO);
////			}
////		}
//		return actionResult;
//	}

//	public int getNoInteractionDisplayTimeLeft() {
//		return this.dataTracker.get(NO_INTERACTION_DISPLAY_TIME_LEFT);
//	}
//
//	public void setNoInteractionDisplayTimeLeft(int ticks) {
//		this.dataTracker.set(NO_INTERACTION_DISPLAY_TIME_LEFT, ticks);
//	}
//
//	public int getHeadRollingTimeLeft() {
//		return this.dataTracker.get(HEAD_ROLLING_TIME_LEFT);
//	}
//
//	public void setHeadRollingTimeLeft(int ticks) {
//		this.dataTracker.set(HEAD_ROLLING_TIME_LEFT, ticks);
//	}
//
//	public void setVillagerData(VillagerData villagerData) {
//		this.dataTracker.set(VILLAGER_DATA, villagerData);
//	}
//
//	public VillagerData getVillagerData() {
//		return (VillagerData) this.dataTracker.get(VILLAGER_DATA);
//	}

//	static {
//		NO_INTERACTION_DISPLAY_TIME_LEFT = DataTracker.registerData(FakeVillagerEntity.class, TrackedDataHandlerRegistry.INTEGER);
//		HEAD_ROLLING_TIME_LEFT = DataTracker.registerData(FakeVillagerEntity.class, TrackedDataHandlerRegistry.INTEGER);
//		VILLAGER_DATA = DataTracker.registerData(FakeVillagerEntity.class, TrackedDataHandlerRegistry.VILLAGER_DATA);
//	}
}
