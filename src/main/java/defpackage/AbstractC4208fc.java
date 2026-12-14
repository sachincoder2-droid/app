package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.layout.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.util.UUID;

/* JADX INFO: renamed from: fc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4208fc {
    public static final EQ a = AbstractC4242fi3.d(C7792t.j0);

    /* JADX WARN: Code duplicated, block: B:101:0x0230  */
    /* JADX WARN: Code duplicated, block: B:102:0x0234  */
    /* JADX WARN: Code duplicated, block: B:105:0x0247  */
    /* JADX WARN: Code duplicated, block: B:107:0x0255  */
    /* JADX WARN: Code duplicated, block: B:111:0x0268  */
    /* JADX WARN: Code duplicated, block: B:113:0x027b  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
    /* JADX WARN: Code duplicated, block: B:51:0x0115  */
    /* JADX WARN: Code duplicated, block: B:52:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:0x0120  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:62:0x013e  */
    /* JADX WARN: Code duplicated, block: B:66:0x015f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0161  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:71:0x016a  */
    /* JADX WARN: Code duplicated, block: B:74:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x017f  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:95:0x0205 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0207  */
    /* JADX WARN: Code duplicated, block: B:99:0x0229  */
    public static final void a(JJ1 jj1, InterfaceC0035Ai0 interfaceC0035Ai0, KJ1 kj1, JN jn, C7639sQ c7639sQ, int i, int i2) throws Throwable {
        int i3;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        int i4;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        View view;
        GY gy;
        String str;
        EnumC8144uI0 enumC8144uI0;
        C7104qQ c7104qQQ;
        InterfaceC6123mk1 interfaceC6123mk1O;
        boolean z;
        UUID uuid;
        Object objQ;
        C6536oI c6536oI;
        boolean z2;
        HJ1 hj1;
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        boolean zG;
        Object objQ2;
        Object obj;
        boolean z5;
        boolean z6;
        boolean zG2;
        Object objQ3;
        boolean z7;
        Object objQ4;
        boolean zI;
        Object objQ5;
        Throwable th;
        boolean zI2;
        Object objQ6;
        boolean zI3;
        Object objQ7;
        InterfaceC2611Zc1 interfaceC2611Zc1;
        int i7;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        InterfaceC0035Ai0 interfaceC0035Ai3;
        MP mp;
        BO1 bo1V;
        int i8;
        int i9;
        c7639sQ.d0(-830247068);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.g(jj1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                interfaceC0035Ai1 = interfaceC0035Ai0;
                i3 |= c7639sQ.i(interfaceC0035Ai1) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (c7639sQ.g(kj1)) {
                    i9 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                } else {
                    i9 = 128;
                }
                i3 |= i9;
            }
            if ((i & 3072) == 0) {
                if (c7639sQ.i(jn)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i3 |= i8;
            }
            i4 = i3;
            if ((i4 & 1171) == 1170 || !c7639sQ.F()) {
                if (i10 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                view = (View) c7639sQ.l(AndroidCompositionLocals_androidKt.f);
                gy = (GY) c7639sQ.l(CQ.f);
                str = (String) c7639sQ.l(a);
                enumC8144uI0 = (EnumC8144uI0) c7639sQ.l(CQ.l);
                c7104qQQ = AbstractC2904ai3.q(c7639sQ);
                interfaceC6123mk1O = T03.o(jn, c7639sQ);
                z = false;
                uuid = (UUID) AbstractC6374ng3.d(new Object[0], null, C7792t.k0, c7639sQ, 3072, 6);
                objQ = c7639sQ.Q();
                c6536oI = C6300nQ.a;
                if (objQ == c6536oI) {
                    z2 = true;
                    HJ1 hj2 = new HJ1(interfaceC0035Ai2, kj1, str, view, gy, jj1, uuid);
                    hj2.j(c7104qQQ, new JN(new S8(1, hj2, interfaceC6123mk1O), true, 1302892335));
                    c7639sQ.l0(hj2);
                    objQ = hj2;
                } else {
                    z2 = true;
                }
                hj1 = (HJ1) objQ;
                boolean zI4 = c7639sQ.i(hj1);
                i5 = i4 & 112;
                if (i5 == 32) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                boolean z8 = zI4 | z3;
                i6 = i4 & 896;
                if (i6 == 256) {
                    z4 = z2;
                } else {
                    z4 = false;
                }
                zG = z8 | z4 | c7639sQ.g(str) | c7639sQ.g(enumC8144uI0);
                objQ2 = c7639sQ.Q();
                if (zG) {
                    obj = c6536oI;
                } else {
                    obj = c6536oI;
                    if (objQ2 == obj) {
                    }
                    A03.a(hj1, (InterfaceC0139Bi0) objQ2, c7639sQ);
                    boolean zI5 = c7639sQ.i(hj1);
                    if (i5 == 32) {
                        z5 = z2;
                    } else {
                        z5 = false;
                    }
                    boolean z9 = z5 | zI5;
                    if (i6 == 256) {
                        z6 = z2;
                    } else {
                        z6 = false;
                    }
                    zG2 = z9 | z6 | c7639sQ.g(str) | c7639sQ.g(enumC8144uI0);
                    objQ3 = c7639sQ.Q();
                    if (zG2 || objQ3 == obj) {
                        objQ3 = new C2397Xb(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0, 0);
                        c7639sQ.l0(objQ3);
                    }
                    A03.j((InterfaceC0035Ai0) objQ3, c7639sQ);
                    boolean zI6 = c7639sQ.i(hj1);
                    if ((i4 & 14) == 4) {
                        z = z2;
                    }
                    z7 = zI6 | z;
                    objQ4 = c7639sQ.Q();
                    if (z7 || objQ4 == obj) {
                        objQ4 = new C1(8, hj1, jj1);
                        c7639sQ.l0(objQ4);
                    }
                    A03.a(jj1, (InterfaceC0139Bi0) objQ4, c7639sQ);
                    zI = c7639sQ.i(hj1);
                    objQ5 = c7639sQ.Q();
                    if (!zI || objQ5 == obj) {
                        th = null;
                        objQ5 = new C2605Zb(hj1, null);
                        c7639sQ.l0(objQ5);
                    } else {
                        th = null;
                    }
                    A03.e(c7639sQ, (InterfaceC0555Fi0) objQ5, hj1);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    zI2 = c7639sQ.i(hj1);
                    objQ6 = c7639sQ.Q();
                    if (zI2 || objQ6 == obj) {
                        objQ6 = new C2870ac(hj1, 0);
                        c7639sQ.l0(objQ6);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D = a.d(c2527Yh1, (InterfaceC0139Bi0) objQ6);
                    zI3 = c7639sQ.i(hj1) | c7639sQ.g(enumC8144uI0);
                    objQ7 = c7639sQ.Q();
                    if (zI3 || objQ7 == obj) {
                        objQ7 = new C3138bc(0, hj1, enumC8144uI0);
                        c7639sQ.l0(objQ7);
                    }
                    interfaceC2611Zc1 = (InterfaceC2611Zc1) objQ7;
                    i7 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    interfaceC0035Ai3 = C4962iQ.b;
                    if (c7639sQ.a instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw th;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(interfaceC0035Ai3);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ.r(z2);
                    interfaceC0035Ai1 = interfaceC0035Ai2;
                }
                objQ2 = new Q2(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0);
                c7639sQ.l0(objQ2);
                A03.a(hj1, (InterfaceC0139Bi0) objQ2, c7639sQ);
                boolean zI7 = c7639sQ.i(hj1);
                if (i5 == 32) {
                    z5 = z2;
                } else {
                    z5 = false;
                }
                boolean z10 = z5 | zI7;
                if (i6 == 256) {
                    z6 = z2;
                } else {
                    z6 = false;
                }
                zG2 = z10 | z6 | c7639sQ.g(str) | c7639sQ.g(enumC8144uI0);
                objQ3 = c7639sQ.Q();
                if (zG2) {
                    objQ3 = new C2397Xb(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0, 0);
                    c7639sQ.l0(objQ3);
                } else {
                    objQ3 = new C2397Xb(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0, 0);
                    c7639sQ.l0(objQ3);
                }
                A03.j((InterfaceC0035Ai0) objQ3, c7639sQ);
                boolean zI8 = c7639sQ.i(hj1);
                if ((i4 & 14) == 4) {
                    z = z2;
                }
                z7 = zI8 | z;
                objQ4 = c7639sQ.Q();
                if (z7) {
                    objQ4 = new C1(8, hj1, jj1);
                    c7639sQ.l0(objQ4);
                } else {
                    objQ4 = new C1(8, hj1, jj1);
                    c7639sQ.l0(objQ4);
                }
                A03.a(jj1, (InterfaceC0139Bi0) objQ4, c7639sQ);
                zI = c7639sQ.i(hj1);
                objQ5 = c7639sQ.Q();
                if (zI) {
                    th = null;
                    objQ5 = new C2605Zb(hj1, null);
                    c7639sQ.l0(objQ5);
                } else {
                    th = null;
                    objQ5 = new C2605Zb(hj1, null);
                    c7639sQ.l0(objQ5);
                }
                A03.e(c7639sQ, (InterfaceC0555Fi0) objQ5, hj1);
                C2527Yh1 c2527Yh2 = C2527Yh1.b;
                zI2 = c7639sQ.i(hj1);
                objQ6 = c7639sQ.Q();
                if (zI2) {
                    objQ6 = new C2870ac(hj1, 0);
                    c7639sQ.l0(objQ6);
                } else {
                    objQ6 = new C2870ac(hj1, 0);
                    c7639sQ.l0(objQ6);
                }
                InterfaceC3170bi1 interfaceC3170bi1D2 = a.d(c2527Yh2, (InterfaceC0139Bi0) objQ6);
                zI3 = c7639sQ.i(hj1) | c7639sQ.g(enumC8144uI0);
                objQ7 = c7639sQ.Q();
                if (zI3) {
                    objQ7 = new C3138bc(0, hj1, enumC8144uI0);
                    c7639sQ.l0(objQ7);
                } else {
                    objQ7 = new C3138bc(0, hj1, enumC8144uI0);
                    c7639sQ.l0(objQ7);
                }
                interfaceC2611Zc1 = (InterfaceC2611Zc1) objQ7;
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D2);
                InterfaceC5228jQ.g.getClass();
                interfaceC0035Ai3 = C4962iQ.b;
                if (c7639sQ.a instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai3);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                c7639sQ.r(z2);
                interfaceC0035Ai1 = interfaceC0035Ai2;
            } else {
                c7639sQ.V();
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3405cc(jj1, interfaceC0035Ai1, kj1, jn, i, i2);
            }
        }
        i3 |= 48;
        interfaceC0035Ai1 = interfaceC0035Ai0;
        if ((i & 384) == 0) {
            if (c7639sQ.g(kj1)) {
                i9 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            } else {
                i9 = 128;
            }
            i3 |= i9;
        }
        if ((i & 3072) == 0) {
            if (c7639sQ.i(jn)) {
                i8 = 2048;
            } else {
                i8 = 1024;
            }
            i3 |= i8;
        }
        i4 = i3;
        if ((i4 & 1171) == 1170) {
            if (i10 != 0) {
                interfaceC0035Ai2 = null;
            } else {
                interfaceC0035Ai2 = interfaceC0035Ai1;
            }
            view = (View) c7639sQ.l(AndroidCompositionLocals_androidKt.f);
            gy = (GY) c7639sQ.l(CQ.f);
            str = (String) c7639sQ.l(a);
            enumC8144uI0 = (EnumC8144uI0) c7639sQ.l(CQ.l);
            c7104qQQ = AbstractC2904ai3.q(c7639sQ);
            interfaceC6123mk1O = T03.o(jn, c7639sQ);
            z = false;
            uuid = (UUID) AbstractC6374ng3.d(new Object[0], null, C7792t.k0, c7639sQ, 3072, 6);
            objQ = c7639sQ.Q();
            c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                z2 = true;
                HJ1 hj3 = new HJ1(interfaceC0035Ai2, kj1, str, view, gy, jj1, uuid);
                hj3.j(c7104qQQ, new JN(new S8(1, hj3, interfaceC6123mk1O), true, 1302892335));
                c7639sQ.l0(hj3);
                objQ = hj3;
            } else {
                z2 = true;
            }
            hj1 = (HJ1) objQ;
            boolean zI9 = c7639sQ.i(hj1);
            i5 = i4 & 112;
            if (i5 == 32) {
                z3 = z2;
            } else {
                z3 = false;
            }
            boolean z11 = zI9 | z3;
            i6 = i4 & 896;
            if (i6 == 256) {
                z4 = z2;
            } else {
                z4 = false;
            }
            zG = z11 | z4 | c7639sQ.g(str) | c7639sQ.g(enumC8144uI0);
            objQ2 = c7639sQ.Q();
            if (zG) {
                obj = c6536oI;
                if (objQ2 == obj) {
                }
                A03.a(hj1, (InterfaceC0139Bi0) objQ2, c7639sQ);
                boolean zI10 = c7639sQ.i(hj1);
                if (i5 == 32) {
                    z5 = z2;
                } else {
                    z5 = false;
                }
                boolean z12 = z5 | zI10;
                if (i6 == 256) {
                    z6 = z2;
                } else {
                    z6 = false;
                }
                zG2 = z12 | z6 | c7639sQ.g(str) | c7639sQ.g(enumC8144uI0);
                objQ3 = c7639sQ.Q();
                if (zG2) {
                    objQ3 = new C2397Xb(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0, 0);
                    c7639sQ.l0(objQ3);
                } else {
                    objQ3 = new C2397Xb(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0, 0);
                    c7639sQ.l0(objQ3);
                }
                A03.j((InterfaceC0035Ai0) objQ3, c7639sQ);
                boolean zI11 = c7639sQ.i(hj1);
                if ((i4 & 14) == 4) {
                    z = z2;
                }
                z7 = zI11 | z;
                objQ4 = c7639sQ.Q();
                if (z7) {
                    objQ4 = new C1(8, hj1, jj1);
                    c7639sQ.l0(objQ4);
                } else {
                    objQ4 = new C1(8, hj1, jj1);
                    c7639sQ.l0(objQ4);
                }
                A03.a(jj1, (InterfaceC0139Bi0) objQ4, c7639sQ);
                zI = c7639sQ.i(hj1);
                objQ5 = c7639sQ.Q();
                if (zI) {
                    th = null;
                    objQ5 = new C2605Zb(hj1, null);
                    c7639sQ.l0(objQ5);
                } else {
                    th = null;
                    objQ5 = new C2605Zb(hj1, null);
                    c7639sQ.l0(objQ5);
                }
                A03.e(c7639sQ, (InterfaceC0555Fi0) objQ5, hj1);
                C2527Yh1 c2527Yh3 = C2527Yh1.b;
                zI2 = c7639sQ.i(hj1);
                objQ6 = c7639sQ.Q();
                if (zI2) {
                    objQ6 = new C2870ac(hj1, 0);
                    c7639sQ.l0(objQ6);
                } else {
                    objQ6 = new C2870ac(hj1, 0);
                    c7639sQ.l0(objQ6);
                }
                InterfaceC3170bi1 interfaceC3170bi1D3 = a.d(c2527Yh3, (InterfaceC0139Bi0) objQ6);
                zI3 = c7639sQ.i(hj1) | c7639sQ.g(enumC8144uI0);
                objQ7 = c7639sQ.Q();
                if (zI3) {
                    objQ7 = new C3138bc(0, hj1, enumC8144uI0);
                    c7639sQ.l0(objQ7);
                } else {
                    objQ7 = new C3138bc(0, hj1, enumC8144uI0);
                    c7639sQ.l0(objQ7);
                }
                interfaceC2611Zc1 = (InterfaceC2611Zc1) objQ7;
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D3);
                InterfaceC5228jQ.g.getClass();
                interfaceC0035Ai3 = C4962iQ.b;
                if (c7639sQ.a instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai3);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                c7639sQ.r(z2);
                interfaceC0035Ai1 = interfaceC0035Ai2;
            } else {
                obj = c6536oI;
            }
            objQ2 = new Q2(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0);
            c7639sQ.l0(objQ2);
            A03.a(hj1, (InterfaceC0139Bi0) objQ2, c7639sQ);
            boolean zI12 = c7639sQ.i(hj1);
            if (i5 == 32) {
                z5 = z2;
            } else {
                z5 = false;
            }
            boolean z13 = z5 | zI12;
            if (i6 == 256) {
                z6 = z2;
            } else {
                z6 = false;
            }
            zG2 = z13 | z6 | c7639sQ.g(str) | c7639sQ.g(enumC8144uI0);
            objQ3 = c7639sQ.Q();
            if (zG2) {
                objQ3 = new C2397Xb(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0, 0);
                c7639sQ.l0(objQ3);
            } else {
                objQ3 = new C2397Xb(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0, 0);
                c7639sQ.l0(objQ3);
            }
            A03.j((InterfaceC0035Ai0) objQ3, c7639sQ);
            boolean zI13 = c7639sQ.i(hj1);
            if ((i4 & 14) == 4) {
                z = z2;
            }
            z7 = zI13 | z;
            objQ4 = c7639sQ.Q();
            if (z7) {
                objQ4 = new C1(8, hj1, jj1);
                c7639sQ.l0(objQ4);
            } else {
                objQ4 = new C1(8, hj1, jj1);
                c7639sQ.l0(objQ4);
            }
            A03.a(jj1, (InterfaceC0139Bi0) objQ4, c7639sQ);
            zI = c7639sQ.i(hj1);
            objQ5 = c7639sQ.Q();
            if (zI) {
                th = null;
                objQ5 = new C2605Zb(hj1, null);
                c7639sQ.l0(objQ5);
            } else {
                th = null;
                objQ5 = new C2605Zb(hj1, null);
                c7639sQ.l0(objQ5);
            }
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ5, hj1);
            C2527Yh1 c2527Yh4 = C2527Yh1.b;
            zI2 = c7639sQ.i(hj1);
            objQ6 = c7639sQ.Q();
            if (zI2) {
                objQ6 = new C2870ac(hj1, 0);
                c7639sQ.l0(objQ6);
            } else {
                objQ6 = new C2870ac(hj1, 0);
                c7639sQ.l0(objQ6);
            }
            InterfaceC3170bi1 interfaceC3170bi1D4 = a.d(c2527Yh4, (InterfaceC0139Bi0) objQ6);
            zI3 = c7639sQ.i(hj1) | c7639sQ.g(enumC8144uI0);
            objQ7 = c7639sQ.Q();
            if (zI3) {
                objQ7 = new C3138bc(0, hj1, enumC8144uI0);
                c7639sQ.l0(objQ7);
            } else {
                objQ7 = new C3138bc(0, hj1, enumC8144uI0);
                c7639sQ.l0(objQ7);
            }
            interfaceC2611Zc1 = (InterfaceC2611Zc1) objQ7;
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D4);
            InterfaceC5228jQ.g.getClass();
            interfaceC0035Ai3 = C4962iQ.b;
            if (c7639sQ.a instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw th;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai3);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            } else {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.r(z2);
            interfaceC0035Ai1 = interfaceC0035Ai2;
        } else {
            if (i10 != 0) {
                interfaceC0035Ai2 = null;
            } else {
                interfaceC0035Ai2 = interfaceC0035Ai1;
            }
            view = (View) c7639sQ.l(AndroidCompositionLocals_androidKt.f);
            gy = (GY) c7639sQ.l(CQ.f);
            str = (String) c7639sQ.l(a);
            enumC8144uI0 = (EnumC8144uI0) c7639sQ.l(CQ.l);
            c7104qQQ = AbstractC2904ai3.q(c7639sQ);
            interfaceC6123mk1O = T03.o(jn, c7639sQ);
            z = false;
            uuid = (UUID) AbstractC6374ng3.d(new Object[0], null, C7792t.k0, c7639sQ, 3072, 6);
            objQ = c7639sQ.Q();
            c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                z2 = true;
                HJ1 hj4 = new HJ1(interfaceC0035Ai2, kj1, str, view, gy, jj1, uuid);
                hj4.j(c7104qQQ, new JN(new S8(1, hj4, interfaceC6123mk1O), true, 1302892335));
                c7639sQ.l0(hj4);
                objQ = hj4;
            } else {
                z2 = true;
            }
            hj1 = (HJ1) objQ;
            boolean zI14 = c7639sQ.i(hj1);
            i5 = i4 & 112;
            if (i5 == 32) {
                z3 = z2;
            } else {
                z3 = false;
            }
            boolean z14 = zI14 | z3;
            i6 = i4 & 896;
            if (i6 == 256) {
                z4 = z2;
            } else {
                z4 = false;
            }
            zG = z14 | z4 | c7639sQ.g(str) | c7639sQ.g(enumC8144uI0);
            objQ2 = c7639sQ.Q();
            if (zG) {
                obj = c6536oI;
                if (objQ2 == obj) {
                }
                A03.a(hj1, (InterfaceC0139Bi0) objQ2, c7639sQ);
                boolean zI15 = c7639sQ.i(hj1);
                if (i5 == 32) {
                    z5 = z2;
                } else {
                    z5 = false;
                }
                boolean z15 = z5 | zI15;
                if (i6 == 256) {
                    z6 = z2;
                } else {
                    z6 = false;
                }
                zG2 = z15 | z6 | c7639sQ.g(str) | c7639sQ.g(enumC8144uI0);
                objQ3 = c7639sQ.Q();
                if (zG2) {
                    objQ3 = new C2397Xb(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0, 0);
                    c7639sQ.l0(objQ3);
                } else {
                    objQ3 = new C2397Xb(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0, 0);
                    c7639sQ.l0(objQ3);
                }
                A03.j((InterfaceC0035Ai0) objQ3, c7639sQ);
                boolean zI16 = c7639sQ.i(hj1);
                if ((i4 & 14) == 4) {
                    z = z2;
                }
                z7 = zI16 | z;
                objQ4 = c7639sQ.Q();
                if (z7) {
                    objQ4 = new C1(8, hj1, jj1);
                    c7639sQ.l0(objQ4);
                } else {
                    objQ4 = new C1(8, hj1, jj1);
                    c7639sQ.l0(objQ4);
                }
                A03.a(jj1, (InterfaceC0139Bi0) objQ4, c7639sQ);
                zI = c7639sQ.i(hj1);
                objQ5 = c7639sQ.Q();
                if (zI) {
                    th = null;
                    objQ5 = new C2605Zb(hj1, null);
                    c7639sQ.l0(objQ5);
                } else {
                    th = null;
                    objQ5 = new C2605Zb(hj1, null);
                    c7639sQ.l0(objQ5);
                }
                A03.e(c7639sQ, (InterfaceC0555Fi0) objQ5, hj1);
                C2527Yh1 c2527Yh5 = C2527Yh1.b;
                zI2 = c7639sQ.i(hj1);
                objQ6 = c7639sQ.Q();
                if (zI2) {
                    objQ6 = new C2870ac(hj1, 0);
                    c7639sQ.l0(objQ6);
                } else {
                    objQ6 = new C2870ac(hj1, 0);
                    c7639sQ.l0(objQ6);
                }
                InterfaceC3170bi1 interfaceC3170bi1D5 = a.d(c2527Yh5, (InterfaceC0139Bi0) objQ6);
                zI3 = c7639sQ.i(hj1) | c7639sQ.g(enumC8144uI0);
                objQ7 = c7639sQ.Q();
                if (zI3) {
                    objQ7 = new C3138bc(0, hj1, enumC8144uI0);
                    c7639sQ.l0(objQ7);
                } else {
                    objQ7 = new C3138bc(0, hj1, enumC8144uI0);
                    c7639sQ.l0(objQ7);
                }
                interfaceC2611Zc1 = (InterfaceC2611Zc1) objQ7;
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D5);
                InterfaceC5228jQ.g.getClass();
                interfaceC0035Ai3 = C4962iQ.b;
                if (c7639sQ.a instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw th;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai3);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                c7639sQ.r(z2);
                interfaceC0035Ai1 = interfaceC0035Ai2;
            } else {
                obj = c6536oI;
            }
            objQ2 = new Q2(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0);
            c7639sQ.l0(objQ2);
            A03.a(hj1, (InterfaceC0139Bi0) objQ2, c7639sQ);
            boolean zI17 = c7639sQ.i(hj1);
            if (i5 == 32) {
                z5 = z2;
            } else {
                z5 = false;
            }
            boolean z16 = z5 | zI17;
            if (i6 == 256) {
                z6 = z2;
            } else {
                z6 = false;
            }
            zG2 = z16 | z6 | c7639sQ.g(str) | c7639sQ.g(enumC8144uI0);
            objQ3 = c7639sQ.Q();
            if (zG2) {
                objQ3 = new C2397Xb(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0, 0);
                c7639sQ.l0(objQ3);
            } else {
                objQ3 = new C2397Xb(hj1, interfaceC0035Ai2, kj1, str, enumC8144uI0, 0);
                c7639sQ.l0(objQ3);
            }
            A03.j((InterfaceC0035Ai0) objQ3, c7639sQ);
            boolean zI18 = c7639sQ.i(hj1);
            if ((i4 & 14) == 4) {
                z = z2;
            }
            z7 = zI18 | z;
            objQ4 = c7639sQ.Q();
            if (z7) {
                objQ4 = new C1(8, hj1, jj1);
                c7639sQ.l0(objQ4);
            } else {
                objQ4 = new C1(8, hj1, jj1);
                c7639sQ.l0(objQ4);
            }
            A03.a(jj1, (InterfaceC0139Bi0) objQ4, c7639sQ);
            zI = c7639sQ.i(hj1);
            objQ5 = c7639sQ.Q();
            if (zI) {
                th = null;
                objQ5 = new C2605Zb(hj1, null);
                c7639sQ.l0(objQ5);
            } else {
                th = null;
                objQ5 = new C2605Zb(hj1, null);
                c7639sQ.l0(objQ5);
            }
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ5, hj1);
            C2527Yh1 c2527Yh6 = C2527Yh1.b;
            zI2 = c7639sQ.i(hj1);
            objQ6 = c7639sQ.Q();
            if (zI2) {
                objQ6 = new C2870ac(hj1, 0);
                c7639sQ.l0(objQ6);
            } else {
                objQ6 = new C2870ac(hj1, 0);
                c7639sQ.l0(objQ6);
            }
            InterfaceC3170bi1 interfaceC3170bi1D6 = a.d(c2527Yh6, (InterfaceC0139Bi0) objQ6);
            zI3 = c7639sQ.i(hj1) | c7639sQ.g(enumC8144uI0);
            objQ7 = c7639sQ.Q();
            if (zI3) {
                objQ7 = new C3138bc(0, hj1, enumC8144uI0);
                c7639sQ.l0(objQ7);
            } else {
                objQ7 = new C3138bc(0, hj1, enumC8144uI0);
                c7639sQ.l0(objQ7);
            }
            interfaceC2611Zc1 = (InterfaceC2611Zc1) objQ7;
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D6);
            InterfaceC5228jQ.g.getClass();
            interfaceC0035Ai3 = C4962iQ.b;
            if (c7639sQ.a instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw th;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai3);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            } else {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.r(z2);
            interfaceC0035Ai1 = interfaceC0035Ai2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3405cc(jj1, interfaceC0035Ai1, kj1, jn, i, i2);
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
