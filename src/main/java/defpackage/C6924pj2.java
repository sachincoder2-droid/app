package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: pj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6924pj2 implements Iterable, TE0 {
    public final C2508Yc2 O;
    public final int P;
    public final G9 Q;

    public C6924pj2(C2508Yc2 c2508Yc2, int i, AbstractC3725dn0 abstractC3725dn0, G9 g9) {
        this.O = c2508Yc2;
        this.P = i;
        this.Q = g9;
        abstractC3725dn0.getClass();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C3457cn0(this.O, this.P, null, this.Q);
    }
}
