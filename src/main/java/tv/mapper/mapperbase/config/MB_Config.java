package tv.mapper.mapperbase.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import net.fabricmc.loader.api.FabricLoader;
import tv.mapper.mapperbase.MapperBase;

/** Settings, in config/mapperbase-common.toml as before. */
public class MB_Config
{
    private static final String TAG_VIEWER = "enableTagViewer";

    public static boolean enableTagViewer;

    public static void load()
    {
        Path file = FabricLoader.getInstance().getConfigDir().resolve(MapperBase.MODID + "-common.toml");
        try
        {
            if(Files.notExists(file))
                Files.write(file, List.of("#Enable the Tag Viewer (press CTRL while cursor being on item). This is client-side only.", TAG_VIEWER + " = false"));

            enableTagViewer = Files.readAllLines(file).stream().map(line -> line.replace(" ", "").replace("\t", "")).anyMatch((TAG_VIEWER + "=true")::equals);
        }
        catch(IOException e)
        {
            MapperBase.LOGGER.error("Could not read {}, the Tag Viewer stays off", file, e);
        }
    }
}
