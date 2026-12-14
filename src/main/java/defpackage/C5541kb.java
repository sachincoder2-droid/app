package defpackage;

import android.graphics.Typeface;

/* JADX INFO: renamed from: kb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5541kb extends Cg3 {
    public final /* synthetic */ InterfaceC2077Tz a;
    public final /* synthetic */ C6586oU1 b;

    public C5541kb(C2181Uz c2181Uz, C6586oU1 c6586oU1) {
        this.a = c2181Uz;
        this.b = c6586oU1;
    }

    @Override // defpackage.Cg3
    public final void e(int i) {
        this.a.o(new IllegalStateException("Unable to load font " + this.b + " (reason=" + i + ')'));
    }

    @Override // defpackage.Cg3
    public final void f(Typeface typeface) {
        this.a.l(typeface);
    }
}
