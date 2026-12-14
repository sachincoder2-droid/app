package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: ru1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7502ru1 extends AbstractC2371Wu1 {
    public static final C7502ru1 c = new C7502ru1(0, 2, 1);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        C5695l9 c5695l9 = (C5695l9) c1961Sw.f(0);
        Object objF = c1961Sw.f(1);
        if (objF instanceof C8185uS1) {
            ((ArrayList) c8711wQ.c).add(((C8185uS1) objF).a);
        }
        if (c2878ad2.n != 0) {
            AbstractC5255jW2.c("Can only append a slot if not current inserting");
            throw null;
        }
        int i = c2878ad2.i;
        int i2 = c2878ad2.j;
        int iC = c2878ad2.c(c5695l9);
        int iF = c2878ad2.f(c2878ad2.p(iC + 1), c2878ad2.b);
        c2878ad2.i = iF;
        c2878ad2.j = iF;
        c2878ad2.t(1, iC);
        if (i >= iF) {
            i++;
            i2++;
        }
        c2878ad2.c[iF] = objF;
        c2878ad2.i = i;
        c2878ad2.j = i2;
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String c(int i) {
        if (AbstractC9445z83.a(i, 0)) {
            return "anchor";
        }
        return AbstractC9445z83.a(i, 1) ? "value" : super.c(i);
    }
}
