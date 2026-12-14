package androidx.compose.animation;

import androidx.security.crypto.MasterKey;
import defpackage.A03;
import defpackage.AB1;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2904ai3;
import defpackage.AbstractC3172bi3;
import defpackage.AbstractC3545d70;
import defpackage.AbstractC6494o8;
import defpackage.AbstractC8430vM2;
import defpackage.B80;
import defpackage.BO1;
import defpackage.BQ;
import defpackage.C0149Bk2;
import defpackage.C1309Mp;
import defpackage.C1413Np;
import defpackage.C1777Rc;
import defpackage.C2080Tz2;
import defpackage.C2265Vu;
import defpackage.C2527Yh1;
import defpackage.C2742a70;
import defpackage.C3277c70;
import defpackage.C3568dC0;
import defpackage.C3673dc;
import defpackage.C4064f4;
import defpackage.C4616h70;
import defpackage.C4962iQ;
import defpackage.C5120j10;
import defpackage.C5665l3;
import defpackage.C6087md;
import defpackage.C6300nQ;
import defpackage.C6355nd;
import defpackage.C6891pd;
import defpackage.C7159qd;
import defpackage.C7195qk1;
import defpackage.C7426rd;
import defpackage.C7639sQ;
import defpackage.C7962td;
import defpackage.C8123uD;
import defpackage.C8289uq0;
import defpackage.C9126xy1;
import defpackage.Ea3;
import defpackage.H53;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC0555Fi0;
import defpackage.InterfaceC0659Gi0;
import defpackage.InterfaceC3170bi1;
import defpackage.InterfaceC5041ii;
import defpackage.InterfaceC5228jQ;
import defpackage.InterfaceC6123mk1;
import defpackage.JE2;
import defpackage.JN;
import defpackage.MP;
import defpackage.Mf3;
import defpackage.NK;
import defpackage.NM;
import defpackage.OE2;
import defpackage.PE2;
import defpackage.RE2;
import defpackage.T03;
import defpackage.UF2;
import defpackage.VJ2;
import defpackage.Ve3;
import defpackage.Z60;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:262:0x0577  */
    /* JADX WARN: Code duplicated, block: B:266:? A[RETURN, SYNTHETIC] */
    public static final void a(OE2 oe2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, C4616h70 c4616h70, B80 b80, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        JE2 je2;
        JE2 je3;
        JE2 je4;
        C8123uD c8123uD;
        JE2 je5;
        JE2 je6;
        JE2 je2A;
        boolean z;
        BO1 bo1V;
        c7639sQ.d0(-891967166);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(oe2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.g(c4616h70) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.g(b80) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? 131072 : 65536;
        }
        int i3 = i2 | 1572864;
        if ((12582912 & i) == 0) {
            i3 |= c7639sQ.i(jn) ? 8388608 : 4194304;
        }
        int i4 = i3;
        if ((i4 & 4793491) != 4793490 || !c7639sQ.F()) {
            C9126xy1 c9126xy1 = oe2.d;
            if (((Boolean) interfaceC0139Bi0.k(c9126xy1.getValue())).booleanValue() || ((Boolean) interfaceC0139Bi0.k(oe2.c())).booleanValue() || oe2.g() || oe2.d()) {
                c7639sQ.b0(1787977937);
                int i5 = i4 & 14;
                int i6 = i5 | 48;
                int i7 = i6 & 14;
                boolean z2 = ((i7 ^ 6) > 4 && c7639sQ.g(oe2)) || (i6 & 6) == 4;
                Object objQ = c7639sQ.Q();
                Object obj = C6300nQ.a;
                if (z2 || objQ == obj) {
                    objQ = oe2.c();
                    c7639sQ.l0(objQ);
                }
                if (oe2.g()) {
                    objQ = oe2.c();
                }
                c7639sQ.b0(-466616829);
                Z60 z60E = e(oe2, interfaceC0139Bi0, objQ, c7639sQ);
                c7639sQ.r(false);
                Object value = c9126xy1.getValue();
                c7639sQ.b0(-466616829);
                Z60 z60E2 = e(oe2, interfaceC0139Bi0, value, c7639sQ);
                c7639sQ.r(false);
                int i8 = i7 | 3072;
                int i9 = RE2.a;
                int i10 = (i8 & 14) ^ 6;
                boolean z3 = (i10 > 4 && c7639sQ.g(oe2)) || (i8 & 6) == 4;
                Object objQ2 = c7639sQ.Q();
                if (z3 || objQ2 == obj) {
                    objQ2 = new OE2(new C7195qk1(z60E), oe2, NK.h(new StringBuilder(), oe2.c, " > EnterExitTransition"));
                    c7639sQ.l0(objQ2);
                }
                OE2 oe3 = (OE2) objQ2;
                boolean zG = ((i10 > 4 && c7639sQ.g(oe2)) || (i8 & 6) == 4) | c7639sQ.g(oe3);
                Object objQ3 = c7639sQ.Q();
                if (zG || objQ3 == obj) {
                    objQ3 = new C2080Tz2(7, oe2, oe3);
                    c7639sQ.l0(objQ3);
                }
                A03.a(oe3, (InterfaceC0139Bi0) objQ3, c7639sQ);
                if (oe2.g()) {
                    oe3.k(z60E, z60E2);
                } else {
                    oe3.l(z60E2);
                    oe3.k.setValue(Boolean.FALSE);
                }
                InterfaceC6123mk1 interfaceC6123mk1O = T03.o(interfaceC0555Fi0, c7639sQ);
                Object objC = oe3.c();
                C9126xy1 c9126xy2 = oe3.d;
                Object objJ = interfaceC0555Fi0.j(objC, c9126xy2.getValue());
                boolean zG2 = c7639sQ.g(oe3) | c7639sQ.g(interfaceC6123mk1O);
                Object objQ4 = c7639sQ.Q();
                if (zG2 || objQ4 == obj) {
                    objQ4 = new C6891pd(oe3, interfaceC6123mk1O, null);
                    c7639sQ.l0(objQ4);
                }
                InterfaceC6123mk1 interfaceC6123mk1K = T03.k(c7639sQ, (InterfaceC0555Fi0) objQ4, objJ);
                Object objC2 = oe3.c();
                Z60 z60 = Z60.Q;
                if (objC2 == z60 && c9126xy2.getValue() == z60 && ((Boolean) interfaceC6123mk1K.getValue()).booleanValue()) {
                    c7639sQ.b0(1790256282);
                    c7639sQ.r(false);
                    z = false;
                } else {
                    c7639sQ.b0(1788869559);
                    boolean z4 = i5 == 4;
                    Object objQ5 = c7639sQ.Q();
                    if (z4 || objQ5 == obj) {
                        objQ5 = new C7962td();
                        c7639sQ.l0(objQ5);
                    }
                    C7962td c7962td = (C7962td) objQ5;
                    UF2 uf2 = AbstractC3545d70.a;
                    BQ bq = BQ.o0;
                    boolean zG3 = c7639sQ.g(oe3);
                    Object objQ6 = c7639sQ.Q();
                    H53 h53 = H53.Y;
                    if (zG3 || objQ6 == obj) {
                        objQ6 = T03.h(c4616h70, h53);
                        c7639sQ.l0(objQ6);
                    }
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ6;
                    Object objC3 = oe3.c();
                    Object value2 = c9126xy2.getValue();
                    Z60 z61 = Z60.P;
                    if (objC3 == value2 && oe3.c() == z61) {
                        if (oe3.g()) {
                            interfaceC6123mk1.setValue(c4616h70);
                        } else {
                            interfaceC6123mk1.setValue(C4616h70.b);
                        }
                    } else if (c9126xy2.getValue() == z61) {
                        interfaceC6123mk1.setValue(((C4616h70) interfaceC6123mk1.getValue()).a(c4616h70));
                    }
                    C4616h70 c4616h71 = (C4616h70) interfaceC6123mk1.getValue();
                    boolean zG4 = c7639sQ.g(oe3);
                    Object objQ7 = c7639sQ.Q();
                    if (zG4 || objQ7 == obj) {
                        objQ7 = T03.h(b80, h53);
                        c7639sQ.l0(objQ7);
                    }
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ7;
                    if (oe3.c() == c9126xy2.getValue() && oe3.c() == z61) {
                        if (oe3.g()) {
                            interfaceC6123mk2.setValue(b80);
                        } else {
                            interfaceC6123mk2.setValue(B80.b);
                        }
                    } else if (c9126xy2.getValue() != z61) {
                        interfaceC6123mk2.setValue(((B80) interfaceC6123mk2.getValue()).a(b80));
                    }
                    B80 b81 = (B80) interfaceC6123mk2.getValue();
                    PE2 pe2 = c4616h71.a;
                    boolean z5 = (pe2.b == null && b81.a.b == null) ? false : true;
                    boolean z6 = (pe2.c == null && b81.a.c == null) ? false : true;
                    if (z5) {
                        c7639sQ.b0(-821375963);
                        UF2 uf3 = VJ2.g;
                        Object objQ8 = c7639sQ.Q();
                        if (objQ8 == obj) {
                            objQ8 = "Built-in slide";
                            c7639sQ.l0("Built-in slide");
                        }
                        JE2 je2A2 = RE2.a(oe3, uf3, (String) objQ8, c7639sQ, 384, 0);
                        c7639sQ.r(false);
                        je2 = je2A2;
                    } else {
                        c7639sQ.b0(-821278096);
                        c7639sQ.r(false);
                        je2 = null;
                    }
                    if (z6) {
                        c7639sQ.b0(-821202177);
                        UF2 uf4 = VJ2.h;
                        Object objQ9 = c7639sQ.Q();
                        if (objQ9 == obj) {
                            objQ9 = "Built-in shrink/expand";
                            c7639sQ.l0("Built-in shrink/expand");
                        }
                        JE2 je2A3 = RE2.a(oe3, uf4, (String) objQ9, c7639sQ, 384, 0);
                        c7639sQ.r(false);
                        je3 = je2A3;
                    } else {
                        c7639sQ.b0(-821099041);
                        c7639sQ.r(false);
                        je3 = null;
                    }
                    if (z6) {
                        c7639sQ.b0(-821034002);
                        UF2 uf5 = VJ2.g;
                        Object objQ10 = c7639sQ.Q();
                        if (objQ10 == obj) {
                            objQ10 = "Built-in InterruptionHandlingOffset";
                            c7639sQ.l0("Built-in InterruptionHandlingOffset");
                        }
                        JE2 je2A4 = RE2.a(oe3, uf5, (String) objQ10, c7639sQ, 384, 0);
                        c7639sQ.r(false);
                        je4 = je2A4;
                    } else {
                        c7639sQ.b0(-820883777);
                        c7639sQ.r(false);
                        je4 = null;
                    }
                    PE2 pe3 = c4616h71.a;
                    C8123uD c8123uD2 = pe3.c;
                    boolean z7 = ((c8123uD2 == null || c8123uD2.d) && ((c8123uD = b81.a.c) == null || c8123uD.d) && z6) ? false : true;
                    boolean z8 = (pe3.a == null && b81.a.a == null) ? false : true;
                    boolean z9 = (pe3.d == null && b81.a.d == null) ? false : true;
                    if (z8) {
                        c7639sQ.b0(-675389204);
                        UF2 uf6 = VJ2.a;
                        Object objQ11 = c7639sQ.Q();
                        if (objQ11 == obj) {
                            objQ11 = "Built-in alpha";
                            c7639sQ.l0("Built-in alpha");
                        }
                        JE2 je2A5 = RE2.a(oe3, uf6, (String) objQ11, c7639sQ, 384, 0);
                        c7639sQ.r(false);
                        je5 = je2A5;
                    } else {
                        c7639sQ.b0(-675252433);
                        c7639sQ.r(false);
                        je5 = null;
                    }
                    if (z9) {
                        c7639sQ.b0(-675193780);
                        UF2 uf7 = VJ2.a;
                        Object objQ12 = c7639sQ.Q();
                        if (objQ12 == obj) {
                            objQ12 = "Built-in scale";
                            c7639sQ.l0("Built-in scale");
                        }
                        JE2 je2A6 = RE2.a(oe3, uf7, (String) objQ12, c7639sQ, 384, 0);
                        c7639sQ.r(false);
                        je6 = je2A6;
                    } else {
                        c7639sQ.b0(-675057009);
                        c7639sQ.r(false);
                        je6 = null;
                    }
                    if (z9) {
                        c7639sQ.b0(-674987940);
                        je2A = RE2.a(oe3, AbstractC3545d70.a, "TransformOriginInterruptionHandling", c7639sQ, 384, 0);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-674835793);
                        c7639sQ.r(false);
                        je2A = null;
                    }
                    boolean zI = c7639sQ.i(je5) | c7639sQ.g(c4616h71) | c7639sQ.g(b81) | c7639sQ.i(je6) | c7639sQ.g(oe3) | c7639sQ.i(je2A);
                    Object objQ13 = c7639sQ.Q();
                    if (zI || objQ13 == obj) {
                        objQ13 = new C2742a70(je5, je6, oe3, c4616h71, b81, je2A);
                        c7639sQ.l0(objQ13);
                    }
                    C2742a70 c2742a70 = (C2742a70) objQ13;
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    boolean zH = c7639sQ.h(z7) | c7639sQ.g(bq);
                    Object objQ14 = c7639sQ.Q();
                    if (zH || objQ14 == obj) {
                        objQ14 = new C3277c70(0, bq, z7);
                        c7639sQ.l0(objQ14);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1K = androidx.compose.ui.graphics.a.a(c2527Yh1, (InterfaceC0139Bi0) objQ14).k(new EnterExitTransitionElement(oe3, je3, je4, je2, c4616h71, b81, bq, c2742a70));
                    c7639sQ.b0(1581766416);
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1K2 = interfaceC3170bi1.k(interfaceC3170bi1K.k(c2527Yh1));
                    Object objQ15 = c7639sQ.Q();
                    if (objQ15 == obj) {
                        objQ15 = new C6087md(c7962td);
                        c7639sQ.l0(objQ15);
                    }
                    C6087md c6087md = (C6087md) objQ15;
                    int i11 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K2);
                    InterfaceC5228jQ.g.getClass();
                    InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(interfaceC0035Ai0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c6087md);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i11))) {
                        AbstractC6494o8.n(i11, c7639sQ, i11, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    jn.i(c7962td, c7639sQ, Integer.valueOf((i4 >> 18) & 112));
                    c7639sQ.r(true);
                    z = false;
                    c7639sQ.r(false);
                }
                c7639sQ.r(z);
            } else {
                c7639sQ.b0(1790262234);
                c7639sQ.r(false);
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C6355nd(oe2, interfaceC0139Bi0, interfaceC3170bi1, c4616h70, b80, interfaceC0555Fi0, jn, i);
            }
        }
        c7639sQ.V();
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6355nd(oe2, interfaceC0139Bi0, interfaceC3170bi1, c4616h70, b80, interfaceC0555Fi0, jn, i);
        }
    }

    public static final void b(NM nm, boolean z, InterfaceC3170bi1 interfaceC3170bi1, C4616h70 c4616h70, B80 b80, String str, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        C1413Np c1413Np;
        InterfaceC3170bi1 interfaceC3170bi2;
        C4616h70 c4616h71;
        B80 b81;
        String str2;
        c7639sQ.d0(1766503102);
        if ((i & 48) == 0) {
            i2 = i | (c7639sQ.h(z) ? 32 : 16);
        } else {
            i2 = i;
        }
        int i3 = i2 | 224640;
        if ((i & 1572864) == 0) {
            i3 |= c7639sQ.i(jn) ? 1048576 : 524288;
        }
        if ((599185 & i3) == 599184 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
            c4616h71 = c4616h70;
            b81 = b80;
            str2 = str;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C4616h70 c4616h70A = AbstractC3545d70.a(null, 3);
            Map map = AbstractC8430vM2.a;
            C0149Bk2 c0149Bk2F = Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1);
            C1309Mp c1309Mp = C8289uq0.Z;
            C5120j10 c5120j10 = C5120j10.f0;
            if (AbstractC2894ag3.b(c1309Mp, C8289uq0.X)) {
                c1413Np = C8289uq0.P;
            } else {
                c1413Np = AbstractC2894ag3.b(c1309Mp, c1309Mp) ? C8289uq0.V : C8289uq0.S;
            }
            C4616h70 c4616h70A2 = c4616h70A.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np, new C2265Vu(2, c5120j10), c0149Bk2F, true), null, false, null, 59)));
            B80 b80A = AbstractC3545d70.b(null, 3).a(AbstractC3545d70.d(null, 15));
            int i4 = i3 >> 3;
            d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i4 & 14) | ((i3 >> 12) & 112), 0), C3673dc.W, c2527Yh1, c4616h70A2, b80A, jn, c7639sQ, (i3 & 57344) | (i3 & 896) | 48 | (i3 & 7168) | (i4 & 458752));
            interfaceC3170bi2 = c2527Yh1;
            c4616h71 = c4616h70A2;
            b81 = b80A;
            str2 = "AnimatedVisibility";
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7426rd(nm, z, interfaceC3170bi2, c4616h71, b81, str2, jn, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:66:0x0135  */
    /* JADX WARN: Code duplicated, block: B:70:0x0172  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void c(boolean z, InterfaceC3170bi1 interfaceC3170bi1, C4616h70 c4616h70, B80 b80, String str, JN jn, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        int i4;
        C4616h70 c4616h71;
        int i5;
        int i6;
        B80 b81;
        int i7;
        int i8;
        InterfaceC3170bi1 interfaceC3170bi3;
        C1413Np c1413Np;
        C1413Np c1413Np2;
        C4616h70 c4616h70A;
        B80 b80A;
        InterfaceC3170bi1 interfaceC3170bi4;
        B80 b82;
        C4616h70 c4616h72;
        String str2;
        BO1 bo1V;
        int i9;
        c7639sQ.d0(2088733774);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                interfaceC3170bi2 = interfaceC3170bi1;
                i3 |= c7639sQ.g(interfaceC3170bi2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    c4616h71 = c4616h70;
                    if (c7639sQ.g(c4616h71)) {
                        i5 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        b81 = b80;
                        if (c7639sQ.g(b81)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i3 | 24576;
                    if ((196608 & i) != 0) {
                        if (c7639sQ.i(jn)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i8 |= i9;
                    }
                    if ((74899 & i8) == 74898 || !c7639sQ.F()) {
                        if (i10 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        c1413Np = C8289uq0.W;
                        if (i4 != 0) {
                            C4616h70 c4616h70A2 = AbstractC3545d70.a(null, 3);
                            Map map = AbstractC8430vM2.a;
                            c1413Np2 = c1413Np;
                            c4616h70A = c4616h70A2.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                        } else {
                            c1413Np2 = c1413Np;
                            c4616h70A = c4616h71;
                        }
                        if (i6 != 0) {
                            UF2 uf2 = AbstractC3545d70.a;
                            Map map2 = AbstractC8430vM2.a;
                            b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                        } else {
                            b80A = b81;
                        }
                        int i11 = i8 << 3;
                        d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i11 & 57344) | (i11 & 896) | 48 | (i11 & 7168) | (i8 & 458752));
                        interfaceC3170bi4 = interfaceC3170bi3;
                        b82 = b80A;
                        c4616h72 = c4616h70A;
                        str2 = "AnimatedVisibility";
                    } else {
                        c7639sQ.V();
                        interfaceC3170bi4 = interfaceC3170bi2;
                        c4616h72 = c4616h71;
                        b82 = b81;
                        str2 = str;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C7159qd(z, interfaceC3170bi4, c4616h72, b82, str2, jn, i, i2);
                    }
                }
                i3 |= 3072;
                b81 = b80;
                i8 = i3 | 24576;
                if ((196608 & i) != 0) {
                    if (c7639sQ.i(jn)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i8 |= i9;
                }
                if ((74899 & i8) == 74898) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    c1413Np = C8289uq0.W;
                    if (i4 != 0) {
                        C4616h70 c4616h70A3 = AbstractC3545d70.a(null, 3);
                        Map map3 = AbstractC8430vM2.a;
                        c1413Np2 = c1413Np;
                        c4616h70A = c4616h70A3.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                    } else {
                        c1413Np2 = c1413Np;
                        c4616h70A = c4616h71;
                    }
                    if (i6 != 0) {
                        UF2 uf3 = AbstractC3545d70.a;
                        Map map4 = AbstractC8430vM2.a;
                        b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                    } else {
                        b80A = b81;
                    }
                    int i12 = i8 << 3;
                    d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i12 & 57344) | (i12 & 896) | 48 | (i12 & 7168) | (i8 & 458752));
                    interfaceC3170bi4 = interfaceC3170bi3;
                    b82 = b80A;
                    c4616h72 = c4616h70A;
                    str2 = "AnimatedVisibility";
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    c1413Np = C8289uq0.W;
                    if (i4 != 0) {
                        C4616h70 c4616h70A4 = AbstractC3545d70.a(null, 3);
                        Map map5 = AbstractC8430vM2.a;
                        c1413Np2 = c1413Np;
                        c4616h70A = c4616h70A4.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                    } else {
                        c1413Np2 = c1413Np;
                        c4616h70A = c4616h71;
                    }
                    if (i6 != 0) {
                        UF2 uf4 = AbstractC3545d70.a;
                        Map map6 = AbstractC8430vM2.a;
                        b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                    } else {
                        b80A = b81;
                    }
                    int i13 = i8 << 3;
                    d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i13 & 57344) | (i13 & 896) | 48 | (i13 & 7168) | (i8 & 458752));
                    interfaceC3170bi4 = interfaceC3170bi3;
                    b82 = b80A;
                    c4616h72 = c4616h70A;
                    str2 = "AnimatedVisibility";
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7159qd(z, interfaceC3170bi4, c4616h72, b82, str2, jn, i, i2);
                }
            }
            i3 |= 384;
            c4616h71 = c4616h70;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    b81 = b80;
                    if (c7639sQ.g(b81)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i3 | 24576;
                if ((196608 & i) != 0) {
                    if (c7639sQ.i(jn)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i8 |= i9;
                }
                if ((74899 & i8) == 74898) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    c1413Np = C8289uq0.W;
                    if (i4 != 0) {
                        C4616h70 c4616h70A5 = AbstractC3545d70.a(null, 3);
                        Map map7 = AbstractC8430vM2.a;
                        c1413Np2 = c1413Np;
                        c4616h70A = c4616h70A5.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                    } else {
                        c1413Np2 = c1413Np;
                        c4616h70A = c4616h71;
                    }
                    if (i6 != 0) {
                        UF2 uf5 = AbstractC3545d70.a;
                        Map map8 = AbstractC8430vM2.a;
                        b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                    } else {
                        b80A = b81;
                    }
                    int i14 = i8 << 3;
                    d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i14 & 57344) | (i14 & 896) | 48 | (i14 & 7168) | (i8 & 458752));
                    interfaceC3170bi4 = interfaceC3170bi3;
                    b82 = b80A;
                    c4616h72 = c4616h70A;
                    str2 = "AnimatedVisibility";
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    c1413Np = C8289uq0.W;
                    if (i4 != 0) {
                        C4616h70 c4616h70A6 = AbstractC3545d70.a(null, 3);
                        Map map9 = AbstractC8430vM2.a;
                        c1413Np2 = c1413Np;
                        c4616h70A = c4616h70A6.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                    } else {
                        c1413Np2 = c1413Np;
                        c4616h70A = c4616h71;
                    }
                    if (i6 != 0) {
                        UF2 uf6 = AbstractC3545d70.a;
                        Map map10 = AbstractC8430vM2.a;
                        b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                    } else {
                        b80A = b81;
                    }
                    int i15 = i8 << 3;
                    d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i15 & 57344) | (i15 & 896) | 48 | (i15 & 7168) | (i8 & 458752));
                    interfaceC3170bi4 = interfaceC3170bi3;
                    b82 = b80A;
                    c4616h72 = c4616h70A;
                    str2 = "AnimatedVisibility";
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7159qd(z, interfaceC3170bi4, c4616h72, b82, str2, jn, i, i2);
                }
            }
            i3 |= 3072;
            b81 = b80;
            i8 = i3 | 24576;
            if ((196608 & i) != 0) {
                if (c7639sQ.i(jn)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i8 |= i9;
            }
            if ((74899 & i8) == 74898) {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                c1413Np = C8289uq0.W;
                if (i4 != 0) {
                    C4616h70 c4616h70A7 = AbstractC3545d70.a(null, 3);
                    Map map11 = AbstractC8430vM2.a;
                    c1413Np2 = c1413Np;
                    c4616h70A = c4616h70A7.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                } else {
                    c1413Np2 = c1413Np;
                    c4616h70A = c4616h71;
                }
                if (i6 != 0) {
                    UF2 uf7 = AbstractC3545d70.a;
                    Map map12 = AbstractC8430vM2.a;
                    b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                } else {
                    b80A = b81;
                }
                int i16 = i8 << 3;
                d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i16 & 57344) | (i16 & 896) | 48 | (i16 & 7168) | (i8 & 458752));
                interfaceC3170bi4 = interfaceC3170bi3;
                b82 = b80A;
                c4616h72 = c4616h70A;
                str2 = "AnimatedVisibility";
            } else {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                c1413Np = C8289uq0.W;
                if (i4 != 0) {
                    C4616h70 c4616h70A8 = AbstractC3545d70.a(null, 3);
                    Map map13 = AbstractC8430vM2.a;
                    c1413Np2 = c1413Np;
                    c4616h70A = c4616h70A8.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                } else {
                    c1413Np2 = c1413Np;
                    c4616h70A = c4616h71;
                }
                if (i6 != 0) {
                    UF2 uf8 = AbstractC3545d70.a;
                    Map map14 = AbstractC8430vM2.a;
                    b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                } else {
                    b80A = b81;
                }
                int i17 = i8 << 3;
                d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i17 & 57344) | (i17 & 896) | 48 | (i17 & 7168) | (i8 & 458752));
                interfaceC3170bi4 = interfaceC3170bi3;
                b82 = b80A;
                c4616h72 = c4616h70A;
                str2 = "AnimatedVisibility";
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(z, interfaceC3170bi4, c4616h72, b82, str2, jn, i, i2);
            }
        }
        i3 |= 48;
        interfaceC3170bi2 = interfaceC3170bi1;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                c4616h71 = c4616h70;
                if (c7639sQ.g(c4616h71)) {
                    i5 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    b81 = b80;
                    if (c7639sQ.g(b81)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i3 | 24576;
                if ((196608 & i) != 0) {
                    if (c7639sQ.i(jn)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i8 |= i9;
                }
                if ((74899 & i8) == 74898) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    c1413Np = C8289uq0.W;
                    if (i4 != 0) {
                        C4616h70 c4616h70A9 = AbstractC3545d70.a(null, 3);
                        Map map15 = AbstractC8430vM2.a;
                        c1413Np2 = c1413Np;
                        c4616h70A = c4616h70A9.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                    } else {
                        c1413Np2 = c1413Np;
                        c4616h70A = c4616h71;
                    }
                    if (i6 != 0) {
                        UF2 uf9 = AbstractC3545d70.a;
                        Map map16 = AbstractC8430vM2.a;
                        b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                    } else {
                        b80A = b81;
                    }
                    int i18 = i8 << 3;
                    d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i8 & 458752));
                    interfaceC3170bi4 = interfaceC3170bi3;
                    b82 = b80A;
                    c4616h72 = c4616h70A;
                    str2 = "AnimatedVisibility";
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    c1413Np = C8289uq0.W;
                    if (i4 != 0) {
                        C4616h70 c4616h70A10 = AbstractC3545d70.a(null, 3);
                        Map map17 = AbstractC8430vM2.a;
                        c1413Np2 = c1413Np;
                        c4616h70A = c4616h70A10.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                    } else {
                        c1413Np2 = c1413Np;
                        c4616h70A = c4616h71;
                    }
                    if (i6 != 0) {
                        UF2 uf10 = AbstractC3545d70.a;
                        Map map18 = AbstractC8430vM2.a;
                        b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                    } else {
                        b80A = b81;
                    }
                    int i19 = i8 << 3;
                    d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i19 & 57344) | (i19 & 896) | 48 | (i19 & 7168) | (i8 & 458752));
                    interfaceC3170bi4 = interfaceC3170bi3;
                    b82 = b80A;
                    c4616h72 = c4616h70A;
                    str2 = "AnimatedVisibility";
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7159qd(z, interfaceC3170bi4, c4616h72, b82, str2, jn, i, i2);
                }
            }
            i3 |= 3072;
            b81 = b80;
            i8 = i3 | 24576;
            if ((196608 & i) != 0) {
                if (c7639sQ.i(jn)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i8 |= i9;
            }
            if ((74899 & i8) == 74898) {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                c1413Np = C8289uq0.W;
                if (i4 != 0) {
                    C4616h70 c4616h70A11 = AbstractC3545d70.a(null, 3);
                    Map map19 = AbstractC8430vM2.a;
                    c1413Np2 = c1413Np;
                    c4616h70A = c4616h70A11.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                } else {
                    c1413Np2 = c1413Np;
                    c4616h70A = c4616h71;
                }
                if (i6 != 0) {
                    UF2 uf11 = AbstractC3545d70.a;
                    Map map110 = AbstractC8430vM2.a;
                    b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                } else {
                    b80A = b81;
                }
                int i110 = i8 << 3;
                d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i110 & 57344) | (i110 & 896) | 48 | (i110 & 7168) | (i8 & 458752));
                interfaceC3170bi4 = interfaceC3170bi3;
                b82 = b80A;
                c4616h72 = c4616h70A;
                str2 = "AnimatedVisibility";
            } else {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                c1413Np = C8289uq0.W;
                if (i4 != 0) {
                    C4616h70 c4616h70A12 = AbstractC3545d70.a(null, 3);
                    Map map111 = AbstractC8430vM2.a;
                    c1413Np2 = c1413Np;
                    c4616h70A = c4616h70A12.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                } else {
                    c1413Np2 = c1413Np;
                    c4616h70A = c4616h71;
                }
                if (i6 != 0) {
                    UF2 uf12 = AbstractC3545d70.a;
                    Map map112 = AbstractC8430vM2.a;
                    b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                } else {
                    b80A = b81;
                }
                int i111 = i8 << 3;
                d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i111 & 57344) | (i111 & 896) | 48 | (i111 & 7168) | (i8 & 458752));
                interfaceC3170bi4 = interfaceC3170bi3;
                b82 = b80A;
                c4616h72 = c4616h70A;
                str2 = "AnimatedVisibility";
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(z, interfaceC3170bi4, c4616h72, b82, str2, jn, i, i2);
            }
        }
        i3 |= 384;
        c4616h71 = c4616h70;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                b81 = b80;
                if (c7639sQ.g(b81)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i3 | 24576;
            if ((196608 & i) != 0) {
                if (c7639sQ.i(jn)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i8 |= i9;
            }
            if ((74899 & i8) == 74898) {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                c1413Np = C8289uq0.W;
                if (i4 != 0) {
                    C4616h70 c4616h70A13 = AbstractC3545d70.a(null, 3);
                    Map map113 = AbstractC8430vM2.a;
                    c1413Np2 = c1413Np;
                    c4616h70A = c4616h70A13.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                } else {
                    c1413Np2 = c1413Np;
                    c4616h70A = c4616h71;
                }
                if (i6 != 0) {
                    UF2 uf13 = AbstractC3545d70.a;
                    Map map114 = AbstractC8430vM2.a;
                    b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                } else {
                    b80A = b81;
                }
                int i112 = i8 << 3;
                d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i112 & 57344) | (i112 & 896) | 48 | (i112 & 7168) | (i8 & 458752));
                interfaceC3170bi4 = interfaceC3170bi3;
                b82 = b80A;
                c4616h72 = c4616h70A;
                str2 = "AnimatedVisibility";
            } else {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                c1413Np = C8289uq0.W;
                if (i4 != 0) {
                    C4616h70 c4616h70A14 = AbstractC3545d70.a(null, 3);
                    Map map115 = AbstractC8430vM2.a;
                    c1413Np2 = c1413Np;
                    c4616h70A = c4616h70A14.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
                } else {
                    c1413Np2 = c1413Np;
                    c4616h70A = c4616h71;
                }
                if (i6 != 0) {
                    UF2 uf14 = AbstractC3545d70.a;
                    Map map116 = AbstractC8430vM2.a;
                    b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
                } else {
                    b80A = b81;
                }
                int i113 = i8 << 3;
                d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i113 & 57344) | (i113 & 896) | 48 | (i113 & 7168) | (i8 & 458752));
                interfaceC3170bi4 = interfaceC3170bi3;
                b82 = b80A;
                c4616h72 = c4616h70A;
                str2 = "AnimatedVisibility";
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(z, interfaceC3170bi4, c4616h72, b82, str2, jn, i, i2);
            }
        }
        i3 |= 3072;
        b81 = b80;
        i8 = i3 | 24576;
        if ((196608 & i) != 0) {
            if (c7639sQ.i(jn)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i8 |= i9;
        }
        if ((74899 & i8) == 74898) {
            if (i10 != 0) {
                interfaceC3170bi3 = C2527Yh1.b;
            } else {
                interfaceC3170bi3 = interfaceC3170bi2;
            }
            c1413Np = C8289uq0.W;
            if (i4 != 0) {
                C4616h70 c4616h70A15 = AbstractC3545d70.a(null, 3);
                Map map117 = AbstractC8430vM2.a;
                c1413Np2 = c1413Np;
                c4616h70A = c4616h70A15.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
            } else {
                c1413Np2 = c1413Np;
                c4616h70A = c4616h71;
            }
            if (i6 != 0) {
                UF2 uf15 = AbstractC3545d70.a;
                Map map118 = AbstractC8430vM2.a;
                b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
            } else {
                b80A = b81;
            }
            int i114 = i8 << 3;
            d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i114 & 57344) | (i114 & 896) | 48 | (i114 & 7168) | (i8 & 458752));
            interfaceC3170bi4 = interfaceC3170bi3;
            b82 = b80A;
            c4616h72 = c4616h70A;
            str2 = "AnimatedVisibility";
        } else {
            if (i10 != 0) {
                interfaceC3170bi3 = C2527Yh1.b;
            } else {
                interfaceC3170bi3 = interfaceC3170bi2;
            }
            c1413Np = C8289uq0.W;
            if (i4 != 0) {
                C4616h70 c4616h70A16 = AbstractC3545d70.a(null, 3);
                Map map119 = AbstractC8430vM2.a;
                c1413Np2 = c1413Np;
                c4616h70A = c4616h70A16.a(new C4616h70(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.e0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)));
            } else {
                c1413Np2 = c1413Np;
                c4616h70A = c4616h71;
            }
            if (i6 != 0) {
                UF2 uf16 = AbstractC3545d70.a;
                Map map1110 = AbstractC8430vM2.a;
                b80A = new B80(new PE2(null, null, new C8123uD(c1413Np2, C5120j10.g0, Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1), true), null, false, null, 59)).a(AbstractC3545d70.b(null, 3));
            } else {
                b80A = b81;
            }
            int i115 = i8 << 3;
            d(RE2.c(Boolean.valueOf(z), "AnimatedVisibility", c7639sQ, (i8 & 14) | ((i8 >> 9) & 112), 0), C3673dc.V, interfaceC3170bi3, c4616h70A, b80A, jn, c7639sQ, (i115 & 57344) | (i115 & 896) | 48 | (i115 & 7168) | (i8 & 458752));
            interfaceC3170bi4 = interfaceC3170bi3;
            b82 = b80A;
            c4616h72 = c4616h70A;
            str2 = "AnimatedVisibility";
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7159qd(z, interfaceC3170bi4, c4616h72, b82, str2, jn, i, i2);
        }
    }

    public static final void d(OE2 oe2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, C4616h70 c4616h70, B80 b80, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(429978603);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(oe2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.g(c4616h70) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.g(b80) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= c7639sQ.i(jn) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int i3 = i2 & 112;
            int i4 = i2 & 14;
            boolean z = (i3 == 32) | (i4 == 4);
            Object objQ = c7639sQ.Q();
            if (z || objQ == C6300nQ.a) {
                objQ = new C4064f4(2, interfaceC0139Bi0, oe2);
                c7639sQ.l0(objQ);
            }
            a(oe2, interfaceC0139Bi0, androidx.compose.ui.layout.a.b(interfaceC3170bi1, (InterfaceC0659Gi0) objQ), c4616h70, b80, C1777Rc.Y, jn, c7639sQ, i4 | 196608 | i3 | (i2 & 7168) | (57344 & i2) | ((i2 << 6) & 29360128));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5665l3(oe2, interfaceC0139Bi0, interfaceC3170bi1, c4616h70, b80, jn, i);
        }
    }

    public static final Z60 e(OE2 oe2, InterfaceC0139Bi0 interfaceC0139Bi0, Object obj, C7639sQ c7639sQ) {
        c7639sQ.Z(-902048200, oe2);
        boolean zG = oe2.g();
        Z60 z60 = Z60.O;
        Z60 z61 = Z60.Q;
        Z60 z62 = Z60.P;
        if (zG) {
            c7639sQ.b0(2101296683);
            c7639sQ.r(false);
            if (((Boolean) interfaceC0139Bi0.k(obj)).booleanValue()) {
                z60 = z62;
            } else if (((Boolean) interfaceC0139Bi0.k(oe2.c())).booleanValue()) {
                z60 = z61;
            }
        } else {
            c7639sQ.b0(2101530516);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            if (((Boolean) interfaceC0139Bi0.k(oe2.c())).booleanValue()) {
                interfaceC6123mk1.setValue(Boolean.TRUE);
            }
            if (((Boolean) interfaceC0139Bi0.k(obj)).booleanValue()) {
                z60 = z62;
            } else if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                z60 = z61;
            }
            c7639sQ.r(false);
        }
        c7639sQ.r(false);
        return z60;
    }
}
