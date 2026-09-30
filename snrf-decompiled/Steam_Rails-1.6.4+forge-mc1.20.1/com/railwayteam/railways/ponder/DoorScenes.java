/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.simibubi.create.Create
 *  com.simibubi.create.content.contraptions.elevator.ElevatorContactBlock
 *  com.simibubi.create.content.decoration.palettes.AllPaletteBlocks
 *  com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlock
 *  com.simibubi.create.foundation.ponder.ElementLink
 *  com.simibubi.create.foundation.ponder.PonderPalette
 *  com.simibubi.create.foundation.ponder.PonderScene
 *  com.simibubi.create.foundation.ponder.SceneBuilder
 *  com.simibubi.create.foundation.ponder.SceneBuildingUtil
 *  com.simibubi.create.foundation.ponder.Selection
 *  com.simibubi.create.foundation.ponder.element.InputWindowElement
 *  com.simibubi.create.foundation.ponder.instruction.PonderInstruction
 *  com.simibubi.create.foundation.utility.Pointing
 *  com.simibubi.create.foundation.utility.animation.LerpedFloat
 *  com.simibubi.create.foundation.utility.animation.LerpedFloat$Chaser
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.phys.Vec3
 */
package com.railwayteam.railways.ponder;

import com.simibubi.create.Create;
import com.simibubi.create.content.contraptions.elevator.ElevatorContactBlock;
import com.simibubi.create.content.decoration.palettes.AllPaletteBlocks;
import com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlock;
import com.simibubi.create.foundation.ponder.ElementLink;
import com.simibubi.create.foundation.ponder.PonderPalette;
import com.simibubi.create.foundation.ponder.PonderScene;
import com.simibubi.create.foundation.ponder.SceneBuilder;
import com.simibubi.create.foundation.ponder.SceneBuildingUtil;
import com.simibubi.create.foundation.ponder.Selection;
import com.simibubi.create.foundation.ponder.element.InputWindowElement;
import com.simibubi.create.foundation.ponder.instruction.PonderInstruction;
import com.simibubi.create.foundation.utility.Pointing;
import com.simibubi.create.foundation.utility.animation.LerpedFloat;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.Vec3;

public class DoorScenes {
    public static void modes(SceneBuilder scene, SceneBuildingUtil util) {
        scene.title("door_modes", "Door Modes");
        scene.configureBasePlate(1, 0, 5);
        scene.removeShadow();
        BlockPos leverPos = util.grid.at(2, 1, 0);
        BlockPos redstonePos = util.grid.at(2, 1, 1);
        BlockPos doorBottomPos = util.grid.at(2, 1, 2);
        BlockPos doorTopPos = util.grid.at(2, 2, 2);
        BlockPos pulleyPos = util.grid.at(2, 11, 2);
        BlockPos elevatorDoorBottomPos = util.grid.at(2, 7, 1);
        BlockPos elevatorDoorTopPos = util.grid.at(2, 8, 1);
        BlockPos outerContactLowerPos = util.grid.at(0, 1, 2);
        BlockPos outerContactUpperPos = util.grid.at(0, 7, 2);
        Selection lever = util.select.position(leverPos);
        Selection redstone = util.select.position(redstonePos);
        Selection leverAndRedstone = util.select.fromTo(leverPos, redstonePos);
        Selection door = util.select.fromTo(doorBottomPos, doorTopPos);
        Selection elevatorFloor = util.select.fromTo(3, 6, 3, 1, 6, 1);
        Selection elevatorRoof = util.select.fromTo(3, 10, 3, 1, 10, 1);
        Selection elevatorDoor = util.select.fromTo(2, 7, 1, 2, 8, 1);
        Selection girder1 = util.select.fromTo(3, 7, 3, 3, 9, 3);
        Selection girder2 = util.select.fromTo(3, 7, 1, 3, 9, 1);
        Selection girder3 = util.select.fromTo(1, 7, 1, 1, 9, 1);
        Selection girder4 = util.select.fromTo(1, 7, 3, 1, 9, 3);
        Selection controls = util.select.fromTo(3, 7, 2, 3, 7, 2);
        Selection innerContact = util.select.fromTo(1, 7, 2, 1, 7, 2);
        Selection outerContactUpper = util.select.position(outerContactUpperPos);
        Selection outerContactLower = util.select.position(outerContactLowerPos);
        Selection powerVertical = util.select.fromTo(5, 0, 3, 5, 10, 3);
        Selection cogs = util.select.fromTo(4, 10, 3, 4, 11, 2);
        Selection elevatorPulley = util.select.fromTo(3, 11, 2, 2, 11, 2);
        Selection lowerFloor = util.select.fromTo(4, 0, 0, 0, 0, 4);
        Selection lowerFloorCutout = util.select.fromTo(1, 0, 3, 3, 0, 1);
        Selection upperFloorOutside = util.select.fromTo(4, 6, 0, 0, 6, 4).substract(elevatorFloor);
        Selection glassArea = util.select.fromTo(3, 6, 0, 1, 6, 0);
        DoorScenes.openDoor(scene, elevatorDoorBottomPos);
        scene.world.cycleBlockProperty(outerContactLowerPos, (Property)ElevatorContactBlock.CALLING);
        scene.world.setBlocks(glassArea, AllPaletteBlocks.FRAMED_GLASS.getDefaultState(), false);
        ElementLink camLink = scene.world.showIndependentSection(lowerFloor, Direction.UP);
        scene.idle(5);
        scene.world.showSection(door, Direction.WEST);
        scene.idle(2);
        scene.world.showSection(redstone, Direction.SOUTH);
        scene.idle(2);
        scene.world.showSection(lever, Direction.SOUTH);
        scene.idle(10);
        scene.overlay.showText(80).colored(PonderPalette.GREEN).text("Doors have multiple modes of operation: Normal, Manual, and Special").pointAt(util.vector.topOf(doorBottomPos)).attachKeyFrame().placeNearTarget();
        scene.idle(80);
        Vec3 blockSurface = util.vector.blockSurface(doorBottomPos, Direction.NORTH).m_82520_(0.0, 0.0625, 0.0);
        scene.overlay.showFilterSlotInput(blockSurface, Direction.NORTH, 60);
        scene.overlay.showControls(new InputWindowElement(blockSurface, Pointing.DOWN).scroll().withWrench(), 60);
        scene.idle(10);
        scene.overlay.showText(60).pointAt(blockSurface).placeNearTarget().attachKeyFrame().sharedText(Create.asResource((String)"behaviour_modify_value_panel"));
        scene.idle(70);
        Vec3 upperDoorSurface = util.vector.blockSurface(doorTopPos, Direction.NORTH);
        scene.overlay.showText(60).text("In normal mode (the default) and manual mode, manual operation of the door is possible").pointAt(upperDoorSurface.m_82520_(-0.5, 0.0, 0.0)).placeNearTarget().attachKeyFrame();
        scene.idle(30);
        scene.overlay.showControls(new InputWindowElement(upperDoorSurface, Pointing.DOWN).rightClick(), 20);
        scene.idle(10);
        DoorScenes.openDoor(scene, doorBottomPos);
        scene.idle(30);
        DoorScenes.closeDoor(scene, doorBottomPos);
        scene.idle(10);
        scene.overlay.showText(60).text("and redstone operation works in normal mode and special mode").pointAt(util.vector.blockSurface(leverPos, Direction.UP).m_82492_(0.0, 0.25, 0.0)).placeNearTarget().attachKeyFrame();
        scene.idle(20);
        scene.world.toggleRedstonePower(leverAndRedstone);
        DoorScenes.openDoor(scene, doorBottomPos);
        scene.idle(30);
        scene.world.toggleRedstonePower(leverAndRedstone);
        DoorScenes.closeDoor(scene, doorBottomPos);
        scene.idle(30);
        scene.world.hideSection(leverAndRedstone, Direction.NORTH);
        scene.world.hideSection(door, Direction.WEST);
        scene.idle(10);
        scene.world.setBlocks(lowerFloorCutout, Blocks.f_50016_.m_49966_(), false);
        scene.idle(10);
        final SceneBuilder sceneBuilder = scene;
        scene.addInstruction(new PonderInstruction(){
            private int ticks = 0;
            private LerpedFloat scale = LerpedFloat.linear().startWithValue(1.0);

            public void onScheduled(PonderScene scene) {
                super.onScheduled(scene);
                this.scale.setValue(1.0);
                this.scale.chase(0.85, 0.3, LerpedFloat.Chaser.EXP);
            }

            public void reset(PonderScene scene) {
                super.reset(scene);
                this.scale.setValue(1.0);
                this.scale.chase(0.85, 0.3, LerpedFloat.Chaser.EXP);
                sceneBuilder.scaleSceneView(1.0f);
            }

            public boolean isComplete() {
                return this.scale.settled();
            }

            public void tick(PonderScene scene) {
                this.scale.tickChaser();
                sceneBuilder.scaleSceneView(this.scale.getValue());
            }
        });
        scene.addKeyframe();
        scene.idle(5);
        scene.world.showSectionAndMerge(powerVertical, Direction.WEST, camLink);
        scene.world.showSectionAndMerge(cogs, Direction.DOWN, camLink);
        scene.world.showSectionAndMerge(elevatorPulley, Direction.DOWN, camLink);
        scene.world.movePulley(pulleyPos, 1.0f, 0);
        scene.world.showSectionAndMerge(upperFloorOutside, Direction.DOWN, camLink);
        scene.idle(15);
        scene.world.moveSection(camLink, new Vec3(0.0, -7.0, 0.0), 10);
        scene.idle(10);
        ElementLink elevator = scene.world.showIndependentSection(elevatorFloor, Direction.UP);
        scene.world.moveSection(elevator, new Vec3(0.0, -7.0, 0.0), 0);
        scene.idle(5);
        scene.world.showSectionAndMerge(girder1, Direction.DOWN, elevator);
        scene.world.showSectionAndMerge(girder2, Direction.DOWN, elevator);
        scene.world.showSectionAndMerge(girder3, Direction.DOWN, elevator);
        scene.world.showSectionAndMerge(girder4, Direction.DOWN, elevator);
        scene.idle(5);
        scene.world.showSectionAndMerge(controls, Direction.WEST, elevator);
        scene.world.showSectionAndMerge(innerContact, Direction.WEST, elevator);
        scene.world.showSectionAndMerge(outerContactUpper, Direction.EAST, camLink);
        scene.world.showSectionAndMerge(outerContactLower, Direction.EAST, camLink);
        scene.idle(5);
        scene.world.showSectionAndMerge(elevatorRoof, Direction.NORTH, elevator);
        scene.world.showSectionAndMerge(elevatorDoor, Direction.SOUTH, elevator);
        scene.idle(20);
        scene.addKeyframe();
        scene.idle(15);
        scene.world.cycleBlockProperty(outerContactLowerPos, (Property)ElevatorContactBlock.CALLING);
        scene.world.cycleBlockProperty(outerContactUpperPos, (Property)ElevatorContactBlock.POWERING);
        DoorScenes.closeDoor(scene, elevatorDoorBottomPos);
        scene.world.movePulley(pulleyPos, 6.0f, 60);
        scene.world.moveSection(elevator, new Vec3(0.0, 1.0, 0.0), 60);
        scene.world.moveSection(camLink, new Vec3(0.0, 7.0, 0.0), 60);
        scene.idle(10);
        scene.overlay.showText(80).colored(PonderPalette.BLUE).text("Doors in normal and special modes open and close when a contraption moves or stops").pointAt(util.vector.blockSurface(elevatorDoorTopPos.m_6625_(6), Direction.NORTH)).placeNearTarget();
        scene.idle(50);
        DoorScenes.openDoor(scene, elevatorDoorBottomPos);
        scene.world.cycleBlockProperty(outerContactLowerPos, (Property)ElevatorContactBlock.POWERING);
        scene.world.cycleBlockProperty(outerContactLowerPos, (Property)ElevatorContactBlock.CALLING);
        scene.idle(60);
        scene.world.cycleBlockProperty(outerContactUpperPos, (Property)ElevatorContactBlock.CALLING);
        scene.world.cycleBlockProperty(outerContactLowerPos, (Property)ElevatorContactBlock.POWERING);
        scene.world.movePulley(pulleyPos, -6.0f, 60);
        scene.world.moveSection(elevator, new Vec3(0.0, -1.0, 0.0), 60);
        scene.world.moveSection(camLink, new Vec3(0.0, -7.0, 0.0), 60);
        scene.idle(10);
        scene.overlay.showText(80).colored(PonderPalette.BLUE).text("Doors in manual mode only change when a player interacts with them").pointAt(util.vector.blockSurface(elevatorDoorTopPos.m_6625_(6), Direction.NORTH)).placeNearTarget().attachKeyFrame();
        scene.idle(50);
        scene.world.cycleBlockProperty(outerContactUpperPos, (Property)ElevatorContactBlock.POWERING);
        scene.world.cycleBlockProperty(outerContactUpperPos, (Property)ElevatorContactBlock.CALLING);
        scene.idle(60);
        DoorScenes.closeDoor(scene, elevatorDoorBottomPos);
        scene.world.cycleBlockProperty(outerContactLowerPos, (Property)ElevatorContactBlock.CALLING);
        scene.world.cycleBlockProperty(outerContactUpperPos, (Property)ElevatorContactBlock.POWERING);
        scene.world.movePulley(pulleyPos, 6.0f, 60);
        scene.world.moveSection(elevator, new Vec3(0.0, 1.0, 0.0), 60);
        scene.world.moveSection(camLink, new Vec3(0.0, 7.0, 0.0), 60);
        scene.idle(30);
        scene.overlay.showControls(new InputWindowElement(util.vector.topOf(elevatorDoorBottomPos.m_6625_(6)).m_82520_(0.5, 0.0, 0.0), Pointing.DOWN).rightClick(), 60);
        scene.overlay.showText(70).colored(PonderPalette.RED).text("Doors in special mode cannot be toggled simply by using them").pointAt(util.vector.blockSurface(elevatorDoorTopPos.m_6625_(6), Direction.NORTH)).placeNearTarget().attachKeyFrame();
        scene.idle(5);
        scene.effects.indicateRedstone(elevatorDoorBottomPos.m_6625_(5).m_122012_());
        scene.idle(25);
        DoorScenes.openDoor(scene, elevatorDoorBottomPos);
        scene.world.cycleBlockProperty(outerContactLowerPos, (Property)ElevatorContactBlock.POWERING);
        scene.world.cycleBlockProperty(outerContactLowerPos, (Property)ElevatorContactBlock.CALLING);
        scene.idle(45);
        DoorScenes.closeDoor(scene, elevatorDoorBottomPos);
        scene.world.cycleBlockProperty(outerContactUpperPos, (Property)ElevatorContactBlock.CALLING);
        scene.world.cycleBlockProperty(outerContactLowerPos, (Property)ElevatorContactBlock.POWERING);
        scene.world.movePulley(pulleyPos, -6.0f, 60);
        scene.world.moveSection(elevator, new Vec3(0.0, -1.0, 0.0), 60);
        scene.world.moveSection(camLink, new Vec3(0.0, -7.0, 0.0), 60);
        scene.idle(15);
        scene.overlay.showControls(new InputWindowElement(util.vector.topOf(elevatorDoorBottomPos.m_6625_(6)).m_82520_(0.5, 0.0, 0.0), Pointing.DOWN).rightClick().whileSneaking(), 50);
        scene.overlay.showText(60).colored(PonderPalette.GREEN).text("Sneaking, however, allows the player to toggle the door anyway").pointAt(util.vector.blockSurface(elevatorDoorTopPos.m_6625_(6), Direction.NORTH)).placeNearTarget().attachKeyFrame();
        DoorScenes.openDoor(scene, elevatorDoorBottomPos);
        scene.effects.indicateSuccess(elevatorDoorBottomPos.m_6625_(5).m_122012_());
        scene.idle(55);
        scene.world.cycleBlockProperty(outerContactUpperPos, (Property)ElevatorContactBlock.POWERING);
        scene.world.cycleBlockProperty(outerContactUpperPos, (Property)ElevatorContactBlock.CALLING);
        scene.idle(15);
    }

    private static void openDoor(SceneBuilder scene, BlockPos bottom) {
        scene.world.cycleBlockProperty(bottom, (Property)SlidingDoorBlock.f_52727_);
        scene.world.cycleBlockProperty(bottom, (Property)SlidingDoorBlock.VISIBLE);
        scene.world.cycleBlockProperty(bottom.m_7494_(), (Property)SlidingDoorBlock.VISIBLE);
    }

    private static void closeDoor(SceneBuilder scene, BlockPos bottom) {
        scene.world.cycleBlockProperty(bottom, (Property)SlidingDoorBlock.f_52727_);
        scene.idle(10);
        scene.world.cycleBlockProperty(bottom, (Property)SlidingDoorBlock.VISIBLE);
        scene.world.cycleBlockProperty(bottom.m_7494_(), (Property)SlidingDoorBlock.VISIBLE);
    }
}

