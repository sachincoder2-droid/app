package androidx.compose.foundation.layout;

import defpackage.AbstractC2894ag3;
import defpackage.C1206Lp;
import defpackage.C1309Mp;
import defpackage.C1413Np;
import defpackage.C7719si;
import defpackage.C7987ti;
import defpackage.C8289uq0;
import defpackage.C9009xX1;
import defpackage.InterfaceC3170bi1;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final FillElement a = new FillElement(1.0f, 2);
    public static final FillElement b = new FillElement(1.0f, 1);
    public static final FillElement c = new FillElement(1.0f, 3);
    public static final WrapContentElement d;
    public static final WrapContentElement e;
    public static final WrapContentElement f;
    public static final WrapContentElement g;
    public static final WrapContentElement h;
    public static final WrapContentElement i;

    static {
        C1206Lp c1206Lp = C8289uq0.b0;
        d = new WrapContentElement(2, false, new C7719si(c1206Lp), c1206Lp);
        C1206Lp c1206Lp2 = C8289uq0.a0;
        e = new WrapContentElement(2, false, new C7719si(c1206Lp2), c1206Lp2);
        C1309Mp c1309Mp = C8289uq0.Y;
        f = new WrapContentElement(1, false, new C7987ti(c1309Mp, 1), c1309Mp);
        C1309Mp c1309Mp2 = C8289uq0.X;
        g = new WrapContentElement(1, false, new C7987ti(c1309Mp2, 1), c1309Mp2);
        C1413Np c1413Np = C8289uq0.S;
        h = new WrapContentElement(3, false, new C9009xX1(c1413Np, 16), c1413Np);
        C1413Np c1413Np2 = C8289uq0.O;
        i = new WrapContentElement(3, false, new C9009xX1(c1413Np2, 16), c1413Np2);
    }

    public static final InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, float f2, float f3) {
        return interfaceC3170bi1.k(new UnspecifiedConstraintsElement(f2, f3));
    }

    public static /* synthetic */ InterfaceC3170bi1 b(InterfaceC3170bi1 interfaceC3170bi1, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return a(interfaceC3170bi1, f2, f3);
    }

    public static InterfaceC3170bi1 c(InterfaceC3170bi1 interfaceC3170bi1) {
        return interfaceC3170bi1.k(c);
    }

    public static final InterfaceC3170bi1 d(InterfaceC3170bi1 interfaceC3170bi1, float f2) {
        return interfaceC3170bi1.k(f2 == 1.0f ? a : new FillElement(f2, 2));
    }

    public static /* synthetic */ InterfaceC3170bi1 e(InterfaceC3170bi1 interfaceC3170bi1) {
        return d(interfaceC3170bi1, 1.0f);
    }

    public static final InterfaceC3170bi1 f(InterfaceC3170bi1 interfaceC3170bi1, float f2) {
        return interfaceC3170bi1.k(new SizeElement(0.0f, f2, 0.0f, f2, 5));
    }

    public static final InterfaceC3170bi1 g(InterfaceC3170bi1 interfaceC3170bi1, float f2, float f3) {
        return interfaceC3170bi1.k(new SizeElement(0.0f, f2, 0.0f, f3, 5));
    }

    public static /* synthetic */ InterfaceC3170bi1 h(InterfaceC3170bi1 interfaceC3170bi1, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = Float.NaN;
        }
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return g(interfaceC3170bi1, f2, f3);
    }

    public static final InterfaceC3170bi1 i(InterfaceC3170bi1 interfaceC3170bi1, float f2) {
        return interfaceC3170bi1.k(new SizeElement(f2, f2, f2, f2, false));
    }

    public static final InterfaceC3170bi1 j(InterfaceC3170bi1 interfaceC3170bi1, float f2, float f3) {
        return interfaceC3170bi1.k(new SizeElement(f2, f3, f2, f3, false));
    }

    public static InterfaceC3170bi1 k(InterfaceC3170bi1 interfaceC3170bi1, float f2, float f3, float f4, float f5, int i2) {
        return interfaceC3170bi1.k(new SizeElement(f2, (i2 & 2) != 0 ? Float.NaN : f3, (i2 & 4) != 0 ? Float.NaN : f4, (i2 & 8) != 0 ? Float.NaN : f5, false));
    }

    public static final InterfaceC3170bi1 l(InterfaceC3170bi1 interfaceC3170bi1, float f2) {
        return interfaceC3170bi1.k(new SizeElement(f2, f2, f2, f2, true));
    }

    public static final InterfaceC3170bi1 m(InterfaceC3170bi1 interfaceC3170bi1, float f2, float f3) {
        return interfaceC3170bi1.k(new SizeElement(f2, f3, f2, f3, true));
    }

    public static final InterfaceC3170bi1 n(InterfaceC3170bi1 interfaceC3170bi1, float f2, float f3, float f4, float f5) {
        return interfaceC3170bi1.k(new SizeElement(f2, f3, f4, f5, true));
    }

    public static /* synthetic */ InterfaceC3170bi1 o(InterfaceC3170bi1 interfaceC3170bi1, float f2, float f3, float f4, int i2) {
        if ((i2 & 2) != 0) {
            f3 = Float.NaN;
        }
        return n(interfaceC3170bi1, f2, f3, f4, Float.NaN);
    }

    public static final InterfaceC3170bi1 p(InterfaceC3170bi1 interfaceC3170bi1, float f2) {
        return interfaceC3170bi1.k(new SizeElement(f2, 0.0f, f2, 0.0f, 10));
    }

    public static InterfaceC3170bi1 q(InterfaceC3170bi1 interfaceC3170bi1, float f2) {
        return interfaceC3170bi1.k(new SizeElement(Float.NaN, 0.0f, f2, 0.0f, 10));
    }

    public static InterfaceC3170bi1 r(InterfaceC3170bi1 interfaceC3170bi1) {
        WrapContentElement wrapContentElement;
        C1309Mp c1309Mp = C8289uq0.Y;
        if (AbstractC2894ag3.b(c1309Mp, c1309Mp)) {
            wrapContentElement = f;
        } else {
            wrapContentElement = AbstractC2894ag3.b(c1309Mp, C8289uq0.X) ? g : new WrapContentElement(1, false, new C7987ti(c1309Mp, 1), c1309Mp);
        }
        return interfaceC3170bi1.k(wrapContentElement);
    }

    public static InterfaceC3170bi1 s(InterfaceC3170bi1 interfaceC3170bi1, C1413Np c1413Np) {
        WrapContentElement wrapContentElement;
        if (c1413Np.equals(C8289uq0.S)) {
            wrapContentElement = h;
        } else {
            wrapContentElement = c1413Np.equals(C8289uq0.O) ? i : new WrapContentElement(3, false, new C9009xX1(c1413Np, 16), c1413Np);
        }
        return interfaceC3170bi1.k(wrapContentElement);
    }

    public static InterfaceC3170bi1 t(InterfaceC3170bi1 interfaceC3170bi1) {
        WrapContentElement wrapContentElement;
        C1206Lp c1206Lp = C8289uq0.b0;
        if (AbstractC2894ag3.b(c1206Lp, c1206Lp)) {
            wrapContentElement = d;
        } else {
            wrapContentElement = AbstractC2894ag3.b(c1206Lp, C8289uq0.a0) ? e : new WrapContentElement(2, false, new C7719si(c1206Lp), c1206Lp);
        }
        return interfaceC3170bi1.k(wrapContentElement);
    }
}
