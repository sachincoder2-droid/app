package defpackage;

import android.media.MediaCodec;
import android.view.Surface;

/* JADX INFO: renamed from: m60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5949m60 {
    public static Surface a() {
        return MediaCodec.createPersistentInputSurface();
    }

    public static void b(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setInputSurface(surface);
    }
}
