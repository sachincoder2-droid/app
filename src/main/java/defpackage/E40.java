package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class E40 {
    public final /* synthetic */ int a = 0;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;

    public E40(C0950Jd c0950Jd, long j) {
        String str = c0950Jd.O;
        C5294jf0 c5294jf0 = new C5294jf0(1);
        c5294jf0.d = str;
        c5294jf0.b = -1;
        c5294jf0.c = -1;
        this.f = c5294jf0;
        this.b = SA2.e(j);
        this.c = SA2.d(j);
        this.d = -1;
        this.e = -1;
        int iE = SA2.e(j);
        int iD = SA2.d(j);
        String str2 = c0950Jd.O;
        if (iE < 0 || iE > str2.length()) {
            StringBuilder sbH = AbstractC6079mb1.h("start (", iE, ") offset is outside of text region ");
            sbH.append(str2.length());
            throw new IndexOutOfBoundsException(sbH.toString());
        }
        if (iD < 0 || iD > str2.length()) {
            StringBuilder sbH2 = AbstractC6079mb1.h("end (", iD, ") offset is outside of text region ");
            sbH2.append(str2.length());
            throw new IndexOutOfBoundsException(sbH2.toString());
        }
        if (iE > iD) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(iE, iD, "Do not set reversed range: ", " > "));
        }
    }

    public void a(int i, int i2) {
        long jB = Pa3.b(i, i2);
        ((C5294jf0) this.f).l(i, "", i2);
        long jD = V53.d(Pa3.b(this.b, this.c), jB);
        h(SA2.e(jD));
        g(SA2.d(jD));
        int i3 = this.d;
        if (i3 != -1) {
            long jD2 = V53.d(Pa3.b(i3, this.e), jB);
            if (SA2.b(jD2)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = SA2.e(jD2);
                this.e = SA2.d(jD2);
            }
        }
    }

    public char b(int i) {
        C5294jf0 c5294jf0 = (C5294jf0) this.f;
        C1961Sw c1961Sw = (C1961Sw) c5294jf0.e;
        if (c1961Sw != null && i >= c5294jf0.b) {
            int iB = c1961Sw.b - c1961Sw.b();
            int i2 = c5294jf0.b;
            if (i >= iB + i2) {
                return ((String) c5294jf0.d).charAt(i - ((iB - c5294jf0.c) + i2));
            }
            int i3 = i - i2;
            int i4 = c1961Sw.c;
            return i3 < i4 ? ((char[]) c1961Sw.e)[i3] : ((char[]) c1961Sw.e)[(i3 - i4) + c1961Sw.d];
        }
        return ((String) c5294jf0.d).charAt(i);
    }

    public SA2 c() {
        int i = this.d;
        if (i != -1) {
            return new SA2(Pa3.b(i, this.e));
        }
        return null;
    }

    public void d(int i, String str, int i2) {
        C5294jf0 c5294jf0 = (C5294jf0) this.f;
        if (i < 0 || i > c5294jf0.e()) {
            StringBuilder sbH = AbstractC6079mb1.h("start (", i, ") offset is outside of text region ");
            sbH.append(c5294jf0.e());
            throw new IndexOutOfBoundsException(sbH.toString());
        }
        if (i2 < 0 || i2 > c5294jf0.e()) {
            StringBuilder sbH2 = AbstractC6079mb1.h("end (", i2, ") offset is outside of text region ");
            sbH2.append(c5294jf0.e());
            throw new IndexOutOfBoundsException(sbH2.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(i, i2, "Do not set reversed range: ", " > "));
        }
        c5294jf0.l(i, str, i2);
        h(str.length() + i);
        g(str.length() + i);
        this.d = -1;
        this.e = -1;
    }

    public void e(int i, int i2) {
        C5294jf0 c5294jf0 = (C5294jf0) this.f;
        if (i < 0 || i > c5294jf0.e()) {
            StringBuilder sbH = AbstractC6079mb1.h("start (", i, ") offset is outside of text region ");
            sbH.append(c5294jf0.e());
            throw new IndexOutOfBoundsException(sbH.toString());
        }
        if (i2 < 0 || i2 > c5294jf0.e()) {
            StringBuilder sbH2 = AbstractC6079mb1.h("end (", i2, ") offset is outside of text region ");
            sbH2.append(c5294jf0.e());
            throw new IndexOutOfBoundsException(sbH2.toString());
        }
        if (i >= i2) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(i, i2, "Do not set reversed or empty range: ", " > "));
        }
        this.d = i;
        this.e = i2;
    }

    public void f(int i, int i2) {
        C5294jf0 c5294jf0 = (C5294jf0) this.f;
        if (i < 0 || i > c5294jf0.e()) {
            StringBuilder sbH = AbstractC6079mb1.h("start (", i, ") offset is outside of text region ");
            sbH.append(c5294jf0.e());
            throw new IndexOutOfBoundsException(sbH.toString());
        }
        if (i2 < 0 || i2 > c5294jf0.e()) {
            StringBuilder sbH2 = AbstractC6079mb1.h("end (", i2, ") offset is outside of text region ");
            sbH2.append(c5294jf0.e());
            throw new IndexOutOfBoundsException(sbH2.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(i, i2, "Do not set reversed range: ", " > "));
        }
        h(i);
        g(i2);
    }

    public void g(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("Cannot set selectionEnd to a negative value: ", i).toString());
        }
        this.c = i;
    }

    public void h(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("Cannot set selectionStart to a negative value: ", i).toString());
        }
        this.b = i;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return ((C5294jf0) this.f).toString();
            default:
                return super.toString();
        }
    }

    public E40(LinkedHashSet linkedHashSet, int i, int i2, int i3, int i4) {
        this.f = linkedHashSet;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }
}
