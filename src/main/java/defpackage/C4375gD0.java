package defpackage;

import android.view.View;

/* JADX INFO: renamed from: gD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4375gD0 implements InterfaceC7258r00 {
    public final /* synthetic */ View a;
    public final /* synthetic */ boolean b;

    public C4375gD0(View view, boolean z) {
        this.a = view;
        this.b = z;
    }

    @Override // defpackage.InterfaceC7258r00
    public final void a() {
        this.a.setKeepScreenOn(this.b);
    }
}
