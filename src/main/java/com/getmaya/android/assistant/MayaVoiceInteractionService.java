package com.getmaya.android.assistant;

import android.service.voice.VoiceInteractionService;
import com.getmaya.android.core.MayaForegroundService;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC6079mb1;
import defpackage.GD0;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/assistant/MayaVoiceInteractionService;", "Landroid/service/voice/VoiceInteractionService;", "<init>", "()V", "T03", "app_release"}, k = 1, mv = {1, 9, 0})
public final class MayaVoiceInteractionService extends VoiceInteractionService {
    public static volatile boolean O;

    @Override // android.service.voice.VoiceInteractionService
    public final void onReady() {
        super.onReady();
        O = true;
        GD0 gd0 = MayaForegroundService.T5;
        boolean z = MayaForegroundService.e6;
        File file = AbstractC3806e6.a;
        AbstractC6079mb1.k("ASSISTANT voice interaction service ready (bound) deafStandby=", z);
        if (z) {
            GD0.v(2, this, "when the assistant service was bound", false);
        }
    }

    @Override // android.service.voice.VoiceInteractionService
    public final void onShutdown() {
        O = false;
        AbstractC3806e6.c("ASSISTANT voice interaction service shut down (unbound)");
        super.onShutdown();
    }
}
