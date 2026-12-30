package net.star.copperoverthrow.screen.custom;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ComponentItemHandler;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.star.copperoverthrow.block.custom.HologramBlock;
import net.star.copperoverthrow.screen.ModMenus;

public class MonocleMenu extends AbstractContainerMenu {
    private final ComponentItemHandler handler;
    private int monocleSlotIndex;

    public MonocleMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, buf.readVarInt());
    }

    public MonocleMenu(int containerId, Inventory playerInv, int monocleSlotIndex) {
        super(ModMenus.MONOCLE_MENU.get(), containerId);
        this.monocleSlotIndex = monocleSlotIndex;

        ItemStack monocleStack = playerInv.getItem(monocleSlotIndex);
        this.handler = new ComponentItemHandler(monocleStack, DataComponents.CONTAINER, 3);

        addPlayerInventory(playerInv);
        addPlayerHotbar(playerInv);

        this.addSlot(new SlotItemHandler(handler, 0, 62, 20) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.getItem() instanceof BlockItem blockItem && !(blockItem.getBlock() instanceof HologramBlock);
            }

            @Override
            public int getMaxStackSize(ItemStack stack) {
                return 1;
            }
        });
        this.addSlot(new SlotItemHandler(handler, 1, 80, 2) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.getItem() instanceof BlockItem blockItem && !(blockItem.getBlock() instanceof HologramBlock);
            }

            @Override
            public int getMaxStackSize(ItemStack stack) {
                return 1;
            }
        });
        this.addSlot(new SlotItemHandler(handler, 2, 98, 20) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.getItem() instanceof BlockItem blockItem && !(blockItem.getBlock() instanceof HologramBlock);
            }

            @Override
            public int getMaxStackSize(ItemStack stack) {
                return 1;
            }
        });

        SimpleContainer displayContainer = new SimpleContainer(1);
        displayContainer.setItem(0, monocleStack.copy());

        this.addSlot(new Slot(displayContainer, 0, 80, 20) {
            @Override
            public boolean mayPickup(Player player) {
                return false;
            }

            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });
    }

    public int getMonocleSlotIndex() {
        return this.monocleSlotIndex;
    }

    private Slot createPlayerSlot(Inventory playerInventory, int index, int x, int y) {
        if (index == this.monocleSlotIndex) {
            return new Slot(playerInventory, index, x, y) {
                @Override
                public boolean mayPickup(Player player) {
                    return false;
                }

                @Override
                public boolean mayPlace(ItemStack stack) {
                    return false;
                }
            };
        }
        return new Slot(playerInventory, index, x, y);
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId >= 0 && slotId < this.slots.size()) {
            Slot slot = this.slots.get(slotId);
            if (slot.container == player.getInventory() && slot.getContainerSlot() == this.monocleSlotIndex) {
                return;
            }
        }
        if (clickType == ClickType.SWAP && button == this.monocleSlotIndex) {
            return;
        }
        super.clicked(slotId, button, clickType, player);
    }

    // CREDIT TO: diesieben07, https://github.com/diesieben07/SevenCommons
    private static final int HOTBAR_SLOT_COUNT = 9;
    private static final int PLAYER_INVENTORY_ROW_COUNT = 3;
    private static final int PLAYER_INVENTORY_COLUMN_COUNT = 9;
    private static final int PLAYER_INVENTORY_SLOT_COUNT = PLAYER_INVENTORY_COLUMN_COUNT * PLAYER_INVENTORY_ROW_COUNT;
    private static final int VANILLA_SLOT_COUNT = HOTBAR_SLOT_COUNT + PLAYER_INVENTORY_SLOT_COUNT;
    private static final int VANILLA_FIRST_SLOT_INDEX = 0;
    private static final int TE_INVENTORY_FIRST_SLOT_INDEX = VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT;

    private static final int TE_INVENTORY_SLOT_COUNT = 3;
    @Override
    public ItemStack quickMoveStack(Player playerIn, int pIndex) {
        Slot sourceSlot = slots.get(pIndex);
        if (sourceSlot == null || !sourceSlot.hasItem()) return ItemStack.EMPTY;  //EMPTY_ITEM
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copyOfSourceStack = sourceStack.copy();

        if (pIndex < VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT) {
            if (!moveItemStackTo(sourceStack, TE_INVENTORY_FIRST_SLOT_INDEX, TE_INVENTORY_FIRST_SLOT_INDEX
                    + TE_INVENTORY_SLOT_COUNT, false)) {
                return ItemStack.EMPTY;  // EMPTY_ITEM
            }
        } else if (pIndex < TE_INVENTORY_FIRST_SLOT_INDEX + TE_INVENTORY_SLOT_COUNT) {
            if (!moveItemStackTo(sourceStack, VANILLA_FIRST_SLOT_INDEX, VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT, false)) {
                return ItemStack.EMPTY;
            }
        } else {
            System.out.println("Invalid slotIndex:" + pIndex);
            return ItemStack.EMPTY;
        }
        if (sourceStack.getCount() == 0) {
            sourceSlot.set(ItemStack.EMPTY);
        } else {
            sourceSlot.setChanged();
        }
        sourceSlot.onTake(playerIn, sourceStack);
        return copyOfSourceStack;
    }

    @Override
    public boolean stillValid(Player player) {
        return !player.isDeadOrDying();
    }


    private void addPlayerInventory(Inventory playerInventory) {
        for (int i = 0; i < 3; ++i) {
            for (int l = 0; l < 9; ++l) {
                int index = l + i * 9 + 9;
                int x = 8 + l * 18;
                int y = 84 + i * 18 - 51 + 18;
                this.addSlot(createPlayerSlot(playerInventory, index, x, y, this.monocleSlotIndex));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < 9; ++i) {
            int x = 8 + i * 18;
            int y = 109;
            this.addSlot(createPlayerSlot(playerInventory, i, x, y, this.monocleSlotIndex));
        }
    }

    private Slot createPlayerSlot(Inventory playerInventory, int index, int x, int y, int lockedIndex) {
        if (index == lockedIndex) {
            return new Slot(playerInventory, index, x, y) {
                @Override
                public boolean mayPickup(Player player) {
                    return false;
                }

                @Override
                public boolean mayPlace(ItemStack stack) {
                    return false;
                }
            };
        }
        return new Slot(playerInventory, index, x, y);
    }
}

