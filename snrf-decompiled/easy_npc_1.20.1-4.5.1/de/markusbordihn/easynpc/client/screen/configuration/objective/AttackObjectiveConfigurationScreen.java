/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package de.markusbordihn.easynpc.client.screen.configuration.objective;

import de.markusbordihn.easynpc.client.screen.components.Checkbox;
import de.markusbordihn.easynpc.client.screen.components.Text;
import de.markusbordihn.easynpc.client.screen.configuration.objective.ObjectiveConfigurationScreen;
import de.markusbordihn.easynpc.data.objective.ObjectiveDataEntry;
import de.markusbordihn.easynpc.data.objective.ObjectiveType;
import de.markusbordihn.easynpc.menu.configuration.objective.AttackObjectiveConfigurationMenu;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandler;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class AttackObjectiveConfigurationScreen
extends ObjectiveConfigurationScreen<AttackObjectiveConfigurationMenu> {
    protected Checkbox meleeAttackCheckbox;
    protected Checkbox zombieAttackCheckbox;
    protected Checkbox crossbowAttackCheckbox;
    protected Checkbox bowAttackCheckbox;
    protected Checkbox gunAttackCheckbox;
    protected Checkbox attackAnimalCheckbox;
    protected Checkbox attackPlayerCheckbox;
    protected Checkbox attackPlayerWithoutOwnerCheckbox;
    protected Checkbox attackMonsterCheckbox;
    protected Checkbox attackMobCheckbox;
    protected Checkbox attackMobWithoutCreeperCheckbox;
    protected Checkbox attackVillagerCheckbox;
    protected Checkbox attackEntityByUUIDCheckbox;
    protected EditBox attackEntityByUUIDEditBox;
    protected Button attackEntityByUUIDSaveButton;

    public AttackObjectiveConfigurationScreen(AttackObjectiveConfigurationMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    public void m_7856_() {
        super.m_7856_();
        this.attackObjectiveButton.f_93623_ = false;
        int objectiveEntriesTop = this.contentTopPos + 5;
        this.meleeAttackCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 10, objectiveEntriesTop, ObjectiveType.MELEE_ATTACK.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.MELEE_ATTACK), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = this.objectiveDataSet.getOrCreateObjective(ObjectiveType.MELEE_ATTACK, 2);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.zombieAttackCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 150, objectiveEntriesTop, ObjectiveType.ZOMBIE_ATTACK.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.ZOMBIE_ATTACK), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = this.objectiveDataSet.getOrCreateObjective(ObjectiveType.ZOMBIE_ATTACK, 2);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.crossbowAttackCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 10, objectiveEntriesTop += 20, ObjectiveType.CROSSBOW_ATTACK.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.CROSSBOW_ATTACK), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = this.objectiveDataSet.getOrCreateObjective(ObjectiveType.CROSSBOW_ATTACK, 4);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.bowAttackCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 150, objectiveEntriesTop, ObjectiveType.BOW_ATTACK.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.BOW_ATTACK), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = this.objectiveDataSet.getOrCreateObjective(ObjectiveType.BOW_ATTACK, 4);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.gunAttackCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 10, objectiveEntriesTop += 20, ObjectiveType.GUN_ATTACK.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.GUN_ATTACK), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = this.objectiveDataSet.getOrCreateObjective(ObjectiveType.GUN_ATTACK, 4);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.attackPlayerCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 10, objectiveEntriesTop += 30, ObjectiveType.ATTACK_PLAYER.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.ATTACK_PLAYER), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = this.objectiveDataSet.getOrCreateObjective(ObjectiveType.ATTACK_PLAYER, 2);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.attackPlayerWithoutOwnerCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 150, objectiveEntriesTop, ObjectiveType.ATTACK_PLAYER_WITHOUT_OWNER.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.ATTACK_PLAYER_WITHOUT_OWNER), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = this.objectiveDataSet.getOrCreateObjective(ObjectiveType.ATTACK_PLAYER_WITHOUT_OWNER, 2);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.attackVillagerCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 10, objectiveEntriesTop += 20, ObjectiveType.ATTACK_VILLAGER.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.ATTACK_VILLAGER), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = this.objectiveDataSet.getOrCreateObjective(ObjectiveType.ATTACK_VILLAGER, 2);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.attackAnimalCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 10, objectiveEntriesTop += 20, ObjectiveType.ATTACK_ANIMAL.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.ATTACK_ANIMAL), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = this.objectiveDataSet.getOrCreateObjective(ObjectiveType.ATTACK_ANIMAL, 2);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.attackMonsterCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 150, objectiveEntriesTop, ObjectiveType.ATTACK_MONSTER.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.ATTACK_MONSTER), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = this.objectiveDataSet.getOrCreateObjective(ObjectiveType.ATTACK_MONSTER, 2);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.attackMobCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 10, objectiveEntriesTop += 20, ObjectiveType.ATTACK_MOB.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.ATTACK_MOB), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = this.objectiveDataSet.getOrCreateObjective(ObjectiveType.ATTACK_MOB, 2);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
        this.attackMobWithoutCreeperCheckbox = (Checkbox)this.m_142416_((GuiEventListener)new Checkbox(this.contentLeftPos + 150, objectiveEntriesTop, ObjectiveType.ATTACK_MOB_WITHOUT_CREEPER.getObjectiveName(), this.objectiveDataSet.hasObjective(ObjectiveType.ATTACK_MOB_WITHOUT_CREEPER), checkbox -> {
            ObjectiveDataEntry objectiveDataEntry = this.objectiveDataSet.getOrCreateObjective(ObjectiveType.ATTACK_MOB_WITHOUT_CREEPER, 2);
            if (checkbox.selected()) {
                ServerNetworkMessageHandler.addObjective(this.uuid, objectiveDataEntry);
            } else {
                ServerNetworkMessageHandler.removeObjective(this.uuid, objectiveDataEntry);
            }
        }));
    }

    @Override
    protected void m_7286_(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        int y;
        super.m_7286_(guiGraphics, partialTicks, mouseX, mouseY);
        if (this.meleeAttackCheckbox != null) {
            y = this.meleeAttackCheckbox.m_252907_() - 3;
            guiGraphics.m_280024_(this.contentLeftPos + 5, y, this.contentLeftPos + 300, y + 1, 0x60808080, 0x60808080);
            Text.drawConfigString(guiGraphics, this.f_96547_, "attack_types", this.contentLeftPos + 115, y - 8, -8355712);
        }
        if (this.attackPlayerCheckbox != null) {
            y = this.attackPlayerCheckbox.m_252907_() - 3;
            guiGraphics.m_280024_(this.contentLeftPos + 5, y, this.contentLeftPos + 300, y + 1, 0x60808080, 0x60808080);
            Text.drawConfigString(guiGraphics, this.f_96547_, "attack_targets", this.contentLeftPos + 115, y - 8, -8355712);
        }
    }
}

