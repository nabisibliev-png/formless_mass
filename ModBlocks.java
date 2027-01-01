public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ExampleMod.MODID);
public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ExampleMod.MODID);

public static final DeferredBlock<Block> FORMLESS_MASS = BLOCKS.register("formless_mass", FormlessMassBlock::new);
public static final DeferredItem<BlockItem> FORMLESS_MASS_ITEM = ITEMS.registerSimpleBlockItem("formless_mass", FORMLESS_MASS);
