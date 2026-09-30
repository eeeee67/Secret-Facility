/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package de.markusbordihn.easynpc.client.screen.configuration.objective;

import de.markusbordihn.easynpc.client.screen.components.Checkbox;
import de.markusbordihn.easynpc.client.screen.configuration.objective.ObjectiveConfigurationScreen;
import de.markusbordihn.easynpc.data.objective.ObjectiveDataEntry;
import de.markusbordihn.easynpc.data.objective.ObjectiveType;
import de.markusbordihn.easynpc.menu.configuration.objective.BasicObjectiveConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class BasicObjectiveConfigurationScreen
extends ObjectiveConfigurationScreen<BasicObjectiveConfigurationMenu> {
    protected Checkbox moveBackToHomeCheckbox;
    protected Checkbox strollRandomAroundCheckbox;
    protected Checkbox waterAvoidingRandomStrollCheckbox;
    protected Checkbox moveBackToVillageCheckbox;
    protected Checkbox moveThroughVillageCheckbox;
    protected Checkbox randomStrollInVillageCheckbox;
    protected Checkbox randomStrollAroundHomeCheckbox;
    protected Checkbox randomSwimmingCheckbox;
    protected Checkbox panicCheckbox;
    protected Checkbox avoidSunCheckbox;
    protected Checkbox fleeSunCheckbox;

    public BasicObjectiveConfigurationScreen(BasicObjectiveConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.basicObjectiveButton.f_93623_ = false;
        int objectiveEntriesTop = this.contentTopPos + 5;
        int objectiveEntriesFirstColumn = this.contentLeftPos + 5;
        int objectiveEntriesSecondColumn = this.contentLeftPos + 145;
        this.strollRandomAroundCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(objectiveEntriesFirstColumn, objectiveEntriesTop, ObjectiveType.RANDOM_STROLL.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.RANDOM_STROLL), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = new ObjectiveDataEntry(ObjectiveType.RANDOM_STROLL, 5);
            objectiveDataEntry.setSpeedModifier(0.8f);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.waterAvoidingRandomStrollCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(objectiveEntriesFirstColumn, objectiveEntriesTop += 20, ObjectiveType.WATER_AVOIDING_RANDOM_STROLL.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.WATER_AVOIDING_RANDOM_STROLL), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = new ObjectiveDataEntry(ObjectiveType.WATER_AVOIDING_RANDOM_STROLL, 5);
            objectiveDataEntry.setSpeedModifier(0.6f);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.moveThroughVillageCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(objectiveEntriesFirstColumn, objectiveEntriesTop += 20, ObjectiveType.MOVE_THROUGH_VILLAGE.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.MOVE_THROUGH_VILLAGE), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = new ObjectiveDataEntry(ObjectiveType.MOVE_THROUGH_VILLAGE, 5);
            objectiveDataEntry.setSpeedModifier(0.6f);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.moveBackToVillageCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(objectiveEntriesFirstColumn, objectiveEntriesTop += 20, ObjectiveType.MOVE_BACK_TO_VILLAGE.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.MOVE_BACK_TO_VILLAGE), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = new ObjectiveDataEntry(ObjectiveType.MOVE_BACK_TO_VILLAGE, 3);
            objectiveDataEntry.setSpeedModifier(0.6f);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.moveBackToHomeCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(objectiveEntriesSecondColumn, objectiveEntriesTop, ObjectiveType.MOVE_BACK_TO_HOME.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.MOVE_BACK_TO_HOME), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = new ObjectiveDataEntry(ObjectiveType.MOVE_BACK_TO_HOME, 3);
            objectiveDataEntry.setSpeedModifier(0.6f);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.randomStrollInVillageCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(objectiveEntriesFirstColumn, objectiveEntriesTop += 20, ObjectiveType.RANDOM_STROLL_IN_VILLAGE.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.RANDOM_STROLL_IN_VILLAGE), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = new ObjectiveDataEntry(ObjectiveType.RANDOM_STROLL_IN_VILLAGE, 2);
            objectiveDataEntry.setSpeedModifier(0.6f);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.randomStrollAroundHomeCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(objectiveEntriesSecondColumn, objectiveEntriesTop, ObjectiveType.RANDOM_STROLL_AROUND_HOME.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.RANDOM_STROLL_AROUND_HOME), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = new ObjectiveDataEntry(ObjectiveType.RANDOM_STROLL_AROUND_HOME, 2);
            objectiveDataEntry.setSpeedModifier(0.6f);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.randomSwimmingCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(objectiveEntriesFirstColumn, objectiveEntriesTop += 20, ObjectiveType.RANDOM_SWIMMING.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.RANDOM_SWIMMING), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = new ObjectiveDataEntry(ObjectiveType.RANDOM_SWIMMING, 4);
            objectiveDataEntry.setSpeedModifier(0.8f);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.panicCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(objectiveEntriesFirstColumn, objectiveEntriesTop += 20, ObjectiveType.PANIC.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.PANIC), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = new ObjectiveDataEntry(ObjectiveType.PANIC, 1);
            objectiveDataEntry.setSpeedModifier(1.0);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.avoidSunCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(objectiveEntriesFirstColumn, objectiveEntriesTop += 20, ObjectiveType.AVOID_SUN.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.AVOID_SUN), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = new ObjectiveDataEntry(ObjectiveType.AVOID_SUN, 2);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.fleeSunCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(objectiveEntriesSecondColumn, objectiveEntriesTop, ObjectiveType.FLEE_SUN.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.FLEE_SUN), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = new ObjectiveDataEntry(ObjectiveType.FLEE_SUN, 3);
            objectiveDataEntry.setSpeedModifier(1.0);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
    }
}

