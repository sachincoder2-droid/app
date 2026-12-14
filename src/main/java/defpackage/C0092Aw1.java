package defpackage;

import android.hardware.camera2.params.OutputConfiguration;

/* JADX INFO: renamed from: Aw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0092Aw1 extends C9654zw1 {
    @Override // defpackage.C9654zw1, defpackage.C9118xw1
    public final Object c() {
        Object obj = this.a;
        Re3.c(obj instanceof OutputConfiguration);
        return obj;
    }

    @Override // defpackage.C9654zw1, defpackage.C9118xw1
    public final void f(long j) {
        ((OutputConfiguration) c()).setDynamicRangeProfile(j);
    }

    @Override // defpackage.C9118xw1
    public final void h(long j) {
        if (j == -1) {
            return;
        }
        ((OutputConfiguration) c()).setStreamUseCase(j);
    }
}
