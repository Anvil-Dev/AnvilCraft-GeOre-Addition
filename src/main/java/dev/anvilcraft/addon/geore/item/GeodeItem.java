package dev.anvilcraft.addon.geore.item;

import dev.anvilcraft.addon.geore.config.AnvilCraftGeOreAdditionConfig;
import dev.anvilcraft.addon.geore.config.GeOreConfig;
import dev.dubhe.anvilcraft.util.BlockHighlightUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.function.Consumer;

public class GeodeItem extends Item {
    private final TagKey<Block> geodeBlocks;

    public GeodeItem(Properties properties, TagKey<Block> geodeBlocks) {
        super(properties);
        this.geodeBlocks = geodeBlocks;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand usedHand) {
        ItemStack itemStack = player.getItemInHand(usedHand);
        BlockPos pos = player.getOnPos().below();
        AnvilCraftGeOreAdditionConfig config = GeOreConfig.CONFIG;
        player.getCooldowns().addCooldown(itemStack, config.geodeSearchCooldown * 20);
        if (!level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        int interval = config.geodeSearchInterval;
        int radius = config.geodeSearchRadius;
        block:
        for (int x = -radius; x <= radius; x += interval) {
            for (int z = -radius; z <= radius; z += interval) {
                int height = level.getHeight(Heightmap.Types.WORLD_SURFACE, pos.getX() + x, pos.getZ() + z);
                for (int y = level.getMinY(); y <= height; y += interval) {
                    BlockPos offsetPos = new BlockPos(pos.getX(), 0, pos.getZ()).offset(x, y, z);
                    BlockState state = level.getBlockState(offsetPos);
                    if (!state.is(this.geodeBlocks)) {
                        continue;
                    }
                    MutableComponent coordinates = ComponentUtils.wrapInSquareBrackets(Component.translatable(
                            "chat.coordinates", offsetPos.getX(), offsetPos.getY(), offsetPos.getZ()))
                        .withStyle(text -> text.withColor(ChatFormatting.GREEN)
                            .withClickEvent(new ClickEvent.SuggestCommand(
                                "/tp @s "
                                    + offsetPos.getX()
                                    + " "
                                    + offsetPos.getY()
                                    + " "
                                    + offsetPos.getZ()))
                            .withHoverEvent(new HoverEvent.ShowText(
                                Component.translatable("chat.coordinates.tooltip"))));
                    player.sendSystemMessage(Component.translatable(
                        "item.anvilcraft_geore_addition.geode.find",
                        itemStack.getHoverName(),
                        coordinates
                    ));
                    BlockHighlightUtil.highlightBlock(level, offsetPos);
                    break block;
                }
            }
        }
        player.playSound(SoundEvents.AMETHYST_BLOCK_RESONATE);
        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(
        ItemStack stack,
        Item.TooltipContext context,
        TooltipDisplay display,
        Consumer<Component> builder,
        TooltipFlag tooltipFlag
    ) {
        super.appendHoverText(stack, context, display, builder, tooltipFlag);
        builder.accept(Component.translatable(
            "item.anvilcraft_geore_addition.geode.tooltip",
            stack.getHoverName()
        ));
    }
}
