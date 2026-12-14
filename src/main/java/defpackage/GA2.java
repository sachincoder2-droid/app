package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.text.BreakIterator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class GA2 {
    public final FA2 a;
    public final C7994tj1 b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public GA2(FA2 fa2, C7994tj1 c7994tj1, long j) {
        this.a = fa2;
        this.b = c7994tj1;
        this.c = j;
        ArrayList arrayList = c7994tj1.h;
        float fD = 0.0f;
        this.d = arrayList.isEmpty() ? 0.0f : ((C6447ny1) arrayList.get(0)).a.d.d(0);
        ArrayList arrayList2 = c7994tj1.h;
        if (!arrayList2.isEmpty()) {
            C6447ny1 c6447ny1 = (C6447ny1) AbstractC6552oM.R(arrayList2);
            EA2 ea2 = c6447ny1.a.d;
            fD = ea2.d(ea2.g - 1) + c6447ny1.f;
        }
        this.e = fD;
        this.f = c7994tj1.g;
    }

    public final EnumC6050mU1 a(int i) {
        C7994tj1 c7994tj1 = this.b;
        c7994tj1.k(i);
        int length = ((C0950Jd) c7994tj1.a.b).O.length();
        ArrayList arrayList = c7994tj1.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(i == length ? AbstractC6820pM.f(arrayList) : AbstractC5416k63.a(arrayList, i));
        return c6447ny1.a.d.f.isRtlCharAt(c6447ny1.b(i)) ? EnumC6050mU1.P : EnumC6050mU1.O;
    }

    public final C6298nP1 b(int i) {
        float fI;
        float fI2;
        float fH;
        float fH2;
        C7994tj1 c7994tj1 = this.b;
        c7994tj1.j(i);
        ArrayList arrayList = c7994tj1.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(AbstractC5416k63.a(arrayList, i));
        C0942Jb c0942Jb = c6447ny1.a;
        int iB = c6447ny1.b(i);
        CharSequence charSequence = c0942Jb.e;
        if (iB < 0 || iB >= charSequence.length()) {
            StringBuilder sbH = AbstractC6079mb1.h("offset(", iB, ") is out of bounds [0,");
            sbH.append(charSequence.length());
            sbH.append(')');
            throw new IllegalArgumentException(sbH.toString().toString());
        }
        EA2 ea2 = c0942Jb.d;
        Layout layout = ea2.f;
        int lineForOffset = layout.getLineForOffset(iB);
        float fG = ea2.g(lineForOffset);
        float fE = ea2.e(lineForOffset);
        boolean z = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iB);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                fH = ea2.i(iB, false);
                fH2 = ea2.i(iB + 1, true);
            } else if (zIsRtlCharAt) {
                fH = ea2.h(iB, false);
                fH2 = ea2.h(iB + 1, true);
            } else {
                fI = ea2.i(iB, false);
                fI2 = ea2.i(iB + 1, true);
            }
            float f = fH;
            fI = fH2;
            fI2 = f;
        } else {
            fI = ea2.h(iB, false);
            fI2 = ea2.h(iB + 1, true);
        }
        RectF rectF = new RectF(fI, fG, fI2, fE);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = rectF.right;
        float f5 = rectF.bottom;
        long jA = R73.a(0.0f, c6447ny1.f);
        return new C6298nP1(C1935Sp1.e(jA) + f2, C1935Sp1.f(jA) + f3, C1935Sp1.e(jA) + f4, C1935Sp1.f(jA) + f5);
    }

    public final C6298nP1 c(int i) {
        C7994tj1 c7994tj1 = this.b;
        c7994tj1.k(i);
        int length = ((C0950Jd) c7994tj1.a.b).O.length();
        ArrayList arrayList = c7994tj1.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(i == length ? AbstractC6820pM.f(arrayList) : AbstractC5416k63.a(arrayList, i));
        C0942Jb c0942Jb = c6447ny1.a;
        int iB = c6447ny1.b(i);
        CharSequence charSequence = c0942Jb.e;
        if (iB < 0 || iB > charSequence.length()) {
            StringBuilder sbH = AbstractC6079mb1.h("offset(", iB, ") is out of bounds [0,");
            sbH.append(charSequence.length());
            sbH.append(']');
            throw new IllegalArgumentException(sbH.toString().toString());
        }
        EA2 ea2 = c0942Jb.d;
        float fH = ea2.h(iB, false);
        int lineForOffset = ea2.f.getLineForOffset(iB);
        float fG = ea2.g(lineForOffset);
        float fE = ea2.e(lineForOffset);
        long jA = R73.a(0.0f, c6447ny1.f);
        return new C6298nP1(C1935Sp1.e(jA) + fH, C1935Sp1.f(jA) + fG, C1935Sp1.e(jA) + fH, C1935Sp1.f(jA) + fE);
    }

    public final boolean d() {
        long j = this.c;
        float f = (int) (j >> 32);
        C7994tj1 c7994tj1 = this.b;
        return f < c7994tj1.d || c7994tj1.c || ((float) ((int) (j & 4294967295L))) < c7994tj1.e;
    }

    public final int e(int i, boolean z) {
        int iF;
        C7994tj1 c7994tj1 = this.b;
        c7994tj1.l(i);
        ArrayList arrayList = c7994tj1.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(AbstractC5416k63.b(i, arrayList));
        C0942Jb c0942Jb = c6447ny1.a;
        int i2 = i - c6447ny1.d;
        EA2 ea2 = c0942Jb.d;
        if (z) {
            Layout layout = ea2.f;
            if (layout.getEllipsisStart(i2) == 0) {
                C8890x5 c8890x5C = ea2.c();
                Layout layout2 = (Layout) c8890x5C.b;
                iF = c8890x5C.A(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                iF = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            iF = ea2.f(i2);
        }
        return iF + c6447ny1.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GA2)) {
            return false;
        }
        GA2 ga2 = (GA2) obj;
        return AbstractC2894ag3.b(this.a, ga2.a) && AbstractC2894ag3.b(this.b, ga2.b) && C3568dC0.a(this.c, ga2.c) && this.d == ga2.d && this.e == ga2.e && AbstractC2894ag3.b(this.f, ga2.f);
    }

    public final int f(int i) {
        int iA;
        C7994tj1 c7994tj1 = this.b;
        int length = ((C0950Jd) c7994tj1.a.b).O.length();
        ArrayList arrayList = c7994tj1.h;
        if (i >= length) {
            iA = AbstractC6820pM.f(arrayList);
        } else {
            iA = i < 0 ? 0 : AbstractC5416k63.a(arrayList, i);
        }
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(iA);
        return c6447ny1.a.d.f.getLineForOffset(c6447ny1.b(i)) + c6447ny1.d;
    }

    public final float g(int i) {
        C7994tj1 c7994tj1 = this.b;
        c7994tj1.l(i);
        ArrayList arrayList = c7994tj1.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(AbstractC5416k63.b(i, arrayList));
        C0942Jb c0942Jb = c6447ny1.a;
        int i2 = i - c6447ny1.d;
        EA2 ea2 = c0942Jb.d;
        return ea2.f.getLineLeft(i2) + (i2 == ea2.g + (-1) ? ea2.j : 0.0f);
    }

    public final float h(int i) {
        C7994tj1 c7994tj1 = this.b;
        c7994tj1.l(i);
        ArrayList arrayList = c7994tj1.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(AbstractC5416k63.b(i, arrayList));
        C0942Jb c0942Jb = c6447ny1.a;
        int i2 = i - c6447ny1.d;
        EA2 ea2 = c0942Jb.d;
        return ea2.f.getLineRight(i2) + (i2 == ea2.g + (-1) ? ea2.k : 0.0f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, PU1.b(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final int i(int i) {
        C7994tj1 c7994tj1 = this.b;
        c7994tj1.l(i);
        ArrayList arrayList = c7994tj1.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(AbstractC5416k63.b(i, arrayList));
        C0942Jb c0942Jb = c6447ny1.a;
        return c0942Jb.d.f.getLineStart(i - c6447ny1.d) + c6447ny1.b;
    }

    public final EnumC6050mU1 j(int i) {
        C7994tj1 c7994tj1 = this.b;
        c7994tj1.k(i);
        int length = ((C0950Jd) c7994tj1.a.b).O.length();
        ArrayList arrayList = c7994tj1.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(i == length ? AbstractC6820pM.f(arrayList) : AbstractC5416k63.a(arrayList, i));
        C0942Jb c0942Jb = c6447ny1.a;
        int iB = c6447ny1.b(i);
        EA2 ea2 = c0942Jb.d;
        return ea2.f.getParagraphDirection(ea2.f.getLineForOffset(iB)) == 1 ? EnumC6050mU1.O : EnumC6050mU1.P;
    }

    public final C1461Ob k(int i, int i2) {
        C7994tj1 c7994tj1 = this.b;
        C8890x5 c8890x5 = c7994tj1.a;
        if (i < 0 || i > i2 || i2 > ((C0950Jd) c8890x5.b).O.length()) {
            StringBuilder sbK = AbstractC1329Mu.k(i, i2, "Start(", ") or End(", ") is out of range [0..");
            sbK.append(((C0950Jd) c8890x5.b).O.length());
            sbK.append("), or start > end!");
            throw new IllegalArgumentException(sbK.toString().toString());
        }
        if (i == i2) {
            return AbstractC7148qa3.a();
        }
        C1461Ob c1461ObA = AbstractC7148qa3.a();
        AbstractC5416k63.d(c7994tj1.h, Pa3.b(i, i2), new C7161qd1(c1461ObA, i, i2, 1));
        return c1461ObA;
    }

    public final long l(int i) {
        int iPreceding;
        int iFollowing;
        int iFollowing2;
        C7994tj1 c7994tj1 = this.b;
        c7994tj1.k(i);
        int length = ((C0950Jd) c7994tj1.a.b).O.length();
        ArrayList arrayList = c7994tj1.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(i == length ? AbstractC6820pM.f(arrayList) : AbstractC5416k63.a(arrayList, i));
        C0942Jb c0942Jb = c6447ny1.a;
        int iB = c6447ny1.b(i);
        C5294jf0 c5294jf0J = c0942Jb.d.j();
        c5294jf0J.b(iB);
        BreakIterator breakIterator = (BreakIterator) c5294jf0J.e;
        if (c5294jf0J.j(breakIterator.preceding(iB))) {
            c5294jf0J.b(iB);
            iPreceding = iB;
            while (iPreceding != -1 && (!c5294jf0J.j(iPreceding) || c5294jf0J.g(iPreceding))) {
                c5294jf0J.b(iPreceding);
                iPreceding = breakIterator.preceding(iPreceding);
            }
        } else {
            c5294jf0J.b(iB);
            if (c5294jf0J.i(iB)) {
                iPreceding = (!breakIterator.isBoundary(iB) || c5294jf0J.f(iB)) ? breakIterator.preceding(iB) : iB;
            } else {
                iPreceding = c5294jf0J.f(iB) ? breakIterator.preceding(iB) : -1;
            }
        }
        if (iPreceding == -1) {
            iPreceding = iB;
        }
        c5294jf0J.b(iB);
        if (c5294jf0J.g(breakIterator.following(iB))) {
            c5294jf0J.b(iB);
            iFollowing = iB;
            while (iFollowing != -1 && (c5294jf0J.j(iFollowing) || !c5294jf0J.g(iFollowing))) {
                c5294jf0J.b(iFollowing);
                iFollowing = breakIterator.following(iFollowing);
            }
        } else {
            c5294jf0J.b(iB);
            if (c5294jf0J.f(iB)) {
                iFollowing2 = (!breakIterator.isBoundary(iB) || c5294jf0J.i(iB)) ? breakIterator.following(iB) : iB;
            } else if (c5294jf0J.i(iB)) {
                iFollowing2 = breakIterator.following(iB);
            } else {
                iFollowing = -1;
            }
            iFollowing = iFollowing2;
        }
        if (iFollowing != -1) {
            iB = iFollowing;
        }
        return c6447ny1.a(Pa3.b(iPreceding, iB), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + ((Object) C3568dC0.d(this.c)) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ')';
    }
}
