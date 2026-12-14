package androidx.compose.foundation.layout;

import defpackage.C2175Ux1;
import defpackage.EnumC8144uI0;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC1967Sx1;
import defpackage.InterfaceC3170bi1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final C2175Ux1 a(float f, float f2) {
        return new C2175Ux1(f, f2, f, f2);
    }

    public static C2175Ux1 b(float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        return new C2175Ux1(f, f2, f, f2);
    }

    public static final C2175Ux1 c(float f, float f2, float f3, float f4) {
        return new C2175Ux1(f, f2, f3, f4);
    }

    public static C2175Ux1 d(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        if ((i & 4) != 0) {
            f3 = 0;
        }
        return new C2175Ux1(f, f2, f3, f4);
    }

    public static InterfaceC3170bi1 e(InterfaceC3170bi1 interfaceC3170bi1, float f) {
        return interfaceC3170bi1.k(new AspectRatioElement(f, false));
    }

    public static final float f(InterfaceC1967Sx1 interfaceC1967Sx1, EnumC8144uI0 enumC8144uI0) {
        return enumC8144uI0 == EnumC8144uI0.O ? interfaceC1967Sx1.b(enumC8144uI0) : interfaceC1967Sx1.a(enumC8144uI0);
    }

    public static final float g(InterfaceC1967Sx1 interfaceC1967Sx1, EnumC8144uI0 enumC8144uI0) {
        return enumC8144uI0 == EnumC8144uI0.O ? interfaceC1967Sx1.a(enumC8144uI0) : interfaceC1967Sx1.b(enumC8144uI0);
    }

    public static final InterfaceC3170bi1 h(InterfaceC3170bi1 interfaceC3170bi1) {
        return interfaceC3170bi1.k(new IntrinsicHeightElement());
    }

    public static final InterfaceC3170bi1 i(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return interfaceC3170bi1.k(new OffsetPxElement(interfaceC0139Bi0));
    }

    public static final InterfaceC3170bi1 j(InterfaceC3170bi1 interfaceC3170bi1, float f, float f2) {
        return interfaceC3170bi1.k(new OffsetElement(f, f2));
    }

    public static InterfaceC3170bi1 k(InterfaceC3170bi1 interfaceC3170bi1, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        return j(interfaceC3170bi1, f, f2);
    }

    public static final InterfaceC3170bi1 l(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC1967Sx1 interfaceC1967Sx1) {
        return interfaceC3170bi1.k(new PaddingValuesElement(interfaceC1967Sx1));
    }

    public static final InterfaceC3170bi1 m(InterfaceC3170bi1 interfaceC3170bi1, float f) {
        return interfaceC3170bi1.k(new PaddingElement(f, f, f, f));
    }

    public static final InterfaceC3170bi1 n(InterfaceC3170bi1 interfaceC3170bi1, float f, float f2) {
        return interfaceC3170bi1.k(new PaddingElement(f, f2, f, f2));
    }

    public static InterfaceC3170bi1 o(InterfaceC3170bi1 interfaceC3170bi1, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        return n(interfaceC3170bi1, f, f2);
    }

    public static final InterfaceC3170bi1 p(InterfaceC3170bi1 interfaceC3170bi1, float f, float f2, float f3, float f4) {
        return interfaceC3170bi1.k(new PaddingElement(f, f2, f3, f4));
    }

    public static InterfaceC3170bi1 q(InterfaceC3170bi1 interfaceC3170bi1, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        if ((i & 4) != 0) {
            f3 = 0;
        }
        if ((i & 8) != 0) {
            f4 = 0;
        }
        return p(interfaceC3170bi1, f, f2, f3, f4);
    }

    public static final InterfaceC3170bi1 r(InterfaceC3170bi1 interfaceC3170bi1) {
        return interfaceC3170bi1.k(new IntrinsicWidthElement());
    }
}
