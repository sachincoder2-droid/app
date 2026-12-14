package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: Mu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1331Mu1 extends AbstractC2371Wu1 {
    public static final C1331Mu1 c;

    static {
        int i = 1;
        c = new C1331Mu1(0, i, i);
    }

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        ((ArrayList) c8711wQ.e).add((InterfaceC0035Ai0) c1961Sw.f(0));
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String c(int i) {
        return AbstractC9445z83.a(i, 0) ? "effect" : super.c(i);
    }
}
