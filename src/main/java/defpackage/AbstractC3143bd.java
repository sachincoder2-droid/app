package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: bd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3143bd {
    public static final C0149Bk2 a = Ea3.f(0.0f, 0.0f, null, 7);

    static {
        Map map = AbstractC8430vM2.a;
        new K10(0.1f);
        AbstractC4986iW.a(0.5f, 0.5f);
        R73.a(0.5f, 0.5f);
    }

    public static final InterfaceC2232Vl2 a(float f, T30 t30, String str, C7639sQ c7639sQ, int i, int i2) {
        if ((i2 & 4) != 0) {
            str = "DpAnimation";
        }
        return c(new K10(f), VJ2.c, t30, null, str, null, c7639sQ, ((i << 3) & 896) | ((i << 6) & 57344), 8);
    }

    public static final InterfaceC2232Vl2 b(float f, RF2 rf2, String str, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i, int i2) {
        InterfaceC9302yd interfaceC9302yd;
        int i3 = i2 & 2;
        C0149Bk2 c0149Bk2 = a;
        InterfaceC9302yd interfaceC9302yd2 = i3 != 0 ? c0149Bk2 : rf2;
        String str2 = (i2 & 8) != 0 ? "FloatAnimation" : str;
        InterfaceC0139Bi0 interfaceC0139Bi1 = (i2 & 16) != 0 ? null : interfaceC0139Bi0;
        if (interfaceC9302yd2 == c0149Bk2) {
            c7639sQ.b0(1125598679);
            boolean zD = c7639sQ.d(0.01f);
            Object objQ = c7639sQ.Q();
            if (zD || objQ == C6300nQ.a) {
                objQ = Ea3.f(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            interfaceC9302yd = (C0149Bk2) objQ;
        } else {
            c7639sQ.b0(1125708605);
            c7639sQ.r(false);
            interfaceC9302yd = interfaceC9302yd2;
        }
        return c(Float.valueOf(f), VJ2.a, interfaceC9302yd, Float.valueOf(0.01f), str2, interfaceC0139Bi1, c7639sQ, (i << 3) & 57344, 0);
    }

    public static final InterfaceC2232Vl2 c(Object obj, UF2 uf2, InterfaceC9302yd interfaceC9302yd, Float f, String str, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i, int i2) {
        Object obj2 = C6300nQ.a;
        if ((i2 & 8) != 0) {
            f = null;
        }
        Object objQ = c7639sQ.Q();
        if (objQ == obj2) {
            objQ = T03.h(null, H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == obj2) {
            objQ2 = new C2505Yc(obj, uf2, f);
            c7639sQ.l0(objQ2);
        }
        C2505Yc c2505Yc = (C2505Yc) objQ2;
        InterfaceC6123mk1 interfaceC6123mk1O = T03.o(interfaceC0139Bi0, c7639sQ);
        if (f != null && (interfaceC9302yd instanceof C0149Bk2)) {
            C0149Bk2 c0149Bk2 = (C0149Bk2) interfaceC9302yd;
            if (!AbstractC2894ag3.b(c0149Bk2.c, f)) {
                interfaceC9302yd = new C0149Bk2(c0149Bk2.a, c0149Bk2.b, f);
            }
        }
        InterfaceC6123mk1 interfaceC6123mk1O2 = T03.o(interfaceC9302yd, c7639sQ);
        Object objQ3 = c7639sQ.Q();
        if (objQ3 == obj2) {
            objQ3 = Og3.a(-1, 0, 6);
            c7639sQ.l0(objQ3);
        }
        InterfaceC8659wD interfaceC8659wD = (InterfaceC8659wD) objQ3;
        boolean zI = ((((i & 14) ^ 6) > 4 && c7639sQ.i(obj)) || (6 & i) == 4) | c7639sQ.i(interfaceC8659wD);
        Object objQ4 = c7639sQ.Q();
        if (zI || objQ4 == obj2) {
            objQ4 = new D1(4, interfaceC8659wD, obj);
            c7639sQ.l0(objQ4);
        }
        A03.j((InterfaceC0035Ai0) objQ4, c7639sQ);
        boolean zI2 = c7639sQ.i(interfaceC8659wD) | c7639sQ.i(c2505Yc) | c7639sQ.g(interfaceC6123mk1O2) | c7639sQ.g(interfaceC6123mk1O);
        Object objQ5 = c7639sQ.Q();
        if (zI2 || objQ5 == obj2) {
            objQ5 = new C2875ad(interfaceC8659wD, c2505Yc, interfaceC6123mk1O2, interfaceC6123mk1O, null);
            c7639sQ.l0(objQ5);
        }
        A03.e(c7639sQ, (InterfaceC0555Fi0) objQ5, interfaceC8659wD);
        InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) interfaceC6123mk1.getValue();
        return interfaceC2232Vl2 == null ? c2505Yc.c : interfaceC2232Vl2;
    }
}
