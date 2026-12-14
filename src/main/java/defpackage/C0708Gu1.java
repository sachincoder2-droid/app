package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: Gu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0708Gu1 extends AbstractC2371Wu1 {
    public static final C0708Gu1 c = new C0708Gu1(1, 0, 2);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        C5695l9 c5695l9;
        int iC;
        int iE = c1961Sw.e(0);
        if (!(c2878ad2.n == 0)) {
            AbstractC5255jW2.c("Cannot move a group while inserting");
            throw null;
        }
        if (!(iE >= 0)) {
            AbstractC5255jW2.c("Parameter offset is out of bounds");
            throw null;
        }
        if (iE == 0) {
            return;
        }
        int i = c2878ad2.t;
        int i2 = c2878ad2.v;
        int i3 = c2878ad2.u;
        int iS = i;
        while (iE > 0) {
            iS += AbstractC9264yU0.s(c2878ad2.p(iS), c2878ad2.b);
            if (iS > i3) {
                AbstractC5255jW2.c("Parameter offset is out of bounds");
                throw null;
            }
            iE--;
        }
        int iS2 = AbstractC9264yU0.s(c2878ad2.p(iS), c2878ad2.b);
        int iF = c2878ad2.f(c2878ad2.p(c2878ad2.t), c2878ad2.b);
        int iF2 = c2878ad2.f(c2878ad2.p(iS), c2878ad2.b);
        int i4 = iS + iS2;
        int iF3 = c2878ad2.f(c2878ad2.p(i4), c2878ad2.b);
        int i5 = iF3 - iF2;
        c2878ad2.t(i5, Math.max(c2878ad2.t - 1, 0));
        c2878ad2.s(iS2);
        int[] iArr = c2878ad2.b;
        int iP = c2878ad2.p(i4) * 5;
        AbstractC0450Ei.l(c2878ad2.p(i) * 5, iP, (iS2 * 5) + iP, iArr, iArr);
        if (i5 > 0) {
            Object[] objArr = c2878ad2.c;
            AbstractC0450Ei.n(objArr, objArr, iF, c2878ad2.g(iF2 + i5), c2878ad2.g(iF3 + i5));
        }
        int i6 = iF2 + i5;
        int i7 = i6 - iF;
        int i8 = c2878ad2.k;
        int i9 = c2878ad2.l;
        int length = c2878ad2.c.length;
        int i10 = c2878ad2.m;
        int i11 = i + iS2;
        int i12 = i;
        while (i12 < i11) {
            int iP2 = c2878ad2.p(i12);
            int i13 = i11;
            int i14 = i7;
            iArr[(iP2 * 5) + 4] = C2878ad2.h(C2878ad2.h(c2878ad2.f(iP2, iArr) - i7, i10 < iP2 ? 0 : i8, i9, length), c2878ad2.k, c2878ad2.l, c2878ad2.c.length);
            i12++;
            i7 = i14;
            i11 = i13;
            i8 = i8;
            i9 = i9;
        }
        int i15 = i4 + iS2;
        int iN = c2878ad2.n();
        int iW = AbstractC9264yU0.w(i4, iN, c2878ad2.d);
        ArrayList arrayList = new ArrayList();
        if (iW >= 0) {
            while (iW < c2878ad2.d.size() && (iC = c2878ad2.c((c5695l9 = (C5695l9) c2878ad2.d.get(iW)))) >= i4 && iC < i15) {
                arrayList.add(c5695l9);
                c2878ad2.d.remove(iW);
            }
        }
        int i16 = i - i4;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            C5695l9 c5695l10 = (C5695l9) arrayList.get(i17);
            int iC2 = c2878ad2.c(c5695l10) + i16;
            if (iC2 >= c2878ad2.g) {
                c5695l10.a = -(iN - iC2);
            } else {
                c5695l10.a = iC2;
            }
            c2878ad2.d.add(AbstractC9264yU0.w(iC2, iN, c2878ad2.d), c5695l10);
        }
        if (!(!c2878ad2.D(i4, iS2))) {
            AbstractC5255jW2.c("Unexpectedly removed anchors");
            throw null;
        }
        c2878ad2.l(i2, c2878ad2.u, i);
        if (i5 > 0) {
            c2878ad2.E(i6, i5, i4 - 1);
        }
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String b(int i) {
        return AbstractC8909x83.d(i, 0) ? "offset" : super.b(i);
    }
}
