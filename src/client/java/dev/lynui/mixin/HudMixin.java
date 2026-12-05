package dev.lynui.mixin;
import dev.lynui.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.scoreboard.*;
import net.minecraft.text.Text;
import java.util.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(InGameHud.class)
public class HudMixin {
 @Inject(method="renderCrosshair",at=@At("HEAD"),cancellable=true)
 private void lynuiCrosshair(DrawContext d,RenderTickCounter t,CallbackInfo ci){var c=MinecraftClient.getInstance();if(Lynui.enabled("Custom Crosshair")&&c.player!=null&&!c.player.isSpectator()&&c.options.getPerspective().isFirstPerson())ci.cancel();}
 @Inject(method="renderHotbar",at=@At("HEAD"),cancellable=true)
 private void lynuiHotbar(DrawContext d,RenderTickCounter t,CallbackInfo ci){var c=MinecraftClient.getInstance();if(Lynui.enabled("Custom Hotbar")&&c.player!=null&&!c.player.isSpectator())ci.cancel();}
 @Inject(method="renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",at=@At("HEAD"),cancellable=true)
 private void lynuiScoreboard(DrawContext d,ScoreboardObjective objective,CallbackInfo ci){if(!Lynui.enabled("Custom Scoreboard"))return;List<Text> rows=new ArrayList<>();rows.add(objective.getDisplayName());var board=objective.getScoreboard();board.getScoreboardEntries(objective).stream().filter(e->!e.hidden()).sorted(Comparator.comparingInt(ScoreboardEntry::value).reversed().thenComparing(ScoreboardEntry::owner,String.CASE_INSENSITIVE_ORDER)).limit(15).forEach(e->rows.add(Team.decorateName(board.getScoreHolderTeam(e.owner()),e.name()).append(Text.literal("  ")).append(e.formatted(objective.getNumberFormatOr(net.minecraft.scoreboard.number.StyledNumberFormat.RED)))));Hud.scoreboard(rows);ci.cancel();}
}
