package defpackage;

import android.media.projection.MediaProjection;

/* JADX INFO: loaded from: classes.dex */
public final class NZ1 extends MediaProjection.Callback {
    public final /* synthetic */ C8711wQ a;

    public NZ1(C8711wQ c8711wQ) {
        this.a = c8711wQ;
    }

    @Override // android.media.projection.MediaProjection.Callback
    public final void onStop() {
        this.a.m();
    }
}
