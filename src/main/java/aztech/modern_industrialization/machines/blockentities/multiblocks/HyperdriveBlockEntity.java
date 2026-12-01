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

package aztech.modern_industrialization.machines.blockentities.multiblocks;

import static aztech.modern_industrialization.machines.multiblocks.HatchTypes.*;

import aztech.modern_industrialization.MI;
import aztech.modern_industrialization.MIBlock;
import aztech.modern_industrialization.compat.rei.machines.ReiMachineRecipes;
import aztech.modern_industrialization.machines.BEP;
import aztech.modern_industrialization.machines.models.MachineCasings;
import aztech.modern_industrialization.machines.multiblocks.HatchFlags;
import aztech.modern_industrialization.machines.multiblocks.ShapeTemplate;
import aztech.modern_industrialization.machines.multiblocks.SimpleMember;

public class HyperdriveBlockEntity extends FusionReactorBlockEntity {
    private static final ShapeTemplate SHAPE = createShape();

    public HyperdriveBlockEntity(BEP bep) {
        super(bep, "hyperdrive", SHAPE);
    }

    public static void registerReiShape() {
        ReiMachineRecipes.registerMultiblockShape("hyperdrive", SHAPE);
    }

    private static ShapeTemplate createShape() {
        SimpleMember plasmaCasing = SimpleMember.forBlock(MIBlock.BLOCK_DEFINITIONS.get(MI.id("plasma_handling_iridium_machine_casing")));
        SimpleMember plasmaPipe = SimpleMember.forBlock(MIBlock.BLOCK_DEFINITIONS.get(MI.id("iridium_machine_casing_pipe")));
        HatchFlags hatchFlags = new HatchFlags.Builder().with(FLUID_INPUT, FLUID_OUTPUT, ENERGY_INPUT).build();

        return new ShapeTemplate.LayeredBuilder(MachineCasings.PLASMA_HANDLING_IRIDIUM, new String[][] {
                { " HHH ", "HHHHH", "HHHHH", "HHHHH", "HHHHH", "HHHHH", " HHH " },
                { "     ", "     ", "  C  ", " CPC ", "  C  ", "     ", "     " },
                { "     ", "  C  ", " CPC ", "CPPPC", " CPC ", "  C  ", "     " },
                { "     ", " CCC ", "CPPPC", "CPPPC", "CPPPC", " CCC ", "     " },
                { "     ", "  C  ", " CPC ", "CPPPC", " CPC ", "  C  ", "     " },
                { "     ", "     ", "  C  ", " CPC ", "  C  ", "     ", "     " },
                { " HHH ", "HHHHH", "HHHHH", "HH#HH", "HHHHH", "HHHHH", " HHH " },
        })
                .key('C', plasmaCasing, null)
                .key('P', plasmaPipe, null)
                .key('H', plasmaCasing, hatchFlags)
                .build();
    }
}
