package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import org.json.JSONObject;

/* JADX INFO: renamed from: tb3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7956tb3 {
    public static C6986pz0 a;

    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, JN jn, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1746344905);
        int i2 = i | 6;
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            interfaceC3170bi1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1H = a.h(d.d(interfaceC3170bi1, 1.0f));
            Ki3 ki3 = AbstractC8255ui.a;
            int i3 = ((i2 << 6) & 7168) | 48;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC0039Aj0.s1), C8289uq0.X, c7639sQ, 6);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            jn.i(C3653dX1.a, c7639sQ, Integer.valueOf(6 | ((i3 >> 6) & 112)));
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(interfaceC3170bi1, jn, i, 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x010d  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public static final void b(InterfaceC3385cX1 interfaceC3385cX1, C6986pz0 c6986pz0, String str, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, C4264fo0 c4264fo0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        C4264fo0 c4264fo1;
        int i5;
        boolean z3;
        C4264fo0 c4264fo2;
        boolean z4;
        C4264fo0 c4264fo3;
        BO1 bo1V;
        c7639sQ.d0(-1649224085);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(interfaceC3385cX1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(c6986pz0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((57344 & i) == 0) {
                z2 = z;
                i3 |= c7639sQ.h(z2) ? 16384 : 8192;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((458752 & i) == 0) {
                    c4264fo1 = c4264fo0;
                    if (c7639sQ.g(c4264fo1)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                if ((374491 & i3) == 74898 || !c7639sQ.F()) {
                    if (i6 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i4 != 0) {
                        c4264fo2 = AbstractC4532go0.t;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    float f = 4;
                    float f2 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(interfaceC3385cX1.a(true), AbstractC0039Aj0.o1, 0.0f, 2).k(d.b), z3, false, null, null, new C2175Ux1(f, f2, f, f2), ZF2.m(1268222993, c7639sQ, new C8281uo0(0, c6986pz0, str)), c7639sQ, ((i3 >> 9) & 14) | 113246208 | ((i3 >> 12) & 112) | ((i3 >> 3) & 7168), 112);
                    z4 = z3;
                    c4264fo3 = c4264fo2;
                } else {
                    c7639sQ.V();
                    z4 = z2;
                    c4264fo3 = c4264fo1;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7159qd(interfaceC3385cX1, c6986pz0, str, interfaceC0035Ai0, z4, c4264fo3, i, i2);
                }
            }
            i3 |= 196608;
            c4264fo1 = c4264fo0;
            if ((374491 & i3) == 74898) {
                if (i6 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i4 != 0) {
                    c4264fo2 = AbstractC4532go0.t;
                } else {
                    c4264fo2 = c4264fo1;
                }
                float f3 = 4;
                float f4 = 8;
                Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(interfaceC3385cX1.a(true), AbstractC0039Aj0.o1, 0.0f, 2).k(d.b), z3, false, null, null, new C2175Ux1(f3, f4, f3, f4), ZF2.m(1268222993, c7639sQ, new C8281uo0(0, c6986pz0, str)), c7639sQ, ((i3 >> 9) & 14) | 113246208 | ((i3 >> 12) & 112) | ((i3 >> 3) & 7168), 112);
                z4 = z3;
                c4264fo3 = c4264fo2;
            } else {
                if (i6 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i4 != 0) {
                    c4264fo2 = AbstractC4532go0.t;
                } else {
                    c4264fo2 = c4264fo1;
                }
                float f5 = 4;
                float f6 = 8;
                Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(interfaceC3385cX1.a(true), AbstractC0039Aj0.o1, 0.0f, 2).k(d.b), z3, false, null, null, new C2175Ux1(f5, f6, f5, f6), ZF2.m(1268222993, c7639sQ, new C8281uo0(0, c6986pz0, str)), c7639sQ, ((i3 >> 9) & 14) | 113246208 | ((i3 >> 12) & 112) | ((i3 >> 3) & 7168), 112);
                z4 = z3;
                c4264fo3 = c4264fo2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(interfaceC3385cX1, c6986pz0, str, interfaceC0035Ai0, z4, c4264fo3, i, i2);
            }
        }
        i3 |= 24576;
        z2 = z;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((458752 & i) == 0) {
                c4264fo1 = c4264fo0;
                if (c7639sQ.g(c4264fo1)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            if ((374491 & i3) == 74898) {
                if (i6 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i4 != 0) {
                    c4264fo2 = AbstractC4532go0.t;
                } else {
                    c4264fo2 = c4264fo1;
                }
                float f7 = 4;
                float f8 = 8;
                Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(interfaceC3385cX1.a(true), AbstractC0039Aj0.o1, 0.0f, 2).k(d.b), z3, false, null, null, new C2175Ux1(f7, f8, f7, f8), ZF2.m(1268222993, c7639sQ, new C8281uo0(0, c6986pz0, str)), c7639sQ, ((i3 >> 9) & 14) | 113246208 | ((i3 >> 12) & 112) | ((i3 >> 3) & 7168), 112);
                z4 = z3;
                c4264fo3 = c4264fo2;
            } else {
                if (i6 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i4 != 0) {
                    c4264fo2 = AbstractC4532go0.t;
                } else {
                    c4264fo2 = c4264fo1;
                }
                float f9 = 4;
                float f10 = 8;
                Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(interfaceC3385cX1.a(true), AbstractC0039Aj0.o1, 0.0f, 2).k(d.b), z3, false, null, null, new C2175Ux1(f9, f10, f9, f10), ZF2.m(1268222993, c7639sQ, new C8281uo0(0, c6986pz0, str)), c7639sQ, ((i3 >> 9) & 14) | 113246208 | ((i3 >> 12) & 112) | ((i3 >> 3) & 7168), 112);
                z4 = z3;
                c4264fo3 = c4264fo2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(interfaceC3385cX1, c6986pz0, str, interfaceC0035Ai0, z4, c4264fo3, i, i2);
            }
        }
        i3 |= 196608;
        c4264fo1 = c4264fo0;
        if ((374491 & i3) == 74898) {
            if (i6 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i4 != 0) {
                c4264fo2 = AbstractC4532go0.t;
            } else {
                c4264fo2 = c4264fo1;
            }
            float f11 = 4;
            float f12 = 8;
            Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(interfaceC3385cX1.a(true), AbstractC0039Aj0.o1, 0.0f, 2).k(d.b), z3, false, null, null, new C2175Ux1(f11, f12, f11, f12), ZF2.m(1268222993, c7639sQ, new C8281uo0(0, c6986pz0, str)), c7639sQ, ((i3 >> 9) & 14) | 113246208 | ((i3 >> 12) & 112) | ((i3 >> 3) & 7168), 112);
            z4 = z3;
            c4264fo3 = c4264fo2;
        } else {
            if (i6 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i4 != 0) {
                c4264fo2 = AbstractC4532go0.t;
            } else {
                c4264fo2 = c4264fo1;
            }
            float f13 = 4;
            float f14 = 8;
            Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(interfaceC3385cX1.a(true), AbstractC0039Aj0.o1, 0.0f, 2).k(d.b), z3, false, null, null, new C2175Ux1(f13, f14, f13, f14), ZF2.m(1268222993, c7639sQ, new C8281uo0(0, c6986pz0, str)), c7639sQ, ((i3 >> 9) & 14) | 113246208 | ((i3 >> 12) & 112) | ((i3 >> 3) & 7168), 112);
            z4 = z3;
            c4264fo3 = c4264fo2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7159qd(interfaceC3385cX1, c6986pz0, str, interfaceC0035Ai0, z4, c4264fo3, i, i2);
        }
    }

    public static final void c(List list, int i, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, ZA2 za2, C7639sQ c7639sQ, int i2, int i3) {
        int i4 = 1;
        c7639sQ.d0(1273087958);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        ZA2 za3 = (i3 & 16) != 0 ? AbstractC0143Bj0.Z : za2;
        float f = 1.0f;
        boolean z = false;
        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(d.d(c2527Yh1, 1.0f), false, C5395k22.R);
        Ki3 ki3 = AbstractC8255ui.a;
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC0039Aj0.g1), C8289uq0.Y, c7639sQ, 54);
        int i5 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
            AbstractC6494o8.n(i5, c7639sQ, i5, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        c7639sQ.b0(849535894);
        int i6 = 0;
        for (Object obj : list) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C7477ro0 c7477ro0 = (C7477ro0) obj;
            boolean z2 = i6 == i ? true : z;
            c7639sQ.b0(-874074704);
            boolean zE = (((((i2 & 896) ^ 384) <= 256 || !c7639sQ.g(interfaceC0139Bi0)) && (i2 & 384) != 256) ? z : true) | c7639sQ.e(i6);
            Object objQ = c7639sQ.Q();
            if (zE || objQ == C6300nQ.a) {
                objQ = new C9207yG(i6, 1, interfaceC0139Bi0);
                c7639sQ.l0(objQ);
            }
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ;
            c7639sQ.r(z);
            boolean z3 = z2;
            C4264fo0 c4264fo0A = C4264fo0.a(z2 ? AbstractC4532go0.o : AbstractC4532go0.p, 0L, 0L, 0L, za3, 95);
            if (f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            float f2 = 6;
            Bb3.e(interfaceC0035Ai0, c4264fo0A, d.h(new LayoutWeightElement(AbstractC9316yf3.e(f, Float.MAX_VALUE), true), AbstractC0039Aj0.f1, 0.0f, 2), false, false, Boolean.valueOf(z3), null, new C2175Ux1(f2, f2, f2, f2), ZF2.m(-623900361, c7639sQ, new H80(c7477ro0, za3, z3, i4)), c7639sQ, 113270784, 72);
            i6 = i7;
            za3 = za3;
            c2527Yh1 = c2527Yh1;
            f = f;
            z = false;
        }
        ZA2 za4 = za3;
        C2527Yh1 c2527Yh2 = c2527Yh1;
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ, z, true);
        if (bo1G != null) {
            bo1G.d = new C8549vo0(list, i, interfaceC0139Bi0, c2527Yh2, za4, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public static final void d(String str, C6986pz0 c6986pz0, boolean z, InterfaceC3170bi1 interfaceC3170bi1, String str2, InterfaceC0659Gi0 interfaceC0659Gi0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        String str3;
        long j;
        String str4;
        InterfaceC3170bi1 interfaceC3170bi2;
        BO1 bo1V;
        int i4;
        c7639sQ.d0(-634139555);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(c6986pz0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i5 = i3 | 3072;
        int i6 = i2 & 16;
        if (i6 == 0) {
            if ((57344 & i) == 0) {
                str3 = str2;
                i5 |= c7639sQ.g(str3) ? 16384 : 8192;
            }
            if ((458752 & i) == 0) {
                if (c7639sQ.i(interfaceC0659Gi0)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                i5 |= i4;
            }
            if ((i5 & 374491) == 74898 || !c7639sQ.F()) {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                if (i6 != 0) {
                    str3 = null;
                }
                String str5 = str3;
                InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                float f = AbstractC0039Aj0.u1;
                if (z) {
                    j = C0247Cj0.n;
                } else {
                    j = C0247Cj0.h;
                }
                Bb3.d(interfaceC3170bi1D, 0.0f, 0L, AbstractC2889af3.a(f, j), null, null, C8289uq0.b0, ZF2.m(-1831783412, c7639sQ, new UT(z, c6986pz0, str, str5, interfaceC0659Gi0)), c7639sQ, 14155776, 54);
                str4 = str5;
                interfaceC3170bi2 = c2527Yh1;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                str4 = str3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(str, c6986pz0, z, interfaceC3170bi2, str4, interfaceC0659Gi0, i, i2);
            }
        }
        i5 = i3 | 27648;
        str3 = str2;
        if ((458752 & i) == 0) {
            if (c7639sQ.i(interfaceC0659Gi0)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            i5 |= i4;
        }
        if ((i5 & 374491) == 74898) {
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            if (i6 != 0) {
                str3 = null;
            }
            String str6 = str3;
            InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh2, 1.0f);
            float f2 = AbstractC0039Aj0.u1;
            if (z) {
                j = C0247Cj0.n;
            } else {
                j = C0247Cj0.h;
            }
            Bb3.d(interfaceC3170bi1D2, 0.0f, 0L, AbstractC2889af3.a(f2, j), null, null, C8289uq0.b0, ZF2.m(-1831783412, c7639sQ, new UT(z, c6986pz0, str, str6, interfaceC0659Gi0)), c7639sQ, 14155776, 54);
            str4 = str6;
            interfaceC3170bi2 = c2527Yh2;
        } else {
            C2527Yh1 c2527Yh3 = C2527Yh1.b;
            if (i6 != 0) {
                str3 = null;
            }
            String str7 = str3;
            InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh3, 1.0f);
            float f3 = AbstractC0039Aj0.u1;
            if (z) {
                j = C0247Cj0.n;
            } else {
                j = C0247Cj0.h;
            }
            Bb3.d(interfaceC3170bi1D3, 0.0f, 0L, AbstractC2889af3.a(f3, j), null, null, C8289uq0.b0, ZF2.m(-1831783412, c7639sQ, new UT(z, c6986pz0, str, str7, interfaceC0659Gi0)), c7639sQ, 14155776, 54);
            str4 = str7;
            interfaceC3170bi2 = c2527Yh3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7159qd(str, c6986pz0, z, interfaceC3170bi2, str4, interfaceC0659Gi0, i, i2);
        }
    }

    public static final void e(String str, InterfaceC0035Ai0 interfaceC0035Ai0, String str2, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        int i2;
        C4643hD0 c4643hD0;
        MP mp;
        c7639sQ.d0(796924336);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? 16384 : 8192;
        }
        if ((46811 & i2) == 9362 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(interfaceC3170bi1, 1.0f);
            C1309Mp c1309Mp = C8289uq0.Y;
            Ki3 ki3 = AbstractC8255ui.a;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(AbstractC0039Aj0.c1), c1309Mp, c7639sQ, 54);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD1 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            MP mp2 = C4962iQ.f;
            Ve3.g(c7639sQ, mp2, c3118bX1B);
            MP mp3 = C4962iQ.e;
            Ve3.g(c7639sQ, mp3, ab1N);
            MP mp4 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp4);
            }
            MP mp5 = C4962iQ.d;
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
            C4264fo0 c4264fo0 = AbstractC4532go0.g;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = AbstractC0039Aj0.i;
            Bb3.e(interfaceC0035Ai0, c4264fo0, d.l(c2527Yh1, f), false, false, null, str2, null, CO.a, c7639sQ, ((i2 >> 3) & 14) | 100663728 | ((i2 << 12) & 3670016), 184);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            C1413Np c1413Np = C8289uq0.S;
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
            int i4 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c4643hD0 = c4643hD1;
                c7639sQ.m(c4643hD0);
            } else {
                c4643hD0 = c4643hD1;
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp2, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp3, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                mp = mp4;
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            } else {
                mp = mp4;
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
            MP mp6 = mp;
            C4643hD0 c4643hD2 = c4643hD0;
            Bb3.b(str, AbstractC0143Bj0.X, C0247Cj0.i, AbstractC5673l42.b(c2527Yh1, false, C3461co0.X), 0, 0L, c7639sQ, (i2 & 14) | 48, 48);
            c7639sQ.r(true);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f);
            InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
            int i5 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD2);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp2, interfaceC2611Zc1E2);
            Ve3.g(c7639sQ, mp3, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp6);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C3);
            c7639sQ.b0(-313482341);
            if (interfaceC0555Fi0 != null) {
                interfaceC0555Fi0.j(c7639sQ, Integer.valueOf((i2 >> 12) & 14));
            }
            AbstractC9355yo2.l(c7639sQ, false, true, true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc(str, interfaceC0035Ai0, str2, interfaceC3170bi1, interfaceC0555Fi0, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x0226  */
    /* JADX WARN: Code duplicated, block: B:108:0x023d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0241  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x0103  */
    /* JADX WARN: Code duplicated, block: B:76:0x010c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0110  */
    /* JADX WARN: Code duplicated, block: B:80:0x0125  */
    /* JADX WARN: Code duplicated, block: B:83:0x0136  */
    /* JADX WARN: Code duplicated, block: B:87:0x0195  */
    /* JADX WARN: Code duplicated, block: B:88:0x019e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ee  */
    public static final void f(String str, InterfaceC0035Ai0 interfaceC0035Ai0, String str2, InterfaceC3170bi1 interfaceC3170bi1, boolean z, InterfaceC7451ri interfaceC7451ri, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        InterfaceC7451ri interfaceC7451riG;
        int i5;
        int i6;
        C2527Yh1 c2527Yh1;
        boolean z3;
        MM mmA;
        int i7;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        boolean z4;
        InterfaceC7451ri interfaceC7451ri2;
        MP mp;
        MP mp2;
        MP mp3;
        C4643hD0 c4643hD1;
        MP mp4;
        NM nm;
        C4643hD0 c4643hD2;
        InterfaceC3170bi1 interfaceC3170bi1D;
        int i8;
        MM mmA2;
        int i9;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        InterfaceC7451ri interfaceC7451ri3;
        InterfaceC3170bi1 interfaceC3170bi2;
        boolean z5;
        BO1 bo1V;
        int i10;
        int i11;
        c7639sQ.d0(-1629886225);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i12 = i3 | 3072;
        int i13 = i2 & 16;
        if (i13 == 0) {
            if ((i & 57344) == 0) {
                z2 = z;
                i12 |= c7639sQ.h(z2) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((458752 & i) == 0) {
                    interfaceC7451riG = interfaceC7451ri;
                    if (c7639sQ.g(interfaceC7451riG)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i12 |= i5;
                }
                if ((3670016 & i) == 0) {
                    if (c7639sQ.i(interfaceC0555Fi0)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i12 |= i11;
                }
                if ((29360128 & i) == 0) {
                    if (c7639sQ.i(jn)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i12 |= i10;
                }
                i6 = i12;
                if ((23967451 & i6) == 4793490 || !c7639sQ.F()) {
                    c2527Yh1 = C2527Yh1.b;
                    if (i13 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i4 != 0) {
                        Ki3 ki3 = AbstractC8255ui.a;
                        interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.e1);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1H = Dg3.h(androidx.compose.foundation.a.b(d.c, C0247Cj0.a, AbstractC5416k63.a));
                    mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    i7 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    z4 = c7639sQ.a instanceof InterfaceC5041ii;
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    interfaceC7451ri2 = interfaceC7451riG;
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    mp = C4962iQ.f;
                    Ve3.g(c7639sQ, mp, mmA);
                    mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ, mp2, ab1N);
                    mp3 = C4962iQ.g;
                    if (c7639sQ.O) {
                        c4643hD1 = c4643hD0;
                    } else {
                        c4643hD1 = c4643hD0;
                        if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                        }
                        mp4 = C4962iQ.d;
                        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                        nm = NM.a;
                        float f = AbstractC0039Aj0.b;
                        c4643hD2 = c4643hD1;
                        e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f, AbstractC0039Aj0.a, f, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
                        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
                        c7639sQ.b0(-1994355358);
                        if (z3) {
                            interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                        } else {
                            interfaceC3170bi1D = c2527Yh1;
                        }
                        c7639sQ.r(false);
                        InterfaceC3170bi1 interfaceC3170bi1P = a.p(interfaceC3170bi1B.k(interfaceC3170bi1D), f, AbstractC0039Aj0.d1, f, AbstractC0039Aj0.c);
                        int i14 = i6 >> 12;
                        i8 = (i14 & 7168) | (i14 & 112) | 384;
                        mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
                        i9 = c7639sQ.P;
                        ab1N2 = c7639sQ.n();
                        interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P);
                        if (z4) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD2);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, mmA2);
                        Ve3.g(c7639sQ, mp2, ab1N2);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                            AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                        }
                        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                        jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                        c7639sQ.r(true);
                        c7639sQ.r(true);
                        interfaceC7451ri3 = interfaceC7451ri2;
                        interfaceC3170bi2 = c2527Yh1;
                        z5 = z3;
                    }
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                    mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    nm = NM.a;
                    float f2 = AbstractC0039Aj0.b;
                    c4643hD2 = c4643hD1;
                    e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f2, AbstractC0039Aj0.a, f2, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
                    InterfaceC3170bi1 interfaceC3170bi1B2 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
                    c7639sQ.b0(-1994355358);
                    if (z3) {
                        interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                    } else {
                        interfaceC3170bi1D = c2527Yh1;
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1P2 = a.p(interfaceC3170bi1B2.k(interfaceC3170bi1D), f2, AbstractC0039Aj0.d1, f2, AbstractC0039Aj0.c);
                    int i15 = i6 >> 12;
                    i8 = (i15 & 7168) | (i15 & 112) | 384;
                    mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
                    i9 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P2);
                    if (z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD2);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, mmA2);
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                    } else {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                    interfaceC7451ri3 = interfaceC7451ri2;
                    interfaceC3170bi2 = c2527Yh1;
                    z5 = z3;
                } else {
                    c7639sQ.V();
                    interfaceC3170bi2 = interfaceC3170bi1;
                    interfaceC7451ri3 = interfaceC7451riG;
                    z5 = z2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C8817wo0(str, interfaceC0035Ai0, str2, interfaceC3170bi2, z5, interfaceC7451ri3, interfaceC0555Fi0, jn, i, i2);
                }
            }
            i12 |= 196608;
            interfaceC7451riG = interfaceC7451ri;
            if ((3670016 & i) == 0) {
                if (c7639sQ.i(interfaceC0555Fi0)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i12 |= i11;
            }
            if ((29360128 & i) == 0) {
                if (c7639sQ.i(jn)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i12 |= i10;
            }
            i6 = i12;
            if ((23967451 & i6) == 4793490) {
                c2527Yh1 = C2527Yh1.b;
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i4 != 0) {
                    Ki3 ki4 = AbstractC8255ui.a;
                    interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.e1);
                }
                InterfaceC3170bi1 interfaceC3170bi1H2 = Dg3.h(androidx.compose.foundation.a.b(d.c, C0247Cj0.a, AbstractC5416k63.a));
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H2);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z4 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                interfaceC7451ri2 = interfaceC7451riG;
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, mmA);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    c4643hD1 = c4643hD0;
                    if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                    }
                    mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    nm = NM.a;
                    float f3 = AbstractC0039Aj0.b;
                    c4643hD2 = c4643hD1;
                    e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f3, AbstractC0039Aj0.a, f3, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
                    InterfaceC3170bi1 interfaceC3170bi1B3 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
                    c7639sQ.b0(-1994355358);
                    if (z3) {
                        interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                    } else {
                        interfaceC3170bi1D = c2527Yh1;
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1P3 = a.p(interfaceC3170bi1B3.k(interfaceC3170bi1D), f3, AbstractC0039Aj0.d1, f3, AbstractC0039Aj0.c);
                    int i16 = i6 >> 12;
                    i8 = (i16 & 7168) | (i16 & 112) | 384;
                    mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
                    i9 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P3);
                    if (z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD2);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, mmA2);
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                    } else {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                    interfaceC7451ri3 = interfaceC7451ri2;
                    interfaceC3170bi2 = c2527Yh1;
                    z5 = z3;
                } else {
                    c4643hD1 = c4643hD0;
                }
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                nm = NM.a;
                float f4 = AbstractC0039Aj0.b;
                c4643hD2 = c4643hD1;
                e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f4, AbstractC0039Aj0.a, f4, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
                InterfaceC3170bi1 interfaceC3170bi1B4 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
                c7639sQ.b0(-1994355358);
                if (z3) {
                    interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                } else {
                    interfaceC3170bi1D = c2527Yh1;
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1P4 = a.p(interfaceC3170bi1B4.k(interfaceC3170bi1D), f4, AbstractC0039Aj0.d1, f4, AbstractC0039Aj0.c);
                int i17 = i6 >> 12;
                i8 = (i17 & 7168) | (i17 & 112) | 384;
                mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
                i9 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P4);
                if (z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, mmA2);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                } else {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                c7639sQ.r(true);
                c7639sQ.r(true);
                interfaceC7451ri3 = interfaceC7451ri2;
                interfaceC3170bi2 = c2527Yh1;
                z5 = z3;
            } else {
                c2527Yh1 = C2527Yh1.b;
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i4 != 0) {
                    Ki3 ki5 = AbstractC8255ui.a;
                    interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.e1);
                }
                InterfaceC3170bi1 interfaceC3170bi1H3 = Dg3.h(androidx.compose.foundation.a.b(d.c, C0247Cj0.a, AbstractC5416k63.a));
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H3);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z4 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                interfaceC7451ri2 = interfaceC7451riG;
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, mmA);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    c4643hD1 = c4643hD0;
                    if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                    }
                    mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    nm = NM.a;
                    float f5 = AbstractC0039Aj0.b;
                    c4643hD2 = c4643hD1;
                    e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f5, AbstractC0039Aj0.a, f5, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
                    InterfaceC3170bi1 interfaceC3170bi1B5 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
                    c7639sQ.b0(-1994355358);
                    if (z3) {
                        interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                    } else {
                        interfaceC3170bi1D = c2527Yh1;
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1P5 = a.p(interfaceC3170bi1B5.k(interfaceC3170bi1D), f5, AbstractC0039Aj0.d1, f5, AbstractC0039Aj0.c);
                    int i18 = i6 >> 12;
                    i8 = (i18 & 7168) | (i18 & 112) | 384;
                    mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
                    i9 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P5);
                    if (z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD2);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, mmA2);
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                    } else {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                    interfaceC7451ri3 = interfaceC7451ri2;
                    interfaceC3170bi2 = c2527Yh1;
                    z5 = z3;
                } else {
                    c4643hD1 = c4643hD0;
                }
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                nm = NM.a;
                float f6 = AbstractC0039Aj0.b;
                c4643hD2 = c4643hD1;
                e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f6, AbstractC0039Aj0.a, f6, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
                InterfaceC3170bi1 interfaceC3170bi1B6 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
                c7639sQ.b0(-1994355358);
                if (z3) {
                    interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                } else {
                    interfaceC3170bi1D = c2527Yh1;
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1P6 = a.p(interfaceC3170bi1B6.k(interfaceC3170bi1D), f6, AbstractC0039Aj0.d1, f6, AbstractC0039Aj0.c);
                int i19 = i6 >> 12;
                i8 = (i19 & 7168) | (i19 & 112) | 384;
                mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
                i9 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P6);
                if (z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, mmA2);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                } else {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                c7639sQ.r(true);
                c7639sQ.r(true);
                interfaceC7451ri3 = interfaceC7451ri2;
                interfaceC3170bi2 = c2527Yh1;
                z5 = z3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C8817wo0(str, interfaceC0035Ai0, str2, interfaceC3170bi2, z5, interfaceC7451ri3, interfaceC0555Fi0, jn, i, i2);
            }
        }
        i12 = i3 | 27648;
        z2 = z;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((458752 & i) == 0) {
                interfaceC7451riG = interfaceC7451ri;
                if (c7639sQ.g(interfaceC7451riG)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i12 |= i5;
            }
            if ((3670016 & i) == 0) {
                if (c7639sQ.i(interfaceC0555Fi0)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i12 |= i11;
            }
            if ((29360128 & i) == 0) {
                if (c7639sQ.i(jn)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i12 |= i10;
            }
            i6 = i12;
            if ((23967451 & i6) == 4793490) {
                c2527Yh1 = C2527Yh1.b;
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i4 != 0) {
                    Ki3 ki6 = AbstractC8255ui.a;
                    interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.e1);
                }
                InterfaceC3170bi1 interfaceC3170bi1H4 = Dg3.h(androidx.compose.foundation.a.b(d.c, C0247Cj0.a, AbstractC5416k63.a));
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H4);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z4 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                interfaceC7451ri2 = interfaceC7451riG;
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, mmA);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    c4643hD1 = c4643hD0;
                    if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                    }
                    mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    nm = NM.a;
                    float f7 = AbstractC0039Aj0.b;
                    c4643hD2 = c4643hD1;
                    e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f7, AbstractC0039Aj0.a, f7, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
                    InterfaceC3170bi1 interfaceC3170bi1B7 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
                    c7639sQ.b0(-1994355358);
                    if (z3) {
                        interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                    } else {
                        interfaceC3170bi1D = c2527Yh1;
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1P7 = a.p(interfaceC3170bi1B7.k(interfaceC3170bi1D), f7, AbstractC0039Aj0.d1, f7, AbstractC0039Aj0.c);
                    int i110 = i6 >> 12;
                    i8 = (i110 & 7168) | (i110 & 112) | 384;
                    mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
                    i9 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P7);
                    if (z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD2);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, mmA2);
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                    } else {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                    interfaceC7451ri3 = interfaceC7451ri2;
                    interfaceC3170bi2 = c2527Yh1;
                    z5 = z3;
                } else {
                    c4643hD1 = c4643hD0;
                }
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                nm = NM.a;
                float f8 = AbstractC0039Aj0.b;
                c4643hD2 = c4643hD1;
                e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f8, AbstractC0039Aj0.a, f8, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
                InterfaceC3170bi1 interfaceC3170bi1B8 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
                c7639sQ.b0(-1994355358);
                if (z3) {
                    interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                } else {
                    interfaceC3170bi1D = c2527Yh1;
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1P8 = a.p(interfaceC3170bi1B8.k(interfaceC3170bi1D), f8, AbstractC0039Aj0.d1, f8, AbstractC0039Aj0.c);
                int i111 = i6 >> 12;
                i8 = (i111 & 7168) | (i111 & 112) | 384;
                mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
                i9 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P8);
                if (z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, mmA2);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                } else {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                c7639sQ.r(true);
                c7639sQ.r(true);
                interfaceC7451ri3 = interfaceC7451ri2;
                interfaceC3170bi2 = c2527Yh1;
                z5 = z3;
            } else {
                c2527Yh1 = C2527Yh1.b;
                if (i13 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i4 != 0) {
                    Ki3 ki7 = AbstractC8255ui.a;
                    interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.e1);
                }
                InterfaceC3170bi1 interfaceC3170bi1H5 = Dg3.h(androidx.compose.foundation.a.b(d.c, C0247Cj0.a, AbstractC5416k63.a));
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H5);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z4 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                interfaceC7451ri2 = interfaceC7451riG;
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, mmA);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    c4643hD1 = c4643hD0;
                    if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                    }
                    mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    nm = NM.a;
                    float f9 = AbstractC0039Aj0.b;
                    c4643hD2 = c4643hD1;
                    e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f9, AbstractC0039Aj0.a, f9, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
                    InterfaceC3170bi1 interfaceC3170bi1B9 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
                    c7639sQ.b0(-1994355358);
                    if (z3) {
                        interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                    } else {
                        interfaceC3170bi1D = c2527Yh1;
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1P9 = a.p(interfaceC3170bi1B9.k(interfaceC3170bi1D), f9, AbstractC0039Aj0.d1, f9, AbstractC0039Aj0.c);
                    int i112 = i6 >> 12;
                    i8 = (i112 & 7168) | (i112 & 112) | 384;
                    mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
                    i9 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P9);
                    if (z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD2);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, mmA2);
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                    } else {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                    interfaceC7451ri3 = interfaceC7451ri2;
                    interfaceC3170bi2 = c2527Yh1;
                    z5 = z3;
                } else {
                    c4643hD1 = c4643hD0;
                }
                AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                nm = NM.a;
                float f10 = AbstractC0039Aj0.b;
                c4643hD2 = c4643hD1;
                e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f10, AbstractC0039Aj0.a, f10, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
                InterfaceC3170bi1 interfaceC3170bi1B10 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
                c7639sQ.b0(-1994355358);
                if (z3) {
                    interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                } else {
                    interfaceC3170bi1D = c2527Yh1;
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1P10 = a.p(interfaceC3170bi1B10.k(interfaceC3170bi1D), f10, AbstractC0039Aj0.d1, f10, AbstractC0039Aj0.c);
                int i113 = i6 >> 12;
                i8 = (i113 & 7168) | (i113 & 112) | 384;
                mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
                i9 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P10);
                if (z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, mmA2);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                } else {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                c7639sQ.r(true);
                c7639sQ.r(true);
                interfaceC7451ri3 = interfaceC7451ri2;
                interfaceC3170bi2 = c2527Yh1;
                z5 = z3;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C8817wo0(str, interfaceC0035Ai0, str2, interfaceC3170bi2, z5, interfaceC7451ri3, interfaceC0555Fi0, jn, i, i2);
            }
        }
        i12 |= 196608;
        interfaceC7451riG = interfaceC7451ri;
        if ((3670016 & i) == 0) {
            if (c7639sQ.i(interfaceC0555Fi0)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i12 |= i11;
        }
        if ((29360128 & i) == 0) {
            if (c7639sQ.i(jn)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i12 |= i10;
        }
        i6 = i12;
        if ((23967451 & i6) == 4793490) {
            c2527Yh1 = C2527Yh1.b;
            if (i13 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i4 != 0) {
                Ki3 ki8 = AbstractC8255ui.a;
                interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.e1);
            }
            InterfaceC3170bi1 interfaceC3170bi1H6 = Dg3.h(androidx.compose.foundation.a.b(d.c, C0247Cj0.a, AbstractC5416k63.a));
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H6);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z4 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            interfaceC7451ri2 = interfaceC7451riG;
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, mmA);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O) {
                c4643hD1 = c4643hD0;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                nm = NM.a;
                float f11 = AbstractC0039Aj0.b;
                c4643hD2 = c4643hD1;
                e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f11, AbstractC0039Aj0.a, f11, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
                InterfaceC3170bi1 interfaceC3170bi1B11 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
                c7639sQ.b0(-1994355358);
                if (z3) {
                    interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                } else {
                    interfaceC3170bi1D = c2527Yh1;
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1P11 = a.p(interfaceC3170bi1B11.k(interfaceC3170bi1D), f11, AbstractC0039Aj0.d1, f11, AbstractC0039Aj0.c);
                int i114 = i6 >> 12;
                i8 = (i114 & 7168) | (i114 & 112) | 384;
                mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
                i9 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P11);
                if (z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, mmA2);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                } else {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                c7639sQ.r(true);
                c7639sQ.r(true);
                interfaceC7451ri3 = interfaceC7451ri2;
                interfaceC3170bi2 = c2527Yh1;
                z5 = z3;
            } else {
                c4643hD1 = c4643hD0;
            }
            AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            nm = NM.a;
            float f12 = AbstractC0039Aj0.b;
            c4643hD2 = c4643hD1;
            e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f12, AbstractC0039Aj0.a, f12, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
            InterfaceC3170bi1 interfaceC3170bi1B12 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
            c7639sQ.b0(-1994355358);
            if (z3) {
                interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
            } else {
                interfaceC3170bi1D = c2527Yh1;
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1P12 = a.p(interfaceC3170bi1B12.k(interfaceC3170bi1D), f12, AbstractC0039Aj0.d1, f12, AbstractC0039Aj0.c);
            int i115 = i6 >> 12;
            i8 = (i115 & 7168) | (i115 & 112) | 384;
            mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
            i9 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P12);
            if (z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD2);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA2);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
            } else {
                AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
            c7639sQ.r(true);
            c7639sQ.r(true);
            interfaceC7451ri3 = interfaceC7451ri2;
            interfaceC3170bi2 = c2527Yh1;
            z5 = z3;
        } else {
            c2527Yh1 = C2527Yh1.b;
            if (i13 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (i4 != 0) {
                Ki3 ki9 = AbstractC8255ui.a;
                interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.e1);
            }
            InterfaceC3170bi1 interfaceC3170bi1H7 = Dg3.h(androidx.compose.foundation.a.b(d.c, C0247Cj0.a, AbstractC5416k63.a));
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1H7);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z4 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            interfaceC7451ri2 = interfaceC7451riG;
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, mmA);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O) {
                c4643hD1 = c4643hD0;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                nm = NM.a;
                float f13 = AbstractC0039Aj0.b;
                c4643hD2 = c4643hD1;
                e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f13, AbstractC0039Aj0.a, f13, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
                InterfaceC3170bi1 interfaceC3170bi1B13 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
                c7639sQ.b0(-1994355358);
                if (z3) {
                    interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
                } else {
                    interfaceC3170bi1D = c2527Yh1;
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1P13 = a.p(interfaceC3170bi1B13.k(interfaceC3170bi1D), f13, AbstractC0039Aj0.d1, f13, AbstractC0039Aj0.c);
                int i116 = i6 >> 12;
                i8 = (i116 & 7168) | (i116 & 112) | 384;
                mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
                i9 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P13);
                if (z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, mmA2);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                } else {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                c7639sQ.r(true);
                c7639sQ.r(true);
                interfaceC7451ri3 = interfaceC7451ri2;
                interfaceC3170bi2 = c2527Yh1;
                z5 = z3;
            } else {
                c4643hD1 = c4643hD0;
            }
            AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            nm = NM.a;
            float f14 = AbstractC0039Aj0.b;
            c4643hD2 = c4643hD1;
            e(str, interfaceC0035Ai0, str2, a.p(c2527Yh1, f14, AbstractC0039Aj0.a, f14, AbstractC0039Aj0.b1), interfaceC0555Fi0, c7639sQ, (i6 & 1022) | ((i6 >> 6) & 57344));
            InterfaceC3170bi1 interfaceC3170bi1B14 = AbstractC7183qh3.b(d.d(nm.a(c2527Yh1, true), 1.0f));
            c7639sQ.b0(-1994355358);
            if (z3) {
                interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
            } else {
                interfaceC3170bi1D = c2527Yh1;
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1P14 = a.p(interfaceC3170bi1B14.k(interfaceC3170bi1D), f14, AbstractC0039Aj0.d1, f14, AbstractC0039Aj0.c);
            int i117 = i6 >> 12;
            i8 = (i117 & 7168) | (i117 & 112) | 384;
            mmA2 = KM.a(interfaceC7451ri2, C8289uq0.b0, c7639sQ, ((i8 >> 3) & 14) | 48);
            i9 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P14);
            if (z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD2);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA2);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
            } else {
                AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            jn.i(nm, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
            c7639sQ.r(true);
            c7639sQ.r(true);
            interfaceC7451ri3 = interfaceC7451ri2;
            interfaceC3170bi2 = c2527Yh1;
            z5 = z3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8817wo0(str, interfaceC0035Ai0, str2, interfaceC3170bi2, z5, interfaceC7451ri3, interfaceC0555Fi0, jn, i, i2);
        }
    }

    public static final void g(String str, InterfaceC3170bi1 interfaceC3170bi1, long j, C7639sQ c7639sQ, int i) {
        int i2;
        long j2;
        InterfaceC3170bi1 interfaceC3170bi2;
        long j3;
        InterfaceC3170bi1 interfaceC3170bi3;
        c7639sQ.d0(253832013);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 896) == 0) {
            i3 = i2 | 176;
        }
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi3 = interfaceC3170bi1;
            j3 = j;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                j2 = C0247Cj0.j;
                interfaceC3170bi2 = c2527Yh1;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                j2 = j;
            }
            c7639sQ.s();
            InterfaceC3170bi1 interfaceC3170bi4 = interfaceC3170bi2;
            DA2.b(str.toUpperCase(Locale.ROOT), AbstractC5673l42.b(d.d(interfaceC3170bi2, 1.0f), false, C3461co0.Y), j2, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC0143Bj0.x, c7639sQ, 0, 1572864, 65016);
            j3 = j2;
            interfaceC3170bi3 = interfaceC3170bi4;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9085xo0(str, interfaceC3170bi3, j3, i, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:88:0x013c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0152  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final void h(String str, InterfaceC3170bi1 interfaceC3170bi1, boolean z, boolean z2, ZA2 za2, C8427vM c8427vM, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        ZA2 za3;
        int i7;
        int i8;
        C8427vM c8427vM2;
        int i9;
        C2527Yh1 c2527Yh1;
        boolean z5;
        boolean z6;
        ZA2 za4;
        C8427vM c8427vM3;
        C8427vM c8427vM4;
        BO1 bo1V;
        long j;
        boolean z7;
        boolean z8;
        ZA2 za5;
        InterfaceC3170bi1 interfaceC3170bi2;
        C8427vM c8427vM5;
        BO1 bo1V2;
        c7639sQ.d0(2084689503);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i3 | 48;
        int i11 = i2 & 4;
        if (i11 == 0) {
            if ((i & 896) == 0) {
                z3 = z;
                i10 |= c7639sQ.h(z3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 7168) == 0) {
                    z4 = z2;
                    if (c7639sQ.h(z4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i10 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((57344 & i) == 0) {
                        za3 = za2;
                        if (c7639sQ.g(za3)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i10 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((458752 & i) == 0) {
                            c8427vM2 = c8427vM;
                            if (c7639sQ.g(c8427vM2)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i10 |= i9;
                        }
                        if ((374491 & i10) == 74898 || !c7639sQ.F()) {
                            c2527Yh1 = C2527Yh1.b;
                            if (i11 != 0) {
                                z5 = false;
                            } else {
                                z5 = z3;
                            }
                            if (i4 != 0) {
                                z6 = false;
                            } else {
                                z6 = z4;
                            }
                            if (i6 != 0) {
                                za4 = AbstractC0143Bj0.J;
                            } else {
                                za4 = za3;
                            }
                            if (i8 != 0) {
                                c8427vM3 = null;
                            } else {
                                c8427vM3 = c8427vM2;
                            }
                            if (str != null || AbstractC8011tn2.o(str)) {
                                c8427vM4 = c8427vM3;
                                bo1V = c7639sQ.v();
                                if (bo1V != null) {
                                    bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                                    return;
                                }
                                return;
                            }
                            if (c8427vM3 != null) {
                                j = c8427vM3.a;
                            } else if (z5) {
                                j = C0247Cj0.z;
                            } else {
                                j = z6 ? C0247Cj0.i : C0247Cj0.j;
                            }
                            DA2.b(str, d.d(c2527Yh1, 1.0f), j, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za4, c7639sQ, i10 & 14, (i10 << 6) & 3670016, 65016);
                            z7 = z5;
                            z8 = z6;
                            za5 = za4;
                            interfaceC3170bi2 = c2527Yh1;
                            c8427vM5 = c8427vM3;
                        } else {
                            c7639sQ.V();
                            interfaceC3170bi2 = interfaceC3170bi1;
                            z7 = z3;
                            z8 = z4;
                            za5 = za3;
                            c8427vM5 = c8427vM2;
                        }
                        bo1V2 = c7639sQ.v();
                        if (bo1V2 != null) {
                            bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
                        }
                    }
                    i10 |= 196608;
                    c8427vM2 = c8427vM;
                    if ((374491 & i10) == 74898) {
                        c2527Yh1 = C2527Yh1.b;
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        if (i4 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                        if (i6 != 0) {
                            za4 = AbstractC0143Bj0.J;
                        } else {
                            za4 = za3;
                        }
                        if (i8 != 0) {
                            c8427vM3 = null;
                        } else {
                            c8427vM3 = c8427vM2;
                        }
                        if (str != null) {
                        }
                        c8427vM4 = c8427vM3;
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                            return;
                        }
                        return;
                    }
                    c2527Yh1 = C2527Yh1.b;
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (i6 != 0) {
                        za4 = AbstractC0143Bj0.J;
                    } else {
                        za4 = za3;
                    }
                    if (i8 != 0) {
                        c8427vM3 = null;
                    } else {
                        c8427vM3 = c8427vM2;
                    }
                    if (str != null) {
                    }
                    c8427vM4 = c8427vM3;
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                        return;
                    }
                    return;
                    bo1V2 = c7639sQ.v();
                    if (bo1V2 != null) {
                        bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
                    }
                }
                i10 |= 24576;
                za3 = za2;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((458752 & i) == 0) {
                        c8427vM2 = c8427vM;
                        if (c7639sQ.g(c8427vM2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i10 |= i9;
                    }
                    if ((374491 & i10) == 74898) {
                        c2527Yh1 = C2527Yh1.b;
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        if (i4 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                        if (i6 != 0) {
                            za4 = AbstractC0143Bj0.J;
                        } else {
                            za4 = za3;
                        }
                        if (i8 != 0) {
                            c8427vM3 = null;
                        } else {
                            c8427vM3 = c8427vM2;
                        }
                        if (str != null) {
                        }
                        c8427vM4 = c8427vM3;
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                            return;
                        }
                        return;
                    }
                    c2527Yh1 = C2527Yh1.b;
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (i6 != 0) {
                        za4 = AbstractC0143Bj0.J;
                    } else {
                        za4 = za3;
                    }
                    if (i8 != 0) {
                        c8427vM3 = null;
                    } else {
                        c8427vM3 = c8427vM2;
                    }
                    if (str != null) {
                    }
                    c8427vM4 = c8427vM3;
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                        return;
                    }
                    return;
                    bo1V2 = c7639sQ.v();
                    if (bo1V2 != null) {
                        bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
                    }
                }
                i10 |= 196608;
                c8427vM2 = c8427vM;
                if ((374491 & i10) == 74898) {
                    c2527Yh1 = C2527Yh1.b;
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (i6 != 0) {
                        za4 = AbstractC0143Bj0.J;
                    } else {
                        za4 = za3;
                    }
                    if (i8 != 0) {
                        c8427vM3 = null;
                    } else {
                        c8427vM3 = c8427vM2;
                    }
                    if (str != null) {
                    }
                    c8427vM4 = c8427vM3;
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                        return;
                    }
                    return;
                }
                c2527Yh1 = C2527Yh1.b;
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    za4 = AbstractC0143Bj0.J;
                } else {
                    za4 = za3;
                }
                if (i8 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                if (str != null) {
                }
                c8427vM4 = c8427vM3;
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                    return;
                }
                return;
                bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
                }
            }
            i10 |= 3072;
            z4 = z2;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((57344 & i) == 0) {
                    za3 = za2;
                    if (c7639sQ.g(za3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i10 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((458752 & i) == 0) {
                        c8427vM2 = c8427vM;
                        if (c7639sQ.g(c8427vM2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i10 |= i9;
                    }
                    if ((374491 & i10) == 74898) {
                        c2527Yh1 = C2527Yh1.b;
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        if (i4 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                        if (i6 != 0) {
                            za4 = AbstractC0143Bj0.J;
                        } else {
                            za4 = za3;
                        }
                        if (i8 != 0) {
                            c8427vM3 = null;
                        } else {
                            c8427vM3 = c8427vM2;
                        }
                        if (str != null) {
                        }
                        c8427vM4 = c8427vM3;
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                            return;
                        }
                        return;
                    }
                    c2527Yh1 = C2527Yh1.b;
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (i6 != 0) {
                        za4 = AbstractC0143Bj0.J;
                    } else {
                        za4 = za3;
                    }
                    if (i8 != 0) {
                        c8427vM3 = null;
                    } else {
                        c8427vM3 = c8427vM2;
                    }
                    if (str != null) {
                    }
                    c8427vM4 = c8427vM3;
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                        return;
                    }
                    return;
                    bo1V2 = c7639sQ.v();
                    if (bo1V2 != null) {
                        bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
                    }
                }
                i10 |= 196608;
                c8427vM2 = c8427vM;
                if ((374491 & i10) == 74898) {
                    c2527Yh1 = C2527Yh1.b;
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (i6 != 0) {
                        za4 = AbstractC0143Bj0.J;
                    } else {
                        za4 = za3;
                    }
                    if (i8 != 0) {
                        c8427vM3 = null;
                    } else {
                        c8427vM3 = c8427vM2;
                    }
                    if (str != null) {
                    }
                    c8427vM4 = c8427vM3;
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                        return;
                    }
                    return;
                }
                c2527Yh1 = C2527Yh1.b;
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    za4 = AbstractC0143Bj0.J;
                } else {
                    za4 = za3;
                }
                if (i8 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                if (str != null) {
                }
                c8427vM4 = c8427vM3;
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                    return;
                }
                return;
                bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
                }
            }
            i10 |= 24576;
            za3 = za2;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((458752 & i) == 0) {
                    c8427vM2 = c8427vM;
                    if (c7639sQ.g(c8427vM2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i10 |= i9;
                }
                if ((374491 & i10) == 74898) {
                    c2527Yh1 = C2527Yh1.b;
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (i6 != 0) {
                        za4 = AbstractC0143Bj0.J;
                    } else {
                        za4 = za3;
                    }
                    if (i8 != 0) {
                        c8427vM3 = null;
                    } else {
                        c8427vM3 = c8427vM2;
                    }
                    if (str != null) {
                    }
                    c8427vM4 = c8427vM3;
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                        return;
                    }
                    return;
                }
                c2527Yh1 = C2527Yh1.b;
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    za4 = AbstractC0143Bj0.J;
                } else {
                    za4 = za3;
                }
                if (i8 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                if (str != null) {
                }
                c8427vM4 = c8427vM3;
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                    return;
                }
                return;
                bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
                }
            }
            i10 |= 196608;
            c8427vM2 = c8427vM;
            if ((374491 & i10) == 74898) {
                c2527Yh1 = C2527Yh1.b;
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    za4 = AbstractC0143Bj0.J;
                } else {
                    za4 = za3;
                }
                if (i8 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                if (str != null) {
                }
                c8427vM4 = c8427vM3;
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                    return;
                }
                return;
            }
            c2527Yh1 = C2527Yh1.b;
            if (i11 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (i6 != 0) {
                za4 = AbstractC0143Bj0.J;
            } else {
                za4 = za3;
            }
            if (i8 != 0) {
                c8427vM3 = null;
            } else {
                c8427vM3 = c8427vM2;
            }
            if (str != null) {
            }
            c8427vM4 = c8427vM3;
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                return;
            }
            return;
            bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
            }
        }
        i10 = i3 | 432;
        z3 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 7168) == 0) {
                z4 = z2;
                if (c7639sQ.h(z4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i10 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((57344 & i) == 0) {
                    za3 = za2;
                    if (c7639sQ.g(za3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i10 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((458752 & i) == 0) {
                        c8427vM2 = c8427vM;
                        if (c7639sQ.g(c8427vM2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i10 |= i9;
                    }
                    if ((374491 & i10) == 74898) {
                        c2527Yh1 = C2527Yh1.b;
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z3;
                        }
                        if (i4 != 0) {
                            z6 = false;
                        } else {
                            z6 = z4;
                        }
                        if (i6 != 0) {
                            za4 = AbstractC0143Bj0.J;
                        } else {
                            za4 = za3;
                        }
                        if (i8 != 0) {
                            c8427vM3 = null;
                        } else {
                            c8427vM3 = c8427vM2;
                        }
                        if (str != null) {
                        }
                        c8427vM4 = c8427vM3;
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                            return;
                        }
                        return;
                    }
                    c2527Yh1 = C2527Yh1.b;
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (i6 != 0) {
                        za4 = AbstractC0143Bj0.J;
                    } else {
                        za4 = za3;
                    }
                    if (i8 != 0) {
                        c8427vM3 = null;
                    } else {
                        c8427vM3 = c8427vM2;
                    }
                    if (str != null) {
                    }
                    c8427vM4 = c8427vM3;
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                        return;
                    }
                    return;
                    bo1V2 = c7639sQ.v();
                    if (bo1V2 != null) {
                        bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
                    }
                }
                i10 |= 196608;
                c8427vM2 = c8427vM;
                if ((374491 & i10) == 74898) {
                    c2527Yh1 = C2527Yh1.b;
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (i6 != 0) {
                        za4 = AbstractC0143Bj0.J;
                    } else {
                        za4 = za3;
                    }
                    if (i8 != 0) {
                        c8427vM3 = null;
                    } else {
                        c8427vM3 = c8427vM2;
                    }
                    if (str != null) {
                    }
                    c8427vM4 = c8427vM3;
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                        return;
                    }
                    return;
                }
                c2527Yh1 = C2527Yh1.b;
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    za4 = AbstractC0143Bj0.J;
                } else {
                    za4 = za3;
                }
                if (i8 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                if (str != null) {
                }
                c8427vM4 = c8427vM3;
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                    return;
                }
                return;
                bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
                }
            }
            i10 |= 24576;
            za3 = za2;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((458752 & i) == 0) {
                    c8427vM2 = c8427vM;
                    if (c7639sQ.g(c8427vM2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i10 |= i9;
                }
                if ((374491 & i10) == 74898) {
                    c2527Yh1 = C2527Yh1.b;
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (i6 != 0) {
                        za4 = AbstractC0143Bj0.J;
                    } else {
                        za4 = za3;
                    }
                    if (i8 != 0) {
                        c8427vM3 = null;
                    } else {
                        c8427vM3 = c8427vM2;
                    }
                    if (str != null) {
                    }
                    c8427vM4 = c8427vM3;
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                        return;
                    }
                    return;
                }
                c2527Yh1 = C2527Yh1.b;
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    za4 = AbstractC0143Bj0.J;
                } else {
                    za4 = za3;
                }
                if (i8 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                if (str != null) {
                }
                c8427vM4 = c8427vM3;
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                    return;
                }
                return;
                bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
                }
            }
            i10 |= 196608;
            c8427vM2 = c8427vM;
            if ((374491 & i10) == 74898) {
                c2527Yh1 = C2527Yh1.b;
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    za4 = AbstractC0143Bj0.J;
                } else {
                    za4 = za3;
                }
                if (i8 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                if (str != null) {
                }
                c8427vM4 = c8427vM3;
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                    return;
                }
                return;
            }
            c2527Yh1 = C2527Yh1.b;
            if (i11 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (i6 != 0) {
                za4 = AbstractC0143Bj0.J;
            } else {
                za4 = za3;
            }
            if (i8 != 0) {
                c8427vM3 = null;
            } else {
                c8427vM3 = c8427vM2;
            }
            if (str != null) {
            }
            c8427vM4 = c8427vM3;
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                return;
            }
            return;
            bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
            }
        }
        i10 |= 3072;
        z4 = z2;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((57344 & i) == 0) {
                za3 = za2;
                if (c7639sQ.g(za3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i10 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((458752 & i) == 0) {
                    c8427vM2 = c8427vM;
                    if (c7639sQ.g(c8427vM2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i10 |= i9;
                }
                if ((374491 & i10) == 74898) {
                    c2527Yh1 = C2527Yh1.b;
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (i6 != 0) {
                        za4 = AbstractC0143Bj0.J;
                    } else {
                        za4 = za3;
                    }
                    if (i8 != 0) {
                        c8427vM3 = null;
                    } else {
                        c8427vM3 = c8427vM2;
                    }
                    if (str != null) {
                    }
                    c8427vM4 = c8427vM3;
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                        return;
                    }
                    return;
                }
                c2527Yh1 = C2527Yh1.b;
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    za4 = AbstractC0143Bj0.J;
                } else {
                    za4 = za3;
                }
                if (i8 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                if (str != null) {
                }
                c8427vM4 = c8427vM3;
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                    return;
                }
                return;
                bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
                }
            }
            i10 |= 196608;
            c8427vM2 = c8427vM;
            if ((374491 & i10) == 74898) {
                c2527Yh1 = C2527Yh1.b;
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    za4 = AbstractC0143Bj0.J;
                } else {
                    za4 = za3;
                }
                if (i8 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                if (str != null) {
                }
                c8427vM4 = c8427vM3;
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                    return;
                }
                return;
            }
            c2527Yh1 = C2527Yh1.b;
            if (i11 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (i6 != 0) {
                za4 = AbstractC0143Bj0.J;
            } else {
                za4 = za3;
            }
            if (i8 != 0) {
                c8427vM3 = null;
            } else {
                c8427vM3 = c8427vM2;
            }
            if (str != null) {
            }
            c8427vM4 = c8427vM3;
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                return;
            }
            return;
            bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
            }
        }
        i10 |= 24576;
        za3 = za2;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((458752 & i) == 0) {
                c8427vM2 = c8427vM;
                if (c7639sQ.g(c8427vM2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i10 |= i9;
            }
            if ((374491 & i10) == 74898) {
                c2527Yh1 = C2527Yh1.b;
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (i6 != 0) {
                    za4 = AbstractC0143Bj0.J;
                } else {
                    za4 = za3;
                }
                if (i8 != 0) {
                    c8427vM3 = null;
                } else {
                    c8427vM3 = c8427vM2;
                }
                if (str != null) {
                }
                c8427vM4 = c8427vM3;
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                    return;
                }
                return;
            }
            c2527Yh1 = C2527Yh1.b;
            if (i11 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (i6 != 0) {
                za4 = AbstractC0143Bj0.J;
            } else {
                za4 = za3;
            }
            if (i8 != 0) {
                c8427vM3 = null;
            } else {
                c8427vM3 = c8427vM2;
            }
            if (str != null) {
            }
            c8427vM4 = c8427vM3;
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                return;
            }
            return;
            bo1V2 = c7639sQ.v();
            if (bo1V2 != null) {
                bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
            }
        }
        i10 |= 196608;
        c8427vM2 = c8427vM;
        if ((374491 & i10) == 74898) {
            c2527Yh1 = C2527Yh1.b;
            if (i11 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (i6 != 0) {
                za4 = AbstractC0143Bj0.J;
            } else {
                za4 = za3;
            }
            if (i8 != 0) {
                c8427vM3 = null;
            } else {
                c8427vM3 = c8427vM2;
            }
            if (str != null) {
            }
            c8427vM4 = c8427vM3;
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
                return;
            }
            return;
        }
        c2527Yh1 = C2527Yh1.b;
        if (i11 != 0) {
            z5 = false;
        } else {
            z5 = z3;
        }
        if (i4 != 0) {
            z6 = false;
        } else {
            z6 = z4;
        }
        if (i6 != 0) {
            za4 = AbstractC0143Bj0.J;
        } else {
            za4 = za3;
        }
        if (i8 != 0) {
            c8427vM3 = null;
        } else {
            c8427vM3 = c8427vM2;
        }
        if (str != null) {
        }
        c8427vM4 = c8427vM3;
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9353yo0(str, c2527Yh1, z5, z6, za4, c8427vM4, i, i2, 0);
            return;
        }
        return;
        bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C9353yo0(str, interfaceC3170bi2, z7, z8, za5, c8427vM5, i, i2, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x0149  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final void i(C6986pz0 c6986pz0, String str, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, C4264fo0 c4264fo0, long j, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        C4264fo0 c4264fo1;
        long j2;
        int i4;
        long j3;
        InterfaceC3170bi1 interfaceC3170bi2;
        C4264fo0 c4264fo2;
        long j4;
        InterfaceC3170bi1 interfaceC3170bi3;
        BO1 bo1V;
        c7639sQ.d0(-1245328193);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        int i5 = i3 | 24576;
        int i6 = i2 & 32;
        if (i6 == 0) {
            if ((458752 & i) == 0) {
                c4264fo1 = c4264fo0;
                i5 |= c7639sQ.g(c4264fo1) ? 131072 : 65536;
            }
            if ((3670016 & i) == 0) {
                if ((i2 & 64) == 0) {
                    j2 = j;
                    int i7 = c7639sQ.f(j2) ? 1048576 : 524288;
                    i5 |= i7;
                } else {
                    j2 = j;
                }
                i5 |= i7;
            } else {
                j2 = j;
            }
            if ((2995931 & i5) == 599186 || !c7639sQ.F()) {
                c7639sQ.X();
                if ((i & 1) != 0 || c7639sQ.D()) {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    if (i6 != 0) {
                        c4264fo1 = AbstractC4532go0.q;
                    }
                    if ((i2 & 64) != 0) {
                        i4 = i5 & (-3670017);
                        j3 = C0247Cj0.j;
                    } else {
                        i4 = i5;
                        j3 = j2;
                    }
                    interfaceC3170bi2 = c2527Yh1;
                } else {
                    c7639sQ.V();
                    if ((i2 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    interfaceC3170bi2 = interfaceC3170bi1;
                    c4264fo1 = c4264fo1;
                    i4 = i5;
                    j3 = j2;
                }
                c7639sQ.s();
                float f = 16;
                float f2 = 12;
                Bb3.e(interfaceC0035Ai0, c4264fo1, d.h(d.d(interfaceC3170bi2, 1.0f), AbstractC0039Aj0.m1, 0.0f, 2), false, false, null, null, new C2175Ux1(f, f2, f, f2), ZF2.m(248426201, c7639sQ, new C9621zo0(c6986pz0, str, str2, j3)), c7639sQ, ((i4 >> 9) & 14) | 113246208 | ((i4 >> 12) & 112), 120);
                c4264fo2 = c4264fo1;
                j4 = j3;
                interfaceC3170bi3 = interfaceC3170bi2;
            } else {
                c7639sQ.V();
                j4 = j2;
                interfaceC3170bi3 = interfaceC3170bi1;
                c4264fo2 = c4264fo1;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0059Ao0(c6986pz0, str, str2, interfaceC0035Ai0, interfaceC3170bi3, c4264fo2, j4, i, i2);
            }
        }
        i5 = 221184 | i3;
        c4264fo1 = c4264fo0;
        if ((3670016 & i) == 0) {
            if ((i2 & 64) == 0) {
                j2 = j;
                if (c7639sQ.f(j2)) {
                }
                i5 |= i7;
            } else {
                j2 = j;
            }
            i5 |= i7;
        } else {
            j2 = j;
        }
        if ((2995931 & i5) == 599186) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                C2527Yh1 c2527Yh2 = C2527Yh1.b;
                if (i6 != 0) {
                    c4264fo1 = AbstractC4532go0.q;
                }
                if ((i2 & 64) != 0) {
                    i4 = i5 & (-3670017);
                    j3 = C0247Cj0.j;
                } else {
                    i4 = i5;
                    j3 = j2;
                }
                interfaceC3170bi2 = c2527Yh2;
            } else {
                C2527Yh1 c2527Yh3 = C2527Yh1.b;
                if (i6 != 0) {
                    c4264fo1 = AbstractC4532go0.q;
                }
                if ((i2 & 64) != 0) {
                    i4 = i5 & (-3670017);
                    j3 = C0247Cj0.j;
                } else {
                    i4 = i5;
                    j3 = j2;
                }
                interfaceC3170bi2 = c2527Yh3;
            }
            c7639sQ.s();
            float f3 = 16;
            float f4 = 12;
            Bb3.e(interfaceC0035Ai0, c4264fo1, d.h(d.d(interfaceC3170bi2, 1.0f), AbstractC0039Aj0.m1, 0.0f, 2), false, false, null, null, new C2175Ux1(f3, f4, f3, f4), ZF2.m(248426201, c7639sQ, new C9621zo0(c6986pz0, str, str2, j3)), c7639sQ, ((i4 >> 9) & 14) | 113246208 | ((i4 >> 12) & 112), 120);
            c4264fo2 = c4264fo1;
            j4 = j3;
            interfaceC3170bi3 = interfaceC3170bi2;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                C2527Yh1 c2527Yh4 = C2527Yh1.b;
                if (i6 != 0) {
                    c4264fo1 = AbstractC4532go0.q;
                }
                if ((i2 & 64) != 0) {
                    i4 = i5 & (-3670017);
                    j3 = C0247Cj0.j;
                } else {
                    i4 = i5;
                    j3 = j2;
                }
                interfaceC3170bi2 = c2527Yh4;
            } else {
                C2527Yh1 c2527Yh5 = C2527Yh1.b;
                if (i6 != 0) {
                    c4264fo1 = AbstractC4532go0.q;
                }
                if ((i2 & 64) != 0) {
                    i4 = i5 & (-3670017);
                    j3 = C0247Cj0.j;
                } else {
                    i4 = i5;
                    j3 = j2;
                }
                interfaceC3170bi2 = c2527Yh5;
            }
            c7639sQ.s();
            float f5 = 16;
            float f6 = 12;
            Bb3.e(interfaceC0035Ai0, c4264fo1, d.h(d.d(interfaceC3170bi2, 1.0f), AbstractC0039Aj0.m1, 0.0f, 2), false, false, null, null, new C2175Ux1(f5, f6, f5, f6), ZF2.m(248426201, c7639sQ, new C9621zo0(c6986pz0, str, str2, j3)), c7639sQ, ((i4 >> 9) & 14) | 113246208 | ((i4 >> 12) & 112), 120);
            c4264fo2 = c4264fo1;
            j4 = j3;
            interfaceC3170bi3 = interfaceC3170bi2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0059Ao0(c6986pz0, str, str2, interfaceC0035Ai0, interfaceC3170bi3, c4264fo2, j4, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0204  */
    /* JADX WARN: Code duplicated, block: B:102:0x0224  */
    /* JADX WARN: Code duplicated, block: B:104:0x022b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0231  */
    /* JADX WARN: Code duplicated, block: B:108:0x023e  */
    /* JADX WARN: Code duplicated, block: B:110:0x024c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0265  */
    /* JADX WARN: Code duplicated, block: B:114:0x0269  */
    /* JADX WARN: Code duplicated, block: B:118:0x027e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0298  */
    /* JADX WARN: Code duplicated, block: B:124:0x02af  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x0101  */
    /* JADX WARN: Code duplicated, block: B:72:0x0108  */
    /* JADX WARN: Code duplicated, block: B:73:0x010c  */
    /* JADX WARN: Code duplicated, block: B:76:0x011f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0130  */
    /* JADX WARN: Code duplicated, block: B:83:0x013e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0141  */
    /* JADX WARN: Code duplicated, block: B:87:0x0192  */
    /* JADX WARN: Code duplicated, block: B:89:0x0199  */
    /* JADX WARN: Code duplicated, block: B:90:0x019f  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bc  */
    public static final void j(String str, String str2, long j, boolean z, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        InterfaceC0555Fi0 interfaceC0555Fi1;
        C2527Yh1 c2527Yh1;
        InterfaceC0555Fi0 interfaceC0555Fi2;
        int i4;
        float f;
        long j2;
        C1309Mp c1309Mp;
        C3118bX1 c3118bX1B;
        int i5;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        boolean z2;
        MP mp;
        MP mp2;
        MP mp3;
        C4643hD0 c4643hD1;
        MP mp4;
        C3653dX1 c3653dX1;
        long j3;
        int i6;
        C4643hD0 c4643hD2;
        InterfaceC0555Fi0 interfaceC0555Fi3;
        MM mmA;
        int i7;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        C4643hD0 c4643hD3;
        MP mp5;
        C4643hD0 c4643hD4;
        MP mp6;
        C2527Yh1 c2527Yh2;
        boolean z3;
        InterfaceC0555Fi0 interfaceC0555Fi4;
        InterfaceC3170bi1 interfaceC3170bi2;
        int i8;
        C3118bX1 c3118bX1B2;
        int i9;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        BO1 bo1V;
        c7639sQ.d0(1981127526);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= c7639sQ.h(z) ? 2048 : 1024;
        }
        int i10 = i3 | 24576;
        if ((458752 & i) == 0) {
            i10 |= c7639sQ.i(interfaceC0659Gi0) ? 131072 : 65536;
        }
        int i11 = i2 & 64;
        if (i11 == 0) {
            if ((3670016 & i) == 0) {
                interfaceC0555Fi1 = interfaceC0555Fi0;
                i10 |= c7639sQ.i(interfaceC0555Fi1) ? 1048576 : 524288;
            }
            if ((2995931 & i10) == 599186 || !c7639sQ.F()) {
                c2527Yh1 = C2527Yh1.b;
                if (i11 != 0) {
                    interfaceC0555Fi2 = null;
                } else {
                    interfaceC0555Fi2 = interfaceC0555Fi1;
                }
                QW1 qw1B = RW1.b(AbstractC0039Aj0.t1);
                i4 = i10;
                InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(d.d(c2527Yh1, 1.0f), C0247Cj0.b, qw1B);
                if (z) {
                    f = AbstractC0039Aj0.u1;
                } else {
                    f = 1;
                }
                if (z) {
                    j2 = C0247Cj0.q;
                } else {
                    j2 = C0247Cj0.g;
                }
                float f2 = 10;
                InterfaceC3170bi1 interfaceC3170bi1N = a.n(C4401gJ2.b(f, j2, interfaceC3170bi1B, qw1B), f2, 8);
                c1309Mp = C8289uq0.Y;
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f2), c1309Mp, c7639sQ, 54);
                i5 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z2 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, c3118bX1B);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    c4643hD1 = c4643hD0;
                } else {
                    c4643hD1 = c4643hD0;
                    if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                    }
                    mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    c3653dX1 = C3653dX1.a;
                    if (z) {
                        j3 = C0247Cj0.q;
                    } else {
                        j3 = C0247Cj0.h;
                    }
                    i6 = i4 >> 3;
                    c4643hD2 = c4643hD1;
                    interfaceC0555Fi3 = interfaceC0555Fi2;
                    AbstractC6349nb3.a(str, j, j3, EnumC2550Yn0.S, null, null, c7639sQ, (i4 & 14) | 3072 | (i6 & 112), 48);
                    InterfaceC3170bi1 interfaceC3170bi1A = c3653dX1.a(true);
                    mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ, 6);
                    i7 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
                    if (z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c4643hD3 = c4643hD2;
                        c7639sQ.m(c4643hD3);
                    } else {
                        c4643hD3 = c4643hD2;
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, mmA);
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O && AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                        mp5 = mp3;
                    } else {
                        mp5 = mp3;
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    c4643hD4 = c4643hD3;
                    mp6 = mp5;
                    DA2.b(str2, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.r, c7639sQ, i6 & 14, 1575984, 55290);
                    c7639sQ.b0(-851882680);
                    if (interfaceC0659Gi0 != null) {
                        i8 = ((i4 >> 6) & 7168) | 432;
                        c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(6), c1309Mp, c7639sQ, 54);
                        i9 = c7639sQ.P;
                        ab1N3 = c7639sQ.n();
                        c2527Yh2 = c2527Yh1;
                        interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                        if (z2) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD4);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, c3118bX1B2);
                        Ve3.g(c7639sQ, mp2, ab1N3);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                            AbstractC6494o8.n(i9, c7639sQ, i9, mp6);
                        }
                        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                        interfaceC0659Gi0.i(c3653dX1, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                        z3 = true;
                        c7639sQ.r(true);
                    } else {
                        c2527Yh2 = c2527Yh1;
                        z3 = true;
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(z3);
                    c7639sQ.b0(1908392522);
                    if (interfaceC0555Fi3 != null) {
                        interfaceC0555Fi3.j(c7639sQ, Integer.valueOf((i4 >> 18) & 14));
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                    interfaceC0555Fi4 = interfaceC0555Fi3;
                    interfaceC3170bi2 = c2527Yh2;
                }
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c3653dX1 = C3653dX1.a;
                if (z) {
                    j3 = C0247Cj0.q;
                } else {
                    j3 = C0247Cj0.h;
                }
                i6 = i4 >> 3;
                c4643hD2 = c4643hD1;
                interfaceC0555Fi3 = interfaceC0555Fi2;
                AbstractC6349nb3.a(str, j, j3, EnumC2550Yn0.S, null, null, c7639sQ, (i4 & 14) | 3072 | (i6 & 112), 48);
                InterfaceC3170bi1 interfaceC3170bi1A2 = c3653dX1.a(true);
                mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ, 6);
                i7 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A2);
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c4643hD3 = c4643hD2;
                    c7639sQ.m(c4643hD3);
                } else {
                    c4643hD3 = c4643hD2;
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, mmA);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O) {
                    mp5 = mp3;
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
                } else {
                    mp5 = mp3;
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                c4643hD4 = c4643hD3;
                mp6 = mp5;
                DA2.b(str2, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.r, c7639sQ, i6 & 14, 1575984, 55290);
                c7639sQ.b0(-851882680);
                if (interfaceC0659Gi0 != null) {
                    i8 = ((i4 >> 6) & 7168) | 432;
                    c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(6), c1309Mp, c7639sQ, 54);
                    i9 = c7639sQ.P;
                    ab1N3 = c7639sQ.n();
                    c2527Yh2 = c2527Yh1;
                    interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                    if (z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD4);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, c3118bX1B2);
                    Ve3.g(c7639sQ, mp2, ab1N3);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp6);
                    } else {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp6);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                    interfaceC0659Gi0.i(c3653dX1, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                    z3 = true;
                    c7639sQ.r(true);
                } else {
                    c2527Yh2 = c2527Yh1;
                    z3 = true;
                }
                c7639sQ.r(false);
                c7639sQ.r(z3);
                c7639sQ.b0(1908392522);
                if (interfaceC0555Fi3 != null) {
                    interfaceC0555Fi3.j(c7639sQ, Integer.valueOf((i4 >> 18) & 14));
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                interfaceC0555Fi4 = interfaceC0555Fi3;
                interfaceC3170bi2 = c2527Yh2;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                interfaceC0555Fi4 = interfaceC0555Fi1;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0163Bo0(str, str2, j, z, interfaceC3170bi2, interfaceC0659Gi0, interfaceC0555Fi4, i, i2);
            }
        }
        i10 |= 1572864;
        interfaceC0555Fi1 = interfaceC0555Fi0;
        if ((2995931 & i10) == 599186) {
            c2527Yh1 = C2527Yh1.b;
            if (i11 != 0) {
                interfaceC0555Fi2 = null;
            } else {
                interfaceC0555Fi2 = interfaceC0555Fi1;
            }
            QW1 qw1B2 = RW1.b(AbstractC0039Aj0.t1);
            i4 = i10;
            InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(d.d(c2527Yh1, 1.0f), C0247Cj0.b, qw1B2);
            if (z) {
                f = AbstractC0039Aj0.u1;
            } else {
                f = 1;
            }
            if (z) {
                j2 = C0247Cj0.q;
            } else {
                j2 = C0247Cj0.g;
            }
            float f3 = 10;
            InterfaceC3170bi1 interfaceC3170bi1N2 = a.n(C4401gJ2.b(f, j2, interfaceC3170bi1B2, qw1B2), f3, 8);
            c1309Mp = C8289uq0.Y;
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f3), c1309Mp, c7639sQ, 54);
            i5 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N2);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z2 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O) {
                c4643hD1 = c4643hD0;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c3653dX1 = C3653dX1.a;
                if (z) {
                    j3 = C0247Cj0.q;
                } else {
                    j3 = C0247Cj0.h;
                }
                i6 = i4 >> 3;
                c4643hD2 = c4643hD1;
                interfaceC0555Fi3 = interfaceC0555Fi2;
                AbstractC6349nb3.a(str, j, j3, EnumC2550Yn0.S, null, null, c7639sQ, (i4 & 14) | 3072 | (i6 & 112), 48);
                InterfaceC3170bi1 interfaceC3170bi1A3 = c3653dX1.a(true);
                mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ, 6);
                i7 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A3);
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c4643hD3 = c4643hD2;
                    c7639sQ.m(c4643hD3);
                } else {
                    c4643hD3 = c4643hD2;
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, mmA);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O) {
                    mp5 = mp3;
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
                } else {
                    mp5 = mp3;
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                c4643hD4 = c4643hD3;
                mp6 = mp5;
                DA2.b(str2, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.r, c7639sQ, i6 & 14, 1575984, 55290);
                c7639sQ.b0(-851882680);
                if (interfaceC0659Gi0 != null) {
                    i8 = ((i4 >> 6) & 7168) | 432;
                    c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(6), c1309Mp, c7639sQ, 54);
                    i9 = c7639sQ.P;
                    ab1N3 = c7639sQ.n();
                    c2527Yh2 = c2527Yh1;
                    interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                    if (z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD4);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, c3118bX1B2);
                    Ve3.g(c7639sQ, mp2, ab1N3);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp6);
                    } else {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp6);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                    interfaceC0659Gi0.i(c3653dX1, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                    z3 = true;
                    c7639sQ.r(true);
                } else {
                    c2527Yh2 = c2527Yh1;
                    z3 = true;
                }
                c7639sQ.r(false);
                c7639sQ.r(z3);
                c7639sQ.b0(1908392522);
                if (interfaceC0555Fi3 != null) {
                    interfaceC0555Fi3.j(c7639sQ, Integer.valueOf((i4 >> 18) & 14));
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                interfaceC0555Fi4 = interfaceC0555Fi3;
                interfaceC3170bi2 = c2527Yh2;
            } else {
                c4643hD1 = c4643hD0;
            }
            AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            c3653dX1 = C3653dX1.a;
            if (z) {
                j3 = C0247Cj0.q;
            } else {
                j3 = C0247Cj0.h;
            }
            i6 = i4 >> 3;
            c4643hD2 = c4643hD1;
            interfaceC0555Fi3 = interfaceC0555Fi2;
            AbstractC6349nb3.a(str, j, j3, EnumC2550Yn0.S, null, null, c7639sQ, (i4 & 14) | 3072 | (i6 & 112), 48);
            InterfaceC3170bi1 interfaceC3170bi1A4 = c3653dX1.a(true);
            mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ, 6);
            i7 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A4);
            if (z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c4643hD3 = c4643hD2;
                c7639sQ.m(c4643hD3);
            } else {
                c4643hD3 = c4643hD2;
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O) {
                mp5 = mp3;
                AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
            } else {
                mp5 = mp3;
                AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            c4643hD4 = c4643hD3;
            mp6 = mp5;
            DA2.b(str2, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.r, c7639sQ, i6 & 14, 1575984, 55290);
            c7639sQ.b0(-851882680);
            if (interfaceC0659Gi0 != null) {
                i8 = ((i4 >> 6) & 7168) | 432;
                c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(6), c1309Mp, c7639sQ, 54);
                i9 = c7639sQ.P;
                ab1N3 = c7639sQ.n();
                c2527Yh2 = c2527Yh1;
                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD4);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, c3118bX1B2);
                Ve3.g(c7639sQ, mp2, ab1N3);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp6);
                } else {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp6);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                interfaceC0659Gi0.i(c3653dX1, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                z3 = true;
                c7639sQ.r(true);
            } else {
                c2527Yh2 = c2527Yh1;
                z3 = true;
            }
            c7639sQ.r(false);
            c7639sQ.r(z3);
            c7639sQ.b0(1908392522);
            if (interfaceC0555Fi3 != null) {
                interfaceC0555Fi3.j(c7639sQ, Integer.valueOf((i4 >> 18) & 14));
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            interfaceC0555Fi4 = interfaceC0555Fi3;
            interfaceC3170bi2 = c2527Yh2;
        } else {
            c2527Yh1 = C2527Yh1.b;
            if (i11 != 0) {
                interfaceC0555Fi2 = null;
            } else {
                interfaceC0555Fi2 = interfaceC0555Fi1;
            }
            QW1 qw1B3 = RW1.b(AbstractC0039Aj0.t1);
            i4 = i10;
            InterfaceC3170bi1 interfaceC3170bi1B3 = androidx.compose.foundation.a.b(d.d(c2527Yh1, 1.0f), C0247Cj0.b, qw1B3);
            if (z) {
                f = AbstractC0039Aj0.u1;
            } else {
                f = 1;
            }
            if (z) {
                j2 = C0247Cj0.q;
            } else {
                j2 = C0247Cj0.g;
            }
            float f4 = 10;
            InterfaceC3170bi1 interfaceC3170bi1N3 = a.n(C4401gJ2.b(f, j2, interfaceC3170bi1B3, qw1B3), f4, 8);
            c1309Mp = C8289uq0.Y;
            c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f4), c1309Mp, c7639sQ, 54);
            i5 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N3);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z2 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O) {
                c4643hD1 = c4643hD0;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                c3653dX1 = C3653dX1.a;
                if (z) {
                    j3 = C0247Cj0.q;
                } else {
                    j3 = C0247Cj0.h;
                }
                i6 = i4 >> 3;
                c4643hD2 = c4643hD1;
                interfaceC0555Fi3 = interfaceC0555Fi2;
                AbstractC6349nb3.a(str, j, j3, EnumC2550Yn0.S, null, null, c7639sQ, (i4 & 14) | 3072 | (i6 & 112), 48);
                InterfaceC3170bi1 interfaceC3170bi1A5 = c3653dX1.a(true);
                mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ, 6);
                i7 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A5);
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c4643hD3 = c4643hD2;
                    c7639sQ.m(c4643hD3);
                } else {
                    c4643hD3 = c4643hD2;
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, mmA);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O) {
                    mp5 = mp3;
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
                } else {
                    mp5 = mp3;
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                c4643hD4 = c4643hD3;
                mp6 = mp5;
                DA2.b(str2, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.r, c7639sQ, i6 & 14, 1575984, 55290);
                c7639sQ.b0(-851882680);
                if (interfaceC0659Gi0 != null) {
                    i8 = ((i4 >> 6) & 7168) | 432;
                    c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(6), c1309Mp, c7639sQ, 54);
                    i9 = c7639sQ.P;
                    ab1N3 = c7639sQ.n();
                    c2527Yh2 = c2527Yh1;
                    interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                    if (z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD4);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, c3118bX1B2);
                    Ve3.g(c7639sQ, mp2, ab1N3);
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp6);
                    } else {
                        AbstractC6494o8.n(i9, c7639sQ, i9, mp6);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                    interfaceC0659Gi0.i(c3653dX1, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                    z3 = true;
                    c7639sQ.r(true);
                } else {
                    c2527Yh2 = c2527Yh1;
                    z3 = true;
                }
                c7639sQ.r(false);
                c7639sQ.r(z3);
                c7639sQ.b0(1908392522);
                if (interfaceC0555Fi3 != null) {
                    interfaceC0555Fi3.j(c7639sQ, Integer.valueOf((i4 >> 18) & 14));
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                interfaceC0555Fi4 = interfaceC0555Fi3;
                interfaceC3170bi2 = c2527Yh2;
            } else {
                c4643hD1 = c4643hD0;
            }
            AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            c3653dX1 = C3653dX1.a;
            if (z) {
                j3 = C0247Cj0.q;
            } else {
                j3 = C0247Cj0.h;
            }
            i6 = i4 >> 3;
            c4643hD2 = c4643hD1;
            interfaceC0555Fi3 = interfaceC0555Fi2;
            AbstractC6349nb3.a(str, j, j3, EnumC2550Yn0.S, null, null, c7639sQ, (i4 & 14) | 3072 | (i6 & 112), 48);
            InterfaceC3170bi1 interfaceC3170bi1A6 = c3653dX1.a(true);
            mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ, 6);
            i7 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A6);
            if (z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c4643hD3 = c4643hD2;
                c7639sQ.m(c4643hD3);
            } else {
                c4643hD3 = c4643hD2;
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O) {
                mp5 = mp3;
                AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
            } else {
                mp5 = mp3;
                AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            c4643hD4 = c4643hD3;
            mp6 = mp5;
            DA2.b(str2, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.r, c7639sQ, i6 & 14, 1575984, 55290);
            c7639sQ.b0(-851882680);
            if (interfaceC0659Gi0 != null) {
                i8 = ((i4 >> 6) & 7168) | 432;
                c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(6), c1309Mp, c7639sQ, 54);
                i9 = c7639sQ.P;
                ab1N3 = c7639sQ.n();
                c2527Yh2 = c2527Yh1;
                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD4);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, c3118bX1B2);
                Ve3.g(c7639sQ, mp2, ab1N3);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp6);
                } else {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp6);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                interfaceC0659Gi0.i(c3653dX1, c7639sQ, Integer.valueOf(((i8 >> 6) & 112) | 6));
                z3 = true;
                c7639sQ.r(true);
            } else {
                c2527Yh2 = c2527Yh1;
                z3 = true;
            }
            c7639sQ.r(false);
            c7639sQ.r(z3);
            c7639sQ.b0(1908392522);
            if (interfaceC0555Fi3 != null) {
                interfaceC0555Fi3.j(c7639sQ, Integer.valueOf((i4 >> 18) & 14));
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            interfaceC0555Fi4 = interfaceC0555Fi3;
            interfaceC3170bi2 = c2527Yh2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0163Bo0(str, str2, j, z, interfaceC3170bi2, interfaceC0659Gi0, interfaceC0555Fi4, i, i2);
        }
    }

    public static final void k(float f, int i, int i2, long j, C7639sQ c7639sQ, InterfaceC3170bi1 interfaceC3170bi1) {
        int i3;
        long j2;
        long j3;
        int i4;
        InterfaceC3170bi1 interfaceC3170bi2;
        long j4;
        c7639sQ.d0(2116209);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.d(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | 48;
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0) {
                j2 = j;
                int i6 = c7639sQ.f(j2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                i5 |= i6;
            } else {
                j2 = j;
            }
            i5 |= i6;
        } else {
            j2 = j;
        }
        if ((i5 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
            j4 = j2;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                if ((i2 & 4) != 0) {
                    j2 = C0247Cj0.q;
                    i5 &= -897;
                }
                j3 = j2;
                i4 = i5;
                interfaceC3170bi2 = c2527Yh1;
            } else {
                c7639sQ.V();
                if ((i2 & 4) != 0) {
                    i5 &= -897;
                }
                j3 = j2;
                i4 = i5;
                interfaceC3170bi2 = interfaceC3170bi1;
            }
            c7639sQ.s();
            c7639sQ.b0(-2005645184);
            boolean z = (i4 & 14) == 4;
            Object objQ = c7639sQ.Q();
            if (z || objQ == C6300nQ.a) {
                objQ = new C0267Co0(f, 0);
                c7639sQ.l0(objQ);
            }
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ;
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(interfaceC3170bi2, 1.0f);
            float f2 = AbstractC0039Aj0.z1;
            AbstractC3341cM1.b(interfaceC0035Ai0, AbstractC7183qh3.a(d.f(interfaceC3170bi1D, f2), RW1.b(f2 / 2)), j3, C0247Cj0.c, 0, 0.0f, null, c7639sQ, i4 & 896, 112);
            j4 = j3;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C00(f, interfaceC3170bi2, j4, i, i2);
        }
    }

    public static final void l(int i, C7639sQ c7639sQ, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, String str, String str2) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-1381147890);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2 | 3072;
        if ((i3 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            QW1 qw1B = RW1.b(AbstractC0039Aj0.q);
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(AbstractC7183qh3.a(d.d(c2527Yh1, 1.0f), qw1B), C0247Cj0.b, AbstractC5416k63.a);
            float f = AbstractC0039Aj0.r;
            long j = C0247Cj0.q;
            float f2 = 12;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(C4401gJ2.b(f, j, interfaceC3170bi1B, qw1B), false, null, new C6058mW1(0), interfaceC0035Ai0, 3), 14, f2);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f2), C8289uq0.Y, c7639sQ, 54);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(d.l(c2527Yh1, AbstractC0039Aj0.x1), j, RW1.a);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C0453Ei2 c0453Ei2 = C0787Ho0.a;
            AbstractC3760dw0.a((C6986pz0) C0787Ho0.c.getValue(), null, d.l(c2527Yh1, AbstractC0039Aj0.y1), C0247Cj0.s, c7639sQ, 432, 0);
            c7639sQ.r(true);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ, 6);
            int i6 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            DA2.b(str, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.t, c7639sQ, i3 & 14, 1572864, 65530);
            c7639sQ.b0(178616668);
            if (str2 != null && !AbstractC8011tn2.o(str2)) {
                DA2.b(str2, null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.M, c7639sQ, (i3 >> 3) & 14, 1572864, 65530);
            }
            AbstractC9355yo2.l(c7639sQ, false, true, true);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0371Do0(str, str2, interfaceC0035Ai0, interfaceC3170bi2, i);
        }
    }

    public static final void m(boolean z, long j, InterfaceC3170bi1 interfaceC3170bi1, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1595484109);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(jn) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            QW1 qw1B = RW1.b(AbstractC0039Aj0.t1);
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1, C0247Cj0.b, qw1B);
            InterfaceC3170bi1 interfaceC3170bi1B2 = C2527Yh1.b;
            if (z) {
                interfaceC3170bi1B2 = androidx.compose.foundation.a.b(interfaceC3170bi1B2, C8427vM.b(0.22f, j), qw1B);
            }
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(C4401gJ2.b(z ? AbstractC0039Aj0.u1 : 1, z ? j : C0247Cj0.g, interfaceC3170bi1B.k(interfaceC3170bi1B2), qw1B), 6, 8);
            int i3 = (i2 & 7168) | 432;
            MM mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.b0, c7639sQ, 54);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            jn.i(NM.a, c7639sQ, Integer.valueOf(((i3 >> 6) & 112) | 6));
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0475Eo0(z, j, interfaceC3170bi1, jn, i);
        }
    }

    public static final void n(long j, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-528595490);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (((i2 | 48) & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            interfaceC3170bi1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(interfaceC3170bi1, AbstractC0039Aj0.v1);
            QW1 qw1 = RW1.a;
            AbstractC1837Rr.a(C4401gJ2.b(1, C0247Cj0.B, androidx.compose.foundation.a.b(interfaceC3170bi1L, j, qw1), qw1), c7639sQ, 0);
        }
        InterfaceC3170bi1 interfaceC3170bi2 = interfaceC3170bi1;
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0579Fo0(j, interfaceC3170bi2, i, 0);
        }
    }

    public static final void o(InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-925465371);
        if (((i | 6) & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            interfaceC3170bi1 = C2527Yh1.b;
            AbstractC3341cM1.a(d.l(interfaceC3170bi1, 18), C0247Cj0.q, 2, C0247Cj0.g, 0, c7639sQ, 384, 16);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1733Qr(interfaceC3170bi1, i, 1);
        }
    }

    public static final void p(InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-1027458976);
        if (((i | 6) & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            interfaceC3170bi2 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(d.d(interfaceC3170bi2, 1.0f), 0.0f, 24, 1);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i2 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC3341cM1.a(null, C0247Cj0.q, 0.0f, C0247Cj0.g, 0, c7639sQ, 0, 21);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1733Qr(interfaceC3170bi2, i, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0119  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static final void q(String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, C6986pz0 c6986pz0, boolean z, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        C6986pz0 c6986pz1;
        boolean z2;
        boolean z3;
        InterfaceC3170bi1 interfaceC3170bi2;
        boolean z4;
        InterfaceC3170bi1 interfaceC3170bi3;
        C6986pz0 c6986pz2;
        BO1 bo1V;
        int i4 = 1;
        c7639sQ.d0(-1831110088);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        int i5 = i3 | 384;
        if ((i & 7168) == 0) {
            if ((i2 & 8) == 0) {
                c6986pz1 = c6986pz0;
                int i6 = c7639sQ.g(c6986pz1) ? 2048 : 1024;
                i5 |= i6;
            } else {
                c6986pz1 = c6986pz0;
            }
            i5 |= i6;
        } else {
            c6986pz1 = c6986pz0;
        }
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((57344 & i) == 0) {
                z2 = z;
                i5 |= c7639sQ.h(z2) ? 16384 : 8192;
            }
            if ((46811 & i5) == 9362 || !c7639sQ.F()) {
                c7639sQ.X();
                if ((i & 1) != 0 || c7639sQ.D()) {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    if ((i2 & 8) != 0) {
                        C0453Ei2 c0453Ei2 = C0787Ho0.a;
                        c6986pz1 = (C6986pz0) C0787Ho0.c.getValue();
                        i5 &= -7169;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    interfaceC3170bi2 = c2527Yh1;
                } else {
                    c7639sQ.V();
                    if ((i2 & 8) != 0) {
                        i5 &= -7169;
                    }
                    interfaceC3170bi2 = interfaceC3170bi1;
                    c6986pz1 = c6986pz1;
                    z3 = z2;
                }
                c7639sQ.s();
                float f = 16;
                float f2 = 8;
                int i8 = i5 >> 3;
                Bb3.e(interfaceC0035Ai0, AbstractC4532go0.a, d.h(d.d(interfaceC3170bi2, 1.0f), AbstractC0039Aj0.H, 0.0f, 2), z3, false, null, null, new C2175Ux1(f, f2, f, f2), ZF2.m(528649938, c7639sQ, new C8281uo0(i4, c6986pz1, str)), c7639sQ, (i8 & 14) | 113246256 | (i8 & 7168), 112);
                z4 = z3;
                interfaceC3170bi3 = interfaceC3170bi2;
                c6986pz2 = c6986pz1;
            } else {
                c7639sQ.V();
                interfaceC3170bi3 = interfaceC3170bi1;
                c6986pz2 = c6986pz1;
                z4 = z2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0962Jg(str, interfaceC0035Ai0, interfaceC3170bi3, c6986pz2, z4, i, i2);
            }
        }
        i5 |= 24576;
        z2 = z;
        if ((46811 & i5) == 9362) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                C2527Yh1 c2527Yh2 = C2527Yh1.b;
                if ((i2 & 8) != 0) {
                    C0453Ei2 c0453Ei3 = C0787Ho0.a;
                    c6986pz1 = (C6986pz0) C0787Ho0.c.getValue();
                    i5 &= -7169;
                }
                if (i7 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                interfaceC3170bi2 = c2527Yh2;
            } else {
                C2527Yh1 c2527Yh3 = C2527Yh1.b;
                if ((i2 & 8) != 0) {
                    C0453Ei2 c0453Ei4 = C0787Ho0.a;
                    c6986pz1 = (C6986pz0) C0787Ho0.c.getValue();
                    i5 &= -7169;
                }
                if (i7 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                interfaceC3170bi2 = c2527Yh3;
            }
            c7639sQ.s();
            float f3 = 16;
            float f4 = 8;
            int i9 = i5 >> 3;
            Bb3.e(interfaceC0035Ai0, AbstractC4532go0.a, d.h(d.d(interfaceC3170bi2, 1.0f), AbstractC0039Aj0.H, 0.0f, 2), z3, false, null, null, new C2175Ux1(f3, f4, f3, f4), ZF2.m(528649938, c7639sQ, new C8281uo0(i4, c6986pz1, str)), c7639sQ, (i9 & 14) | 113246256 | (i9 & 7168), 112);
            z4 = z3;
            interfaceC3170bi3 = interfaceC3170bi2;
            c6986pz2 = c6986pz1;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                C2527Yh1 c2527Yh4 = C2527Yh1.b;
                if ((i2 & 8) != 0) {
                    C0453Ei2 c0453Ei5 = C0787Ho0.a;
                    c6986pz1 = (C6986pz0) C0787Ho0.c.getValue();
                    i5 &= -7169;
                }
                if (i7 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                interfaceC3170bi2 = c2527Yh4;
            } else {
                C2527Yh1 c2527Yh5 = C2527Yh1.b;
                if ((i2 & 8) != 0) {
                    C0453Ei2 c0453Ei6 = C0787Ho0.a;
                    c6986pz1 = (C6986pz0) C0787Ho0.c.getValue();
                    i5 &= -7169;
                }
                if (i7 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                interfaceC3170bi2 = c2527Yh5;
            }
            c7639sQ.s();
            float f5 = 16;
            float f6 = 8;
            int i10 = i5 >> 3;
            Bb3.e(interfaceC0035Ai0, AbstractC4532go0.a, d.h(d.d(interfaceC3170bi2, 1.0f), AbstractC0039Aj0.H, 0.0f, 2), z3, false, null, null, new C2175Ux1(f5, f6, f5, f6), ZF2.m(528649938, c7639sQ, new C8281uo0(i4, c6986pz1, str)), c7639sQ, (i10 & 14) | 113246256 | (i10 & 7168), 112);
            z4 = z3;
            interfaceC3170bi3 = interfaceC3170bi2;
            c6986pz2 = c6986pz1;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0962Jg(str, interfaceC0035Ai0, interfaceC3170bi3, c6986pz2, z4, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:82:0x0132  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void r(String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, C6986pz0 c6986pz0, C4264fo0 c4264fo0, boolean z, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        int i4;
        C6986pz0 c6986pz1;
        int i5;
        int i6;
        C4264fo0 c4264fo1;
        int i7;
        int i8;
        boolean z2;
        int i9;
        InterfaceC3170bi1 interfaceC3170bi3;
        C6986pz0 c6986pz2;
        C4264fo0 c4264fo2;
        boolean z3;
        C4264fo0 c4264fo3;
        boolean z4;
        InterfaceC3170bi1 interfaceC3170bi4;
        C6986pz0 c6986pz3;
        BO1 bo1V;
        c7639sQ.d0(-1093872469);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        int i10 = i2 & 4;
        if (i10 == 0) {
            if ((i & 896) == 0) {
                interfaceC3170bi2 = interfaceC3170bi1;
                i3 |= c7639sQ.g(interfaceC3170bi2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 7168) == 0) {
                    c6986pz1 = c6986pz0;
                    if (c7639sQ.g(c6986pz1)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((57344 & i) == 0) {
                        c4264fo1 = c4264fo0;
                        if (c7639sQ.g(c4264fo1)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((458752 & i) == 0) {
                            z2 = z;
                            if (c7639sQ.h(z2)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                        if ((374491 & i3) == 74898 || !c7639sQ.F()) {
                            if (i10 != 0) {
                                interfaceC3170bi3 = C2527Yh1.b;
                            } else {
                                interfaceC3170bi3 = interfaceC3170bi2;
                            }
                            if (i4 != 0) {
                                c6986pz2 = null;
                            } else {
                                c6986pz2 = c6986pz1;
                            }
                            if (i6 != 0) {
                                c4264fo2 = AbstractC4532go0.q;
                            } else {
                                c4264fo2 = c4264fo1;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            float f = 14;
                            float f2 = 8;
                            Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f, f2, f, f2), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                            c4264fo3 = c4264fo2;
                            z4 = z3;
                            interfaceC3170bi4 = interfaceC3170bi3;
                            c6986pz3 = c6986pz2;
                        } else {
                            c7639sQ.V();
                            interfaceC3170bi4 = interfaceC3170bi2;
                            c6986pz3 = c6986pz1;
                            c4264fo3 = c4264fo1;
                            z4 = z2;
                        }
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
                        }
                    }
                    i3 |= 196608;
                    z2 = z;
                    if ((374491 & i3) == 74898) {
                        if (i10 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i4 != 0) {
                            c6986pz2 = null;
                        } else {
                            c6986pz2 = c6986pz1;
                        }
                        if (i6 != 0) {
                            c4264fo2 = AbstractC4532go0.q;
                        } else {
                            c4264fo2 = c4264fo1;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        float f3 = 14;
                        float f4 = 8;
                        Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f3, f4, f3, f4), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                        c4264fo3 = c4264fo2;
                        z4 = z3;
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c6986pz3 = c6986pz2;
                    } else {
                        if (i10 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i4 != 0) {
                            c6986pz2 = null;
                        } else {
                            c6986pz2 = c6986pz1;
                        }
                        if (i6 != 0) {
                            c4264fo2 = AbstractC4532go0.q;
                        } else {
                            c4264fo2 = c4264fo1;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        float f5 = 14;
                        float f6 = 8;
                        Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f5, f6, f5, f6), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                        c4264fo3 = c4264fo2;
                        z4 = z3;
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c6986pz3 = c6986pz2;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
                    }
                }
                i3 |= 24576;
                c4264fo1 = c4264fo0;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((458752 & i) == 0) {
                        z2 = z;
                        if (c7639sQ.h(z2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((374491 & i3) == 74898) {
                        if (i10 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i4 != 0) {
                            c6986pz2 = null;
                        } else {
                            c6986pz2 = c6986pz1;
                        }
                        if (i6 != 0) {
                            c4264fo2 = AbstractC4532go0.q;
                        } else {
                            c4264fo2 = c4264fo1;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        float f7 = 14;
                        float f8 = 8;
                        Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f7, f8, f7, f8), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                        c4264fo3 = c4264fo2;
                        z4 = z3;
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c6986pz3 = c6986pz2;
                    } else {
                        if (i10 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i4 != 0) {
                            c6986pz2 = null;
                        } else {
                            c6986pz2 = c6986pz1;
                        }
                        if (i6 != 0) {
                            c4264fo2 = AbstractC4532go0.q;
                        } else {
                            c4264fo2 = c4264fo1;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        float f9 = 14;
                        float f10 = 8;
                        Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f9, f10, f9, f10), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                        c4264fo3 = c4264fo2;
                        z4 = z3;
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c6986pz3 = c6986pz2;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
                    }
                }
                i3 |= 196608;
                z2 = z;
                if ((374491 & i3) == 74898) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        c6986pz2 = null;
                    } else {
                        c6986pz2 = c6986pz1;
                    }
                    if (i6 != 0) {
                        c4264fo2 = AbstractC4532go0.q;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    float f11 = 14;
                    float f12 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f11, f12, f11, f12), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c4264fo3 = c4264fo2;
                    z4 = z3;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c6986pz3 = c6986pz2;
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        c6986pz2 = null;
                    } else {
                        c6986pz2 = c6986pz1;
                    }
                    if (i6 != 0) {
                        c4264fo2 = AbstractC4532go0.q;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    float f13 = 14;
                    float f14 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f13, f14, f13, f14), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c4264fo3 = c4264fo2;
                    z4 = z3;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c6986pz3 = c6986pz2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
                }
            }
            i3 |= 3072;
            c6986pz1 = c6986pz0;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((57344 & i) == 0) {
                    c4264fo1 = c4264fo0;
                    if (c7639sQ.g(c4264fo1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((458752 & i) == 0) {
                        z2 = z;
                        if (c7639sQ.h(z2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((374491 & i3) == 74898) {
                        if (i10 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i4 != 0) {
                            c6986pz2 = null;
                        } else {
                            c6986pz2 = c6986pz1;
                        }
                        if (i6 != 0) {
                            c4264fo2 = AbstractC4532go0.q;
                        } else {
                            c4264fo2 = c4264fo1;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        float f15 = 14;
                        float f16 = 8;
                        Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f15, f16, f15, f16), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                        c4264fo3 = c4264fo2;
                        z4 = z3;
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c6986pz3 = c6986pz2;
                    } else {
                        if (i10 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i4 != 0) {
                            c6986pz2 = null;
                        } else {
                            c6986pz2 = c6986pz1;
                        }
                        if (i6 != 0) {
                            c4264fo2 = AbstractC4532go0.q;
                        } else {
                            c4264fo2 = c4264fo1;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        float f17 = 14;
                        float f18 = 8;
                        Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f17, f18, f17, f18), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                        c4264fo3 = c4264fo2;
                        z4 = z3;
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c6986pz3 = c6986pz2;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
                    }
                }
                i3 |= 196608;
                z2 = z;
                if ((374491 & i3) == 74898) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        c6986pz2 = null;
                    } else {
                        c6986pz2 = c6986pz1;
                    }
                    if (i6 != 0) {
                        c4264fo2 = AbstractC4532go0.q;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    float f19 = 14;
                    float f110 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f19, f110, f19, f110), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c4264fo3 = c4264fo2;
                    z4 = z3;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c6986pz3 = c6986pz2;
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        c6986pz2 = null;
                    } else {
                        c6986pz2 = c6986pz1;
                    }
                    if (i6 != 0) {
                        c4264fo2 = AbstractC4532go0.q;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    float f111 = 14;
                    float f112 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f111, f112, f111, f112), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c4264fo3 = c4264fo2;
                    z4 = z3;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c6986pz3 = c6986pz2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
                }
            }
            i3 |= 24576;
            c4264fo1 = c4264fo0;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((458752 & i) == 0) {
                    z2 = z;
                    if (c7639sQ.h(z2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((374491 & i3) == 74898) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        c6986pz2 = null;
                    } else {
                        c6986pz2 = c6986pz1;
                    }
                    if (i6 != 0) {
                        c4264fo2 = AbstractC4532go0.q;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    float f113 = 14;
                    float f114 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f113, f114, f113, f114), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c4264fo3 = c4264fo2;
                    z4 = z3;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c6986pz3 = c6986pz2;
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        c6986pz2 = null;
                    } else {
                        c6986pz2 = c6986pz1;
                    }
                    if (i6 != 0) {
                        c4264fo2 = AbstractC4532go0.q;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    float f115 = 14;
                    float f116 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f115, f116, f115, f116), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c4264fo3 = c4264fo2;
                    z4 = z3;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c6986pz3 = c6986pz2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
                }
            }
            i3 |= 196608;
            z2 = z;
            if ((374491 & i3) == 74898) {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    c6986pz2 = null;
                } else {
                    c6986pz2 = c6986pz1;
                }
                if (i6 != 0) {
                    c4264fo2 = AbstractC4532go0.q;
                } else {
                    c4264fo2 = c4264fo1;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                float f117 = 14;
                float f118 = 8;
                Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f117, f118, f117, f118), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                c4264fo3 = c4264fo2;
                z4 = z3;
                interfaceC3170bi4 = interfaceC3170bi3;
                c6986pz3 = c6986pz2;
            } else {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    c6986pz2 = null;
                } else {
                    c6986pz2 = c6986pz1;
                }
                if (i6 != 0) {
                    c4264fo2 = AbstractC4532go0.q;
                } else {
                    c4264fo2 = c4264fo1;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                float f119 = 14;
                float f1110 = 8;
                Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f119, f1110, f119, f1110), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                c4264fo3 = c4264fo2;
                z4 = z3;
                interfaceC3170bi4 = interfaceC3170bi3;
                c6986pz3 = c6986pz2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
            }
        }
        i3 |= 384;
        interfaceC3170bi2 = interfaceC3170bi1;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 7168) == 0) {
                c6986pz1 = c6986pz0;
                if (c7639sQ.g(c6986pz1)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((57344 & i) == 0) {
                    c4264fo1 = c4264fo0;
                    if (c7639sQ.g(c4264fo1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((458752 & i) == 0) {
                        z2 = z;
                        if (c7639sQ.h(z2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((374491 & i3) == 74898) {
                        if (i10 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i4 != 0) {
                            c6986pz2 = null;
                        } else {
                            c6986pz2 = c6986pz1;
                        }
                        if (i6 != 0) {
                            c4264fo2 = AbstractC4532go0.q;
                        } else {
                            c4264fo2 = c4264fo1;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        float f1111 = 14;
                        float f1112 = 8;
                        Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f1111, f1112, f1111, f1112), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                        c4264fo3 = c4264fo2;
                        z4 = z3;
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c6986pz3 = c6986pz2;
                    } else {
                        if (i10 != 0) {
                            interfaceC3170bi3 = C2527Yh1.b;
                        } else {
                            interfaceC3170bi3 = interfaceC3170bi2;
                        }
                        if (i4 != 0) {
                            c6986pz2 = null;
                        } else {
                            c6986pz2 = c6986pz1;
                        }
                        if (i6 != 0) {
                            c4264fo2 = AbstractC4532go0.q;
                        } else {
                            c4264fo2 = c4264fo1;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        float f1113 = 14;
                        float f1114 = 8;
                        Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f1113, f1114, f1113, f1114), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                        c4264fo3 = c4264fo2;
                        z4 = z3;
                        interfaceC3170bi4 = interfaceC3170bi3;
                        c6986pz3 = c6986pz2;
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
                    }
                }
                i3 |= 196608;
                z2 = z;
                if ((374491 & i3) == 74898) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        c6986pz2 = null;
                    } else {
                        c6986pz2 = c6986pz1;
                    }
                    if (i6 != 0) {
                        c4264fo2 = AbstractC4532go0.q;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    float f1115 = 14;
                    float f1116 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f1115, f1116, f1115, f1116), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c4264fo3 = c4264fo2;
                    z4 = z3;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c6986pz3 = c6986pz2;
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        c6986pz2 = null;
                    } else {
                        c6986pz2 = c6986pz1;
                    }
                    if (i6 != 0) {
                        c4264fo2 = AbstractC4532go0.q;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    float f1117 = 14;
                    float f1118 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f1117, f1118, f1117, f1118), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c4264fo3 = c4264fo2;
                    z4 = z3;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c6986pz3 = c6986pz2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
                }
            }
            i3 |= 24576;
            c4264fo1 = c4264fo0;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((458752 & i) == 0) {
                    z2 = z;
                    if (c7639sQ.h(z2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((374491 & i3) == 74898) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        c6986pz2 = null;
                    } else {
                        c6986pz2 = c6986pz1;
                    }
                    if (i6 != 0) {
                        c4264fo2 = AbstractC4532go0.q;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    float f1119 = 14;
                    float f11110 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f1119, f11110, f1119, f11110), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c4264fo3 = c4264fo2;
                    z4 = z3;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c6986pz3 = c6986pz2;
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        c6986pz2 = null;
                    } else {
                        c6986pz2 = c6986pz1;
                    }
                    if (i6 != 0) {
                        c4264fo2 = AbstractC4532go0.q;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    float f11111 = 14;
                    float f11112 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f11111, f11112, f11111, f11112), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c4264fo3 = c4264fo2;
                    z4 = z3;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c6986pz3 = c6986pz2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
                }
            }
            i3 |= 196608;
            z2 = z;
            if ((374491 & i3) == 74898) {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    c6986pz2 = null;
                } else {
                    c6986pz2 = c6986pz1;
                }
                if (i6 != 0) {
                    c4264fo2 = AbstractC4532go0.q;
                } else {
                    c4264fo2 = c4264fo1;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                float f11113 = 14;
                float f11114 = 8;
                Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f11113, f11114, f11113, f11114), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                c4264fo3 = c4264fo2;
                z4 = z3;
                interfaceC3170bi4 = interfaceC3170bi3;
                c6986pz3 = c6986pz2;
            } else {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    c6986pz2 = null;
                } else {
                    c6986pz2 = c6986pz1;
                }
                if (i6 != 0) {
                    c4264fo2 = AbstractC4532go0.q;
                } else {
                    c4264fo2 = c4264fo1;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                float f11115 = 14;
                float f11116 = 8;
                Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f11115, f11116, f11115, f11116), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                c4264fo3 = c4264fo2;
                z4 = z3;
                interfaceC3170bi4 = interfaceC3170bi3;
                c6986pz3 = c6986pz2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
            }
        }
        i3 |= 3072;
        c6986pz1 = c6986pz0;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((57344 & i) == 0) {
                c4264fo1 = c4264fo0;
                if (c7639sQ.g(c4264fo1)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((458752 & i) == 0) {
                    z2 = z;
                    if (c7639sQ.h(z2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((374491 & i3) == 74898) {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        c6986pz2 = null;
                    } else {
                        c6986pz2 = c6986pz1;
                    }
                    if (i6 != 0) {
                        c4264fo2 = AbstractC4532go0.q;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    float f11117 = 14;
                    float f11118 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f11117, f11118, f11117, f11118), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c4264fo3 = c4264fo2;
                    z4 = z3;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c6986pz3 = c6986pz2;
                } else {
                    if (i10 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i4 != 0) {
                        c6986pz2 = null;
                    } else {
                        c6986pz2 = c6986pz1;
                    }
                    if (i6 != 0) {
                        c4264fo2 = AbstractC4532go0.q;
                    } else {
                        c4264fo2 = c4264fo1;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    float f11119 = 14;
                    float f111110 = 8;
                    Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f11119, f111110, f11119, f111110), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c4264fo3 = c4264fo2;
                    z4 = z3;
                    interfaceC3170bi4 = interfaceC3170bi3;
                    c6986pz3 = c6986pz2;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
                }
            }
            i3 |= 196608;
            z2 = z;
            if ((374491 & i3) == 74898) {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    c6986pz2 = null;
                } else {
                    c6986pz2 = c6986pz1;
                }
                if (i6 != 0) {
                    c4264fo2 = AbstractC4532go0.q;
                } else {
                    c4264fo2 = c4264fo1;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                float f111111 = 14;
                float f111112 = 8;
                Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f111111, f111112, f111111, f111112), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                c4264fo3 = c4264fo2;
                z4 = z3;
                interfaceC3170bi4 = interfaceC3170bi3;
                c6986pz3 = c6986pz2;
            } else {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    c6986pz2 = null;
                } else {
                    c6986pz2 = c6986pz1;
                }
                if (i6 != 0) {
                    c4264fo2 = AbstractC4532go0.q;
                } else {
                    c4264fo2 = c4264fo1;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                float f111113 = 14;
                float f111114 = 8;
                Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f111113, f111114, f111113, f111114), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                c4264fo3 = c4264fo2;
                z4 = z3;
                interfaceC3170bi4 = interfaceC3170bi3;
                c6986pz3 = c6986pz2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
            }
        }
        i3 |= 24576;
        c4264fo1 = c4264fo0;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((458752 & i) == 0) {
                z2 = z;
                if (c7639sQ.h(z2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            if ((374491 & i3) == 74898) {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    c6986pz2 = null;
                } else {
                    c6986pz2 = c6986pz1;
                }
                if (i6 != 0) {
                    c4264fo2 = AbstractC4532go0.q;
                } else {
                    c4264fo2 = c4264fo1;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                float f111115 = 14;
                float f111116 = 8;
                Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f111115, f111116, f111115, f111116), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                c4264fo3 = c4264fo2;
                z4 = z3;
                interfaceC3170bi4 = interfaceC3170bi3;
                c6986pz3 = c6986pz2;
            } else {
                if (i10 != 0) {
                    interfaceC3170bi3 = C2527Yh1.b;
                } else {
                    interfaceC3170bi3 = interfaceC3170bi2;
                }
                if (i4 != 0) {
                    c6986pz2 = null;
                } else {
                    c6986pz2 = c6986pz1;
                }
                if (i6 != 0) {
                    c4264fo2 = AbstractC4532go0.q;
                } else {
                    c4264fo2 = c4264fo1;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                float f111117 = 14;
                float f111118 = 8;
                Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f111117, f111118, f111117, f111118), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                c4264fo3 = c4264fo2;
                z4 = z3;
                interfaceC3170bi4 = interfaceC3170bi3;
                c6986pz3 = c6986pz2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
            }
        }
        i3 |= 196608;
        z2 = z;
        if ((374491 & i3) == 74898) {
            if (i10 != 0) {
                interfaceC3170bi3 = C2527Yh1.b;
            } else {
                interfaceC3170bi3 = interfaceC3170bi2;
            }
            if (i4 != 0) {
                c6986pz2 = null;
            } else {
                c6986pz2 = c6986pz1;
            }
            if (i6 != 0) {
                c4264fo2 = AbstractC4532go0.q;
            } else {
                c4264fo2 = c4264fo1;
            }
            if (i8 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            float f111119 = 14;
            float f1111110 = 8;
            Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f111119, f1111110, f111119, f1111110), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
            c4264fo3 = c4264fo2;
            z4 = z3;
            interfaceC3170bi4 = interfaceC3170bi3;
            c6986pz3 = c6986pz2;
        } else {
            if (i10 != 0) {
                interfaceC3170bi3 = C2527Yh1.b;
            } else {
                interfaceC3170bi3 = interfaceC3170bi2;
            }
            if (i4 != 0) {
                c6986pz2 = null;
            } else {
                c6986pz2 = c6986pz1;
            }
            if (i6 != 0) {
                c4264fo2 = AbstractC4532go0.q;
            } else {
                c4264fo2 = c4264fo1;
            }
            if (i8 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            float f1111111 = 14;
            float f1111112 = 8;
            Bb3.e(interfaceC0035Ai0, c4264fo2, d.h(d.d(interfaceC3170bi3, 1.0f), AbstractC0039Aj0.i1, 0.0f, 2), z3, false, null, null, new C2175Ux1(f1111111, f1111112, f1111111, f1111112), ZF2.m(1823574609, c7639sQ, new C8281uo0(2, c6986pz2, str)), c7639sQ, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
            c4264fo3 = c4264fo2;
            z4 = z3;
            interfaceC3170bi4 = interfaceC3170bi3;
            c6986pz3 = c6986pz2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7159qd(str, interfaceC0035Ai0, interfaceC3170bi4, c6986pz3, c4264fo3, z4, i, i2);
        }
    }

    public static String s(String str) {
        return AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '\"', '\'', '`')).toString();
    }

    public static String t(String str) {
        String lowerCase = s(str).toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (('a' > cCharAt || cCharAt >= '{') && (('0' > cCharAt || cCharAt >= ':') && cCharAt != '_')) {
                break;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static byte[] u(char[] cArr, byte[] bArr, int i) {
        PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr, bArr, i, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(pBEKeySpec).getEncoded();
        } finally {
            pBEKeySpec.clearPassword();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    public static String v(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        boolean z = false;
        boolean z2 = false;
        char c = ' ';
        boolean z3 = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (z) {
                sb.append(cCharAt);
                z = false;
            } else if (z2) {
                if (cCharAt == '\\') {
                    sb.append(cCharAt);
                    z = true;
                } else if (cCharAt == '\"') {
                    if (z3) {
                        int i2 = i + 1;
                        while (i2 < str.length() && Qg3.j(str.charAt(i2))) {
                            i2++;
                        }
                        if (i2 >= str.length() || str.charAt(i2) == ',' || str.charAt(i2) == '}' || str.charAt(i2) == ']' || str.charAt(i2) == ':') {
                            sb.append(cCharAt);
                            c = cCharAt;
                            z2 = false;
                        } else {
                            sb.append("\\\"");
                        }
                    } else {
                        sb.append(cCharAt);
                        c = cCharAt;
                        z2 = false;
                    }
                } else if (cCharAt == '\n') {
                    sb.append("\\n");
                } else if (cCharAt == '\r') {
                    sb.append("\\r");
                } else if (cCharAt == '\t') {
                    sb.append("\\t");
                } else {
                    sb.append(cCharAt);
                }
            } else if (cCharAt == '\"') {
                Character ch = (Character) AbstractC6552oM.S(arrayList);
                z3 = c == ':' || ch == null || (ch.charValue() == '[' && (c == '[' || c == ','));
                sb.append(cCharAt);
                z2 = true;
            } else {
                if (cCharAt == '{' || cCharAt == '[') {
                    arrayList.add(Character.valueOf(cCharAt));
                    sb.append(cCharAt);
                } else if (cCharAt == '}' || cCharAt == ']') {
                    if (!arrayList.isEmpty()) {
                        NK.k(arrayList, 1);
                    }
                    sb.append(cCharAt);
                } else if (cCharAt == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t') {
                    sb.append(cCharAt);
                } else {
                    sb.append(cCharAt);
                    c = cCharAt;
                }
                c = cCharAt;
            }
        }
        return sb.toString();
    }

    public static String w(JSONObject jSONObject) {
        List listN = Z42.n(Z42.d(jSONObject.keys()));
        return AbstractC6079mb1.e("run_tool chala, par 'tool' key me koi tool ka naam nahi mila", listN.isEmpty() ? " (call khaali thi)." : AbstractC6079mb1.e(" (jo keys aayi: ", AbstractC6552oM.Q(listN, ", ", null, null, null, 62), ")."), " Aise bhejo: tool='<exact naam jo find_tool ne diya, jaise set_torch>' aur us tool ke arguments args_json='{...}' me (multi-line value ho to text_arg + text). Naam pata na ho to pehle find_tool chalao.");
    }

    public static byte[] x(char[] cArr, byte[] bArr, int i, O2 o2) {
        byte[] bArrU = u(cArr, bArr, i);
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init((SecretKey) o2.P);
            return mac.doFinal(bArrU);
        } finally {
            Arrays.fill(bArrU, 0, bArrU.length, (byte) 0);
        }
    }
}
