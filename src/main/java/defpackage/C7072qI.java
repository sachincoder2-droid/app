package defpackage;

import android.util.CloseGuard;

/* JADX INFO: renamed from: qI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7072qI implements InterfaceC7339rI {
    public final CloseGuard O = new CloseGuard();

    @Override // defpackage.InterfaceC7339rI
    public final void a() {
        this.O.warnIfOpen();
    }

    @Override // defpackage.InterfaceC7339rI
    public final void close() {
        this.O.close();
    }

    @Override // defpackage.InterfaceC7339rI
    public final void d(String str) {
        this.O.open(str);
    }
}
