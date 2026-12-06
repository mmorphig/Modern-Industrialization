/*
 * MIT License
 *
 * Copyright (c) 2020 Azercoco & Technici4n
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package aztech.modern_industrialization.machines.recipe.condition;

import aztech.modern_industrialization.MIText;
import aztech.modern_industrialization.api.energy.CableTier;
import aztech.modern_industrialization.machines.components.CasingComponent;
import aztech.modern_industrialization.machines.recipe.MachineRecipe;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;

public record MachineTierProcessCondition(CableTier tier) implements MachineProcessCondition {
    private static final Codec<CableTier> TIER_CODEC = Codec.STRING.comapFlatMap(
            name -> CableTier.allTiers().stream()
                    .filter(candidate -> candidate.name.equals(name))
                    .findFirst()
                    .map(DataResult::success)
                    .orElseGet(() -> DataResult.error(() -> "Unknown machine tier " + name)),
            CableTier::toString);

    static final MapCodec<MachineTierProcessCondition> CODEC = TIER_CODEC
            .fieldOf("tier")
            .xmap(MachineTierProcessCondition::new, MachineTierProcessCondition::tier);

    private static final StreamCodec<RegistryFriendlyByteBuf, CableTier> TIER_STREAM_CODEC = ByteBufCodecs.STRING_UTF8
            .<RegistryFriendlyByteBuf>mapStream(buffer -> buffer)
            .map(CableTier::getTier, CableTier::toString);

    static final StreamCodec<RegistryFriendlyByteBuf, MachineTierProcessCondition> STREAM_CODEC = StreamCodec.composite(
            TIER_STREAM_CODEC,
            MachineTierProcessCondition::tier,
            MachineTierProcessCondition::new);

    @Override
    public boolean canProcessRecipe(Context context, MachineRecipe recipe) {
        var casing = context.getBlockEntity().components.getNullable(CasingComponent.class);
        return casing != null && casing.getCableTier() == tier;
    }

    @Override
    public void appendDescription(List<Component> list) {
        list.add(MIText.RequiresMachineTier.text(tier.shortEnglishName()));
    }

    @Override
    public ItemStack icon() {
        return tier.itemKey == null ? ItemStack.EMPTY : BuiltInRegistries.ITEM.get(tier.itemKey).getDefaultInstance();
    }

    @Override
    public MapCodec<? extends MachineProcessCondition> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<? super RegistryFriendlyByteBuf, ? extends MachineProcessCondition> streamCodec() {
        return STREAM_CODEC;
    }
}
