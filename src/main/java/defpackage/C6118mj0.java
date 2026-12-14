package defpackage;

import android.media.SoundPool;

/* JADX INFO: renamed from: mj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6118mj0 implements SoundPool.OnLoadCompleteListener {
    @Override // android.media.SoundPool.OnLoadCompleteListener
    public final void onLoadComplete(SoundPool soundPool, int i, int i2) {
        if (i2 == 0) {
            C7190qj0.f.add(Integer.valueOf(i));
        }
    }
}
