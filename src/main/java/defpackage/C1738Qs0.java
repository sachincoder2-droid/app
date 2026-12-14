package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: Qs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1738Qs0 implements InterfaceC0035Ai0 {
    public final C2946at0 O;
    public final /* synthetic */ C2466Xs0 P;

    public C1738Qs0(C2466Xs0 c2466Xs0, C2946at0 c2946at0) {
        this.P = c2466Xs0;
        this.O = c2946at0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        C2466Xs0 c2466Xs0 = this.P;
        C2946at0 c2946at0 = this.O;
        try {
            c2946at0.d(this);
            do {
            } while (c2946at0.c(false, this));
            c2466Xs0.c(1, 9, null);
        } catch (IOException e) {
            c2466Xs0.c(2, 2, e);
        } finally {
            c2466Xs0.c(3, 3, null);
            AbstractC5471kJ2.d(c2946at0);
        }
        return UG2.a;
    }
}
