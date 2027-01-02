package com.sonora.player.audio;

import android.os.Bundle;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.session.CommandButton;
import androidx.media3.session.SessionCommand;
import coil.network.HttpException;
import com.sonora.player.settings.AppSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes.dex */
public abstract class NowPlayingCenter {
    public static final List customCommands;
    public static final SessionCommand repeatCommand;
    public static final SessionCommand shuffleCommand;
    public static final SessionCommand skipBackCommand;
    public static final SessionCommand skipForwardCommand;

    static {
        Bundle bundle = Bundle.EMPTY;
        SessionCommand sessionCommand = new SessionCommand("com.sonora.player.SHUFFLE", bundle);
        shuffleCommand = sessionCommand;
        SessionCommand sessionCommand2 = new SessionCommand("com.sonora.player.REPEAT", bundle);
        repeatCommand = sessionCommand2;
        SessionCommand sessionCommand3 = new SessionCommand("com.sonora.player.SKIP_BACK", bundle);
        skipBackCommand = sessionCommand3;
        SessionCommand sessionCommand4 = new SessionCommand("com.sonora.player.SKIP_FORWARD", bundle);
        skipForwardCommand = sessionCommand4;
        customCommands = CollectionsKt__CollectionsKt.listOf((Object[]) new SessionCommand[]{sessionCommand, sessionCommand2, sessionCommand3, sessionCommand4});
    }

    public static ArrayList buttons(AppSettings appSettings) {
        int i;
        int i2;
        ArrayList arrayList = new ArrayList(4);
        if (((Boolean) appSettings.lockScreenSkipButtons$delegate.getValue(AppSettings.$$delegatedProperties[13])).booleanValue()) {
            int seekStepSeconds = (int) appSettings.getSeekStepSeconds();
            CommandButton.Builder builder = new CommandButton.Builder(seekStepSeconds != 5 ? seekStepSeconds != 10 ? seekStepSeconds != 15 ? seekStepSeconds != 30 ? 57410 : 57434 : 1040473 : 57433 : 57435);
            builder.displayName = Scale$$ExternalSyntheticOutline0.m(seekStepSeconds, "Back ", " seconds");
            builder.setSessionCommand(skipBackCommand);
            arrayList.add(builder.build());
            CommandButton.Builder builder2 = new CommandButton.Builder(seekStepSeconds != 5 ? seekStepSeconds != 10 ? seekStepSeconds != 15 ? seekStepSeconds != 30 ? 63220 : 57431 : 1040470 : 57430 : 57432);
            builder2.displayName = Scale$$ExternalSyntheticOutline0.m(seekStepSeconds, "Forward ", " seconds");
            builder2.setSessionCommand(skipForwardCommand);
            arrayList.add(builder2.build());
        }
        int ordinal = appSettings.getShuffleMode().ordinal();
        if (ordinal == 0) {
            i = 1040452;
        } else if (ordinal == 1) {
            i = 57411;
        } else {
            if (ordinal != 2) {
                throw new HttpException();
            }
            i = 1040451;
        }
        CommandButton.Builder builder3 = new CommandButton.Builder(i);
        builder3.displayName = appSettings.getShuffleMode().label;
        builder3.setSessionCommand(shuffleCommand);
        arrayList.add(builder3.build());
        int ordinal2 = appSettings.getRepeatMode().ordinal();
        if (ordinal2 == 0) {
            i2 = 1040448;
        } else if (ordinal2 == 1) {
            i2 = 57408;
        } else if (ordinal2 == 2) {
            i2 = 57409;
        } else {
            if (ordinal2 != 3) {
                throw new HttpException();
            }
            i2 = 57415;
        }
        CommandButton.Builder builder4 = new CommandButton.Builder(i2);
        builder4.displayName = appSettings.getRepeatMode().label;
        builder4.setSessionCommand(repeatCommand);
        arrayList.add(builder4.build());
        return arrayList;
    }
}
