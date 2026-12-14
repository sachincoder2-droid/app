package defpackage;

import android.content.Context;
import android.icu.text.Transliterator;
import android.os.Build;
import android.view.View;
import androidx.compose.foundation.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z93 {
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:45:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x0104  */
    /* JADX WARN: Code duplicated, block: B:49:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    /* JADX WARN: Code duplicated, block: B:54:0x0128  */
    /* JADX WARN: Code duplicated, block: B:57:0x0138 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:58:0x013a  */
    /* JADX WARN: Code duplicated, block: B:62:0x014e  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public static final void a(InterfaceC0035Ai0 interfaceC0035Ai0, WZ wz, JN jn, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        WZ wz2;
        int i4;
        WZ wz3;
        View view;
        GY gy;
        EnumC8144uI0 enumC8144uI0;
        C7104qQ c7104qQQ;
        InterfaceC6123mk1 interfaceC6123mk1O;
        UUID uuid;
        boolean zG;
        Object objQ;
        boolean z;
        ZZ zz;
        boolean zI;
        Object objQ2;
        boolean z2;
        boolean z3;
        boolean zG2;
        Object objQ3;
        BO1 bo1V;
        int i5;
        c7639sQ.d0(-2032877254);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                wz2 = wz;
                i3 |= c7639sQ.g(wz2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (c7639sQ.i(jn)) {
                    i5 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i4 = i3;
            if ((i4 & 147) == 146 || !c7639sQ.F()) {
                if (i6 != 0) {
                    wz3 = new WZ(7);
                } else {
                    wz3 = wz2;
                }
                view = (View) c7639sQ.l(AndroidCompositionLocals_androidKt.f);
                gy = (GY) c7639sQ.l(CQ.f);
                enumC8144uI0 = (EnumC8144uI0) c7639sQ.l(CQ.l);
                c7104qQQ = AbstractC2904ai3.q(c7639sQ);
                interfaceC6123mk1O = T03.o(jn, c7639sQ);
                uuid = (UUID) AbstractC6374ng3.d(new Object[0], null, C7792t.i0, c7639sQ, 3072, 6);
                zG = c7639sQ.g(view) | c7639sQ.g(gy);
                objQ = c7639sQ.Q();
                C6536oI c6536oI = C6300nQ.a;
                if (!zG || objQ == c6536oI) {
                    z = true;
                    ZZ zz2 = new ZZ(interfaceC0035Ai0, wz3, view, enumC8144uI0, gy, uuid);
                    JN jn2 = new JN(new C2289Wa(interfaceC6123mk1O, 1), true, 488261145);
                    TZ tz = zz2.U;
                    tz.setParentCompositionContext(c7104qQQ);
                    tz.a0.setValue(jn2);
                    tz.c0 = true;
                    tz.c();
                    c7639sQ.l0(zz2);
                    objQ = zz2;
                } else {
                    z = true;
                }
                zz = (ZZ) objQ;
                zI = c7639sQ.i(zz);
                objQ2 = c7639sQ.Q();
                if (zI || objQ2 == c6536oI) {
                    objQ2 = new C2081Ua(zz, 0);
                    c7639sQ.l0(objQ2);
                }
                A03.a(zz, (InterfaceC0139Bi0) objQ2, c7639sQ);
                boolean zI2 = c7639sQ.i(zz);
                if ((i4 & 14) == 4) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                boolean z4 = zI2 | z2;
                if ((i4 & 112) == 32) {
                    z3 = z;
                } else {
                    z3 = false;
                }
                zG2 = z4 | z3 | c7639sQ.g(enumC8144uI0);
                objQ3 = c7639sQ.Q();
                if (zG2 || objQ3 == c6536oI) {
                    objQ3 = new C8637w8(zz, interfaceC0035Ai0, wz3, enumC8144uI0);
                    c7639sQ.l0(objQ3);
                }
                A03.j((InterfaceC0035Ai0) objQ3, c7639sQ);
                wz2 = wz3;
            } else {
                c7639sQ.V();
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C2185Va(interfaceC0035Ai0, wz2, jn, i, i2, 0);
            }
        }
        i3 |= 48;
        wz2 = wz;
        if ((i & 384) == 0) {
            if (c7639sQ.i(jn)) {
                i5 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        i4 = i3;
        if ((i4 & 147) == 146) {
            if (i6 != 0) {
                wz3 = new WZ(7);
            } else {
                wz3 = wz2;
            }
            view = (View) c7639sQ.l(AndroidCompositionLocals_androidKt.f);
            gy = (GY) c7639sQ.l(CQ.f);
            enumC8144uI0 = (EnumC8144uI0) c7639sQ.l(CQ.l);
            c7104qQQ = AbstractC2904ai3.q(c7639sQ);
            interfaceC6123mk1O = T03.o(jn, c7639sQ);
            uuid = (UUID) AbstractC6374ng3.d(new Object[0], null, C7792t.i0, c7639sQ, 3072, 6);
            zG = c7639sQ.g(view) | c7639sQ.g(gy);
            objQ = c7639sQ.Q();
            C6536oI c6536oI2 = C6300nQ.a;
            if (zG) {
                z = true;
                ZZ zz3 = new ZZ(interfaceC0035Ai0, wz3, view, enumC8144uI0, gy, uuid);
                JN jn3 = new JN(new C2289Wa(interfaceC6123mk1O, 1), true, 488261145);
                TZ tz2 = zz3.U;
                tz2.setParentCompositionContext(c7104qQQ);
                tz2.a0.setValue(jn3);
                tz2.c0 = true;
                tz2.c();
                c7639sQ.l0(zz3);
                objQ = zz3;
            } else {
                z = true;
                ZZ zz4 = new ZZ(interfaceC0035Ai0, wz3, view, enumC8144uI0, gy, uuid);
                JN jn4 = new JN(new C2289Wa(interfaceC6123mk1O, 1), true, 488261145);
                TZ tz3 = zz4.U;
                tz3.setParentCompositionContext(c7104qQQ);
                tz3.a0.setValue(jn4);
                tz3.c0 = true;
                tz3.c();
                c7639sQ.l0(zz4);
                objQ = zz4;
            }
            zz = (ZZ) objQ;
            zI = c7639sQ.i(zz);
            objQ2 = c7639sQ.Q();
            if (zI) {
                objQ2 = new C2081Ua(zz, 0);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = new C2081Ua(zz, 0);
                c7639sQ.l0(objQ2);
            }
            A03.a(zz, (InterfaceC0139Bi0) objQ2, c7639sQ);
            boolean zI3 = c7639sQ.i(zz);
            if ((i4 & 14) == 4) {
                z2 = z;
            } else {
                z2 = false;
            }
            boolean z5 = zI3 | z2;
            if ((i4 & 112) == 32) {
                z3 = z;
            } else {
                z3 = false;
            }
            zG2 = z5 | z3 | c7639sQ.g(enumC8144uI0);
            objQ3 = c7639sQ.Q();
            if (zG2) {
                objQ3 = new C8637w8(zz, interfaceC0035Ai0, wz3, enumC8144uI0);
                c7639sQ.l0(objQ3);
            } else {
                objQ3 = new C8637w8(zz, interfaceC0035Ai0, wz3, enumC8144uI0);
                c7639sQ.l0(objQ3);
            }
            A03.j((InterfaceC0035Ai0) objQ3, c7639sQ);
            wz2 = wz3;
        } else {
            if (i6 != 0) {
                wz3 = new WZ(7);
            } else {
                wz3 = wz2;
            }
            view = (View) c7639sQ.l(AndroidCompositionLocals_androidKt.f);
            gy = (GY) c7639sQ.l(CQ.f);
            enumC8144uI0 = (EnumC8144uI0) c7639sQ.l(CQ.l);
            c7104qQQ = AbstractC2904ai3.q(c7639sQ);
            interfaceC6123mk1O = T03.o(jn, c7639sQ);
            uuid = (UUID) AbstractC6374ng3.d(new Object[0], null, C7792t.i0, c7639sQ, 3072, 6);
            zG = c7639sQ.g(view) | c7639sQ.g(gy);
            objQ = c7639sQ.Q();
            C6536oI c6536oI3 = C6300nQ.a;
            if (zG) {
                z = true;
                ZZ zz5 = new ZZ(interfaceC0035Ai0, wz3, view, enumC8144uI0, gy, uuid);
                JN jn5 = new JN(new C2289Wa(interfaceC6123mk1O, 1), true, 488261145);
                TZ tz4 = zz5.U;
                tz4.setParentCompositionContext(c7104qQQ);
                tz4.a0.setValue(jn5);
                tz4.c0 = true;
                tz4.c();
                c7639sQ.l0(zz5);
                objQ = zz5;
            } else {
                z = true;
                ZZ zz6 = new ZZ(interfaceC0035Ai0, wz3, view, enumC8144uI0, gy, uuid);
                JN jn6 = new JN(new C2289Wa(interfaceC6123mk1O, 1), true, 488261145);
                TZ tz5 = zz6.U;
                tz5.setParentCompositionContext(c7104qQQ);
                tz5.a0.setValue(jn6);
                tz5.c0 = true;
                tz5.c();
                c7639sQ.l0(zz6);
                objQ = zz6;
            }
            zz = (ZZ) objQ;
            zI = c7639sQ.i(zz);
            objQ2 = c7639sQ.Q();
            if (zI) {
                objQ2 = new C2081Ua(zz, 0);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = new C2081Ua(zz, 0);
                c7639sQ.l0(objQ2);
            }
            A03.a(zz, (InterfaceC0139Bi0) objQ2, c7639sQ);
            boolean zI4 = c7639sQ.i(zz);
            if ((i4 & 14) == 4) {
                z2 = z;
            } else {
                z2 = false;
            }
            boolean z6 = zI4 | z2;
            if ((i4 & 112) == 32) {
                z3 = z;
            } else {
                z3 = false;
            }
            zG2 = z6 | z3 | c7639sQ.g(enumC8144uI0);
            objQ3 = c7639sQ.Q();
            if (zG2) {
                objQ3 = new C8637w8(zz, interfaceC0035Ai0, wz3, enumC8144uI0);
                c7639sQ.l0(objQ3);
            } else {
                objQ3 = new C8637w8(zz, interfaceC0035Ai0, wz3, enumC8144uI0);
                c7639sQ.l0(objQ3);
            }
            A03.j((InterfaceC0035Ai0) objQ3, c7639sQ);
            wz2 = wz3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2185Va(interfaceC0035Ai0, wz2, jn, i, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x019c  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:147:0x0211  */
    /* JADX WARN: Code duplicated, block: B:148:0x0213  */
    /* JADX WARN: Code duplicated, block: B:152:0x021c  */
    /* JADX WARN: Code duplicated, block: B:156:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:159:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:160:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:167:0x0305  */
    /* JADX WARN: Code duplicated, block: B:170:0x0321  */
    /* JADX WARN: Code duplicated, block: B:184:0x036a  */
    /* JADX WARN: Code duplicated, block: B:186:0x0370  */
    /* JADX WARN: Code duplicated, block: B:188:0x037c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0396  */
    /* JADX WARN: Code duplicated, block: B:192:0x0398  */
    /* JADX WARN: Code duplicated, block: B:198:0x03a5  */
    public static final void b(EnumC0400Dv1 enumC0400Dv1, String str, EnumC5004ia1 enumC5004ia1, float f, long j, long j2, boolean z, EnumC1543Ov1 enumC1543Ov1, boolean z2, C1647Pv1 c1647Pv1, C3752du0 c3752du0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i, int i2, int i3) {
        int i4;
        int i5;
        C1647Pv1 c1647Pv2;
        C1647Pv1 c1647Pv3;
        boolean z3;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        Context context;
        boolean zG;
        Object objQ;
        Object obj;
        int i6;
        boolean z4;
        Object objQ2;
        Object objI;
        Object objI2;
        boolean z5;
        Object objQ3;
        String strI;
        String strI2;
        String strI3;
        String strI4;
        String strI5;
        String strI6;
        String strI7;
        String strI8;
        int i7;
        boolean zG2;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        Object objQ4;
        boolean z6;
        Object objQ5;
        Object objI3;
        Object obj2;
        Object objI4;
        Object objQ6;
        boolean z7;
        Object objQ7;
        InterfaceC0035Ai0 interfaceC0035Ai3;
        InterfaceC3170bi1 interfaceC3170bi1D;
        InterfaceC0035Ai0 interfaceC0035Ai4;
        boolean z8;
        C1647Pv1 c1647Pv4;
        c7639sQ.d0(-154541079);
        if ((i & 14) == 0) {
            i4 = (c7639sQ.g(enumC0400Dv1) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 112) == 0) {
            i4 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i4 |= c7639sQ.g(enumC5004ia1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i4 |= c7639sQ.d(f) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i4 |= c7639sQ.f(j) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i4 |= c7639sQ.f(j2) ? 131072 : 65536;
        }
        int i8 = i3 & 64;
        if (i8 != 0) {
            i4 |= 1572864;
        } else if ((i & 3670016) == 0) {
            i4 |= c7639sQ.h(z) ? 1048576 : 524288;
        }
        if ((i & 29360128) == 0) {
            i4 |= c7639sQ.g(enumC1543Ov1) ? 8388608 : 4194304;
        }
        if ((i & 234881024) == 0) {
            i4 |= c7639sQ.h(z2) ? 67108864 : 33554432;
        }
        int i9 = i3 & 512;
        if (i9 != 0) {
            i4 |= 268435456;
        }
        if ((i2 & 14) == 0) {
            i5 = i2 | (c7639sQ.g(c3752du0) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 112) == 0) {
            i5 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        int i10 = i5;
        int i11 = i3 & 4096;
        if (i11 != 0) {
            i10 |= 384;
        } else if ((i2 & 896) == 0) {
            i10 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if (i9 == 512 && (1533916891 & i4) == 306783378 && (i10 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            z8 = z;
            c1647Pv4 = c1647Pv1;
            interfaceC0035Ai4 = interfaceC0035Ai0;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                boolean z9 = i8 != 0 ? false : z;
                if (i9 != 0) {
                    c1647Pv2 = C1647Pv1.c;
                    i4 &= -1879048193;
                } else {
                    c1647Pv2 = c1647Pv1;
                }
                if (i11 != 0) {
                    c1647Pv3 = c1647Pv2;
                    z3 = z9;
                    interfaceC0035Ai1 = null;
                } else {
                    c1647Pv3 = c1647Pv2;
                    z3 = z9;
                }
                c7639sQ.s();
                context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
                c7639sQ.b0(1596423927);
                zG = c7639sQ.g(context);
                objQ = c7639sQ.Q();
                obj = C6300nQ.a;
                if (zG || objQ == obj) {
                    objQ = new C9650zv1(context);
                    c7639sQ.l0(objQ);
                }
                C9650zv1 c9650zv1 = (C9650zv1) objQ;
                c7639sQ.r(false);
                c7639sQ.b0(1596438177);
                i6 = i4 & 14;
                if (i6 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objQ2 = c7639sQ.Q();
                if (z4 || objQ2 == obj) {
                    objQ2 = V93.k(enumC0400Dv1.b(J93.b(context)), J93.c(context));
                    c7639sQ.l0(objQ2);
                }
                AbstractC0296Cv1 abstractC0296Cv1 = (AbstractC0296Cv1) objQ2;
                objI = AbstractC9355yo2.i(1596442278, c7639sQ, false);
                if (objI == obj) {
                    objI = new C9382yv1();
                    c7639sQ.l0(objI);
                }
                C9382yv1 c9382yv1 = (C9382yv1) objI;
                objI2 = AbstractC9355yo2.i(1596443597, c7639sQ, false);
                if (objI2 == obj) {
                    objI2 = new C0088Av1();
                    c7639sQ.l0(objI2);
                }
                C0088Av1 c0088Av1 = (C0088Av1) objI2;
                c7639sQ.r(false);
                c7639sQ.b0(1596445236);
                if ((i4 & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objQ3 = c7639sQ.Q();
                if (z5 || objQ3 == obj) {
                    objQ3 = AbstractC0450Ei.E(str.toUpperCase(Locale.ROOT).toCharArray());
                    c7639sQ.l0(objQ3);
                }
                String str2 = (String) objQ3;
                c7639sQ.r(false);
                c7639sQ.b0(-331360201);
                strI = AbstractC5952m63.i(R.string.shell_orb_mic_muted, c7639sQ);
                strI2 = AbstractC5952m63.i(R.string.shell_orb_connecting, c7639sQ);
                strI3 = AbstractC5952m63.i(R.string.shell_orb_listening, c7639sQ);
                strI4 = AbstractC5952m63.i(R.string.shell_orb_speaking, c7639sQ);
                strI5 = AbstractC5952m63.i(R.string.shell_orb_tap_to_retry, c7639sQ);
                strI6 = AbstractC5952m63.i(R.string.shell_orb_idle, c7639sQ);
                strI7 = AbstractC5952m63.i(R.string.shell_orb_mic_off, c7639sQ);
                strI8 = AbstractC5952m63.i(R.string.shell_orb_kicker, c7639sQ);
                i7 = i10;
                c7639sQ.b0(-1622855959);
                zG2 = c7639sQ.g(strI) | c7639sQ.g(strI2) | c7639sQ.g(strI3) | c7639sQ.g(strI4) | c7639sQ.g(strI5) | c7639sQ.g(strI6) | c7639sQ.g(strI7) | c7639sQ.g(strI8);
                interfaceC0035Ai2 = interfaceC0035Ai1;
                objQ4 = c7639sQ.Q();
                if (zG2 || objQ4 == obj) {
                    objQ4 = new C8846wv1(strI, strI2, strI3, strI4, strI5, strI6, strI7, strI8);
                    c7639sQ.l0(objQ4);
                }
                C8846wv1 c8846wv1 = (C8846wv1) objQ4;
                c7639sQ.r(false);
                c7639sQ.r(false);
                c7639sQ.b0(1596462601);
                if (i6 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objQ5 = c7639sQ.Q();
                if (z6 || objQ5 == obj) {
                    objQ5 = enumC0400Dv1.b(J93.b(context));
                    c7639sQ.l0(objQ5);
                }
                EnumC0400Dv1 enumC0400Dv2 = (EnumC0400Dv1) objQ5;
                objI3 = AbstractC9355yo2.i(1596464966, c7639sQ, false);
                obj2 = objI3;
                if (objI3 == obj) {
                    C9114xv1 c9114xv1 = new C9114xv1();
                    c9114xv1.a = -1L;
                    c9114xv1.b = -1L;
                    c7639sQ.l0(c9114xv1);
                    obj2 = c9114xv1;
                }
                C9114xv1 c9114xv2 = (C9114xv1) obj2;
                objI4 = AbstractC9355yo2.i(1596466419, c7639sQ, false);
                if (objI4 == obj) {
                    objI4 = Xe3.c(0.0f);
                    c7639sQ.l0(objI4);
                }
                C8054ty1 c8054ty1 = (C8054ty1) objI4;
                c7639sQ.r(false);
                int i12 = ((enumC0400Dv2.S >= 0 && enumC0400Dv2 != EnumC0400Dv1.HUD_RED) || !(enumC5004ia1 == EnumC5004ia1.O || enumC5004ia1 == EnumC5004ia1.S)) ? 16 : 33;
                A03.f(Integer.valueOf(enumC0400Dv2.P), Integer.valueOf(i12), new C1231Lv1(c9114xv2, i12, c8054ty1, enumC0400Dv2, null), c7639sQ);
                c7639sQ.b0(1596485172);
                if (interfaceC0035Ai2 == null) {
                    interfaceC3170bi1D = interfaceC3170bi1;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                } else {
                    c7639sQ.b0(1596487638);
                    objQ6 = c7639sQ.Q();
                    if (objQ6 == obj) {
                        objQ6 = AbstractC1329Mu.a(c7639sQ);
                    }
                    C1703Qj1 c1703Qj1 = (C1703Qj1) objQ6;
                    c7639sQ.r(false);
                    c7639sQ.b0(1596489946);
                    if ((i7 & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objQ7 = c7639sQ.Q();
                    if (!z7 || objQ7 == obj) {
                        interfaceC0035Ai3 = interfaceC0035Ai2;
                        objQ7 = new K4(12, interfaceC0035Ai3);
                        c7639sQ.l0(objQ7);
                    } else {
                        interfaceC0035Ai3 = interfaceC0035Ai2;
                    }
                    c7639sQ.r(false);
                    interfaceC3170bi1D = a.d(interfaceC3170bi1, c1703Qj1, null, false, null, null, (InterfaceC0035Ai0) objQ7, 28);
                }
                c7639sQ.r(false);
                AbstractC6106mg3.a(interfaceC3170bi1D, new C1335Mv1(c9382yv1, f, z3, enumC5004ia1, j, j2, enumC1543Ov1, str2, c8846wv1, z2, c1647Pv3, c3752du0, c0088Av1, c8054ty1, abstractC0296Cv1, c9650zv1), c7639sQ, 0);
                interfaceC0035Ai4 = interfaceC0035Ai3;
                z8 = z3;
                c1647Pv4 = c1647Pv3;
            } else {
                c7639sQ.V();
                if (i9 != 0) {
                    i4 &= -1879048193;
                }
                z3 = z;
                c1647Pv3 = c1647Pv1;
            }
            interfaceC0035Ai1 = interfaceC0035Ai0;
            c7639sQ.s();
            context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(1596423927);
            zG = c7639sQ.g(context);
            objQ = c7639sQ.Q();
            obj = C6300nQ.a;
            if (zG) {
                objQ = new C9650zv1(context);
                c7639sQ.l0(objQ);
            } else {
                objQ = new C9650zv1(context);
                c7639sQ.l0(objQ);
            }
            C9650zv1 c9650zv2 = (C9650zv1) objQ;
            c7639sQ.r(false);
            c7639sQ.b0(1596438177);
            i6 = i4 & 14;
            if (i6 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            objQ2 = c7639sQ.Q();
            if (z4) {
                objQ2 = V93.k(enumC0400Dv1.b(J93.b(context)), J93.c(context));
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = V93.k(enumC0400Dv1.b(J93.b(context)), J93.c(context));
                c7639sQ.l0(objQ2);
            }
            AbstractC0296Cv1 abstractC0296Cv2 = (AbstractC0296Cv1) objQ2;
            objI = AbstractC9355yo2.i(1596442278, c7639sQ, false);
            if (objI == obj) {
                objI = new C9382yv1();
                c7639sQ.l0(objI);
            }
            C9382yv1 c9382yv2 = (C9382yv1) objI;
            objI2 = AbstractC9355yo2.i(1596443597, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = new C0088Av1();
                c7639sQ.l0(objI2);
            }
            C0088Av1 c0088Av2 = (C0088Av1) objI2;
            c7639sQ.r(false);
            c7639sQ.b0(1596445236);
            if ((i4 & 112) == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            objQ3 = c7639sQ.Q();
            if (z5) {
                objQ3 = AbstractC0450Ei.E(str.toUpperCase(Locale.ROOT).toCharArray());
                c7639sQ.l0(objQ3);
            } else {
                objQ3 = AbstractC0450Ei.E(str.toUpperCase(Locale.ROOT).toCharArray());
                c7639sQ.l0(objQ3);
            }
            String str3 = (String) objQ3;
            c7639sQ.r(false);
            c7639sQ.b0(-331360201);
            strI = AbstractC5952m63.i(R.string.shell_orb_mic_muted, c7639sQ);
            strI2 = AbstractC5952m63.i(R.string.shell_orb_connecting, c7639sQ);
            strI3 = AbstractC5952m63.i(R.string.shell_orb_listening, c7639sQ);
            strI4 = AbstractC5952m63.i(R.string.shell_orb_speaking, c7639sQ);
            strI5 = AbstractC5952m63.i(R.string.shell_orb_tap_to_retry, c7639sQ);
            strI6 = AbstractC5952m63.i(R.string.shell_orb_idle, c7639sQ);
            strI7 = AbstractC5952m63.i(R.string.shell_orb_mic_off, c7639sQ);
            strI8 = AbstractC5952m63.i(R.string.shell_orb_kicker, c7639sQ);
            i7 = i10;
            c7639sQ.b0(-1622855959);
            zG2 = c7639sQ.g(strI) | c7639sQ.g(strI2) | c7639sQ.g(strI3) | c7639sQ.g(strI4) | c7639sQ.g(strI5) | c7639sQ.g(strI6) | c7639sQ.g(strI7) | c7639sQ.g(strI8);
            interfaceC0035Ai2 = interfaceC0035Ai1;
            objQ4 = c7639sQ.Q();
            if (zG2) {
                objQ4 = new C8846wv1(strI, strI2, strI3, strI4, strI5, strI6, strI7, strI8);
                c7639sQ.l0(objQ4);
            } else {
                objQ4 = new C8846wv1(strI, strI2, strI3, strI4, strI5, strI6, strI7, strI8);
                c7639sQ.l0(objQ4);
            }
            C8846wv1 c8846wv2 = (C8846wv1) objQ4;
            c7639sQ.r(false);
            c7639sQ.r(false);
            c7639sQ.b0(1596462601);
            if (i6 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            objQ5 = c7639sQ.Q();
            if (z6) {
                objQ5 = enumC0400Dv1.b(J93.b(context));
                c7639sQ.l0(objQ5);
            } else {
                objQ5 = enumC0400Dv1.b(J93.b(context));
                c7639sQ.l0(objQ5);
            }
            EnumC0400Dv1 enumC0400Dv3 = (EnumC0400Dv1) objQ5;
            objI3 = AbstractC9355yo2.i(1596464966, c7639sQ, false);
            obj2 = objI3;
            if (objI3 == obj) {
                C9114xv1 c9114xv3 = new C9114xv1();
                c9114xv3.a = -1L;
                c9114xv3.b = -1L;
                c7639sQ.l0(c9114xv3);
                obj2 = c9114xv3;
            }
            C9114xv1 c9114xv4 = (C9114xv1) obj2;
            objI4 = AbstractC9355yo2.i(1596466419, c7639sQ, false);
            if (objI4 == obj) {
                objI4 = Xe3.c(0.0f);
                c7639sQ.l0(objI4);
            }
            C8054ty1 c8054ty2 = (C8054ty1) objI4;
            c7639sQ.r(false);
            if (enumC0400Dv3.S >= 0) {
            }
            A03.f(Integer.valueOf(enumC0400Dv3.P), Integer.valueOf(i12), new C1231Lv1(c9114xv4, i12, c8054ty2, enumC0400Dv3, null), c7639sQ);
            c7639sQ.b0(1596485172);
            if (interfaceC0035Ai2 == null) {
                interfaceC3170bi1D = interfaceC3170bi1;
                interfaceC0035Ai3 = interfaceC0035Ai2;
            } else {
                c7639sQ.b0(1596487638);
                objQ6 = c7639sQ.Q();
                if (objQ6 == obj) {
                    objQ6 = AbstractC1329Mu.a(c7639sQ);
                }
                C1703Qj1 c1703Qj2 = (C1703Qj1) objQ6;
                c7639sQ.r(false);
                c7639sQ.b0(1596489946);
                if ((i7 & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objQ7 = c7639sQ.Q();
                if (z7) {
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    objQ7 = new K4(12, interfaceC0035Ai3);
                    c7639sQ.l0(objQ7);
                } else {
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    objQ7 = new K4(12, interfaceC0035Ai3);
                    c7639sQ.l0(objQ7);
                }
                c7639sQ.r(false);
                interfaceC3170bi1D = a.d(interfaceC3170bi1, c1703Qj2, null, false, null, null, (InterfaceC0035Ai0) objQ7, 28);
            }
            c7639sQ.r(false);
            AbstractC6106mg3.a(interfaceC3170bi1D, new C1335Mv1(c9382yv2, f, z3, enumC5004ia1, j, j2, enumC1543Ov1, str3, c8846wv2, z2, c1647Pv3, c3752du0, c0088Av2, c8054ty2, abstractC0296Cv2, c9650zv2), c7639sQ, 0);
            interfaceC0035Ai4 = interfaceC0035Ai3;
            z8 = z3;
            c1647Pv4 = c1647Pv3;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1439Nv1(enumC0400Dv1, str, enumC5004ia1, f, j, j2, z8, enumC1543Ov1, z2, c1647Pv4, c3752du0, interfaceC3170bi1, interfaceC0035Ai4, i, i2, i3);
        }
    }

    public static final void c(InterfaceC3170bi1 interfaceC3170bi1, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1177876616);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2497Ya c2497Ya = C2497Ya.b;
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            int i4 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 6) & 896) | 6;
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
            Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC1258Mc0.l((i4 >> 6) & 14, jn, c7639sQ, true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2601Za(interfaceC3170bi1, jn, i, 0);
        }
    }

    public static final int d(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static String e(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 128) {
                String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
                StringBuilder sb = new StringBuilder(strNormalize.length());
                int length = strNormalize.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char cCharAt = strNormalize.charAt(i2);
                    if (Character.getType(cCharAt) != 6) {
                        sb.append(cCharAt);
                    }
                }
                return sb.toString();
            }
        }
        return str;
    }

    public static boolean f(String str, String str2) {
        int iMin = Math.min(str.length(), str2.length());
        int iMax = Math.max(str.length(), str2.length());
        if (iMin >= 4 && iMin / iMax >= 0.6f) {
            return AbstractC8011tn2.u(str, str2, false) || AbstractC8011tn2.u(str2, str, false);
        }
        return false;
    }

    public static String g(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 128) {
                Map map = AbstractC6392nk2.a;
                String strE = e(AbstractC6392nk2.i(Normalizer.normalize(str, Normalizer.Form.NFC)));
                for (int i2 = 0; i2 < strE.length(); i2++) {
                    char cCharAt = strE.charAt(i2);
                    if (Character.isLetter(cCharAt) && cCharAt >= 592) {
                        C3208br2 c3208br2 = AbstractC4028ew0.a;
                        String strTransliterate = null;
                        try {
                            if (Build.VERSION.SDK_INT >= 29) {
                                Object value = AbstractC4028ew0.a.getValue();
                                Transliterator transliteratorE = AbstractC1610Pm0.v(value) ? AbstractC2691Zw1.e(value) : null;
                                if (transliteratorE != null) {
                                    strTransliterate = transliteratorE.transliterate(strE);
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        return strTransliterate != null ? e(strTransliterate) : strE;
                    }
                }
                return strE;
            }
        }
        return str;
    }

    public static final C8846wv1 h(Context context) {
        return new C8846wv1(AbstractC8765wc3.h(context, R.string.shell_orb_mic_muted, new Object[0]), AbstractC8765wc3.h(context, R.string.shell_orb_connecting, new Object[0]), AbstractC8765wc3.h(context, R.string.shell_orb_listening, new Object[0]), AbstractC8765wc3.h(context, R.string.shell_orb_speaking, new Object[0]), AbstractC8765wc3.h(context, R.string.shell_orb_tap_to_retry, new Object[0]), AbstractC8765wc3.h(context, R.string.shell_orb_idle, new Object[0]), AbstractC8765wc3.h(context, R.string.shell_orb_mic_off, new Object[0]), AbstractC8765wc3.h(context, R.string.shell_orb_kicker, new Object[0]));
    }

    public static String i(String str) {
        String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), "ph", "f", false), "sh", "s", false), "ch", "c", false), "kh", "k", false), "gh", "g", false), "th", "t", false), "dh", "d", false), "bh", "b", false), "aa", "a", false), "ee", "i", false), "oo", "u", false);
        ArrayList arrayList = new ArrayList(strR.length());
        for (int i = 0; i < strR.length(); i++) {
            char cCharAt = strR.charAt(i);
            if (cCharAt == 'z') {
                cCharAt = 'j';
            } else if (cCharAt == 'w') {
                cCharAt = 'v';
            } else if (cCharAt == 'q' || cCharAt == 'x') {
                cCharAt = 'k';
            } else if (cCharAt == 'y') {
                cCharAt = 'i';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        String strQ = AbstractC6552oM.Q(arrayList, "", null, null, null, 62);
        StringBuilder sb = new StringBuilder();
        int length = strQ.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt2 = strQ.charAt(i2);
            if (sb.length() == 0 || AbstractC5868ln2.N(sb) != cCharAt2) {
                sb.append(cCharAt2);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        int length2 = sb.length();
        for (int i3 = 0; i3 < length2; i3++) {
            char cCharAt3 = sb.charAt(i3);
            if (Character.isLetterOrDigit(cCharAt3)) {
                sb2.append(cCharAt3);
            }
        }
        return sb2.toString();
    }

    public static List j(String str, List list, float f, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C7131qW2 c7131qW2 = new C7131qW2(str, 7);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        for (Object obj : list) {
            arrayList.add(new C5911ly1(obj, Float.valueOf(k(c7131qW2, (String) interfaceC0139Bi0.k(obj)))));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((Number) ((C5911ly1) obj2).P).floatValue() >= f) {
                arrayList2.add(obj2);
            }
        }
        return AbstractC6552oM.k0(arrayList2, new BT(20));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007e A[EDGE_INSN: B:34:0x007e->B:35:0x007f BREAK  A[LOOP:1: B:24:0x0058->B:82:0x0058]] */
    public static float k(C7131qW2 c7131qW2, String str) {
        boolean z;
        float fM;
        Float fValueOf;
        float fM2;
        EnumC8183uS enumC8183uSJ;
        List list = (List) c7131qW2.P;
        if (!(!list.isEmpty())) {
            z = false;
            break;
        }
        List<C8270ul1> listQ = AbstractC8538vl1.q(str);
        if (AbstractC8538vl1.k(list, listQ, false)) {
            return 1.0f;
        }
        if (list.size() == 1 && !listQ.isEmpty()) {
            for (C8270ul1 c8270ul1 : listQ) {
                Map map = AbstractC8538vl1.a;
                if (AbstractC8538vl1.m((C8270ul1) list.get(0), c8270ul1, false)) {
                    return 1.0f;
                }
            }
        }
        if (list.size() != 1 || listQ.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = listQ.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            C8270ul1 c8270ul2 = (C8270ul1) it.next();
            Map map2 = AbstractC8538vl1.a;
            EnumC8183uS enumC8183uSJ2 = AbstractC8538vl1.j((C8270ul1) list.get(0));
            if (enumC8183uSJ2 != null && (enumC8183uSJ = AbstractC8538vl1.j(c8270ul2)) != null && enumC8183uSJ2 != enumC8183uSJ) {
                z = true;
                break;
            }
        }
        String str2 = (String) c7131qW2.Q;
        if (str2.length() == 0) {
            return 0.0f;
        }
        String strG = g(str);
        String strI = i(strG);
        if (strI.length() == 0) {
            return 0.0f;
        }
        float fM3 = m(str2, strI);
        if (f(str2, strI)) {
            fM3 = Math.max(fM3, 0.85f);
        }
        List listD0 = AbstractC5868ln2.d0(strG, new char[]{' ', '\t', '\n', '_', '-', '.'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            String strI2 = i((String) it2.next());
            if (strI2.length() == 0) {
                fM = 0.0f;
            } else {
                fM = m(str2, strI2);
                if (f(str2, strI2)) {
                    fM = Math.max(fM, 0.85f);
                }
            }
            while (it2.hasNext()) {
                String strI3 = i((String) it2.next());
                if (strI3.length() == 0) {
                    fM2 = 0.0f;
                } else {
                    fM2 = m(str2, strI3);
                    if (f(str2, strI3)) {
                        fM2 = Math.max(fM2, 0.85f);
                    }
                }
                fM = Math.max(fM, fM2);
            }
            fValueOf = Float.valueOf(fM);
        } else {
            fValueOf = null;
        }
        float fMax = Math.max(fM3, fValueOf != null ? fValueOf.floatValue() : 0.0f);
        return z ? Math.min(fMax, 0.75f) : fMax;
    }

    public static float l(String str, String str2) {
        return k(new C7131qW2(str, 7), str2);
    }

    public static float m(String str, String str2) {
        int length;
        if (str.length() == 0 || str2.length() == 0) {
            return 0.0f;
        }
        if (str.equals(str2)) {
            return 1.0f;
        }
        if (str.length() == 0) {
            length = str2.length();
        } else if (str2.length() == 0) {
            length = str.length();
        } else {
            int length2 = str2.length() + 1;
            int[] iArr = new int[length2];
            for (int i = 0; i < length2; i++) {
                iArr[i] = i;
            }
            int[] iArr2 = new int[str2.length() + 1];
            int length3 = str.length();
            if (1 <= length3) {
                int i2 = 1;
                while (true) {
                    iArr2[0] = i2;
                    int length4 = str2.length();
                    if (1 <= length4) {
                        int i3 = 1;
                        while (true) {
                            int i4 = i3 - 1;
                            iArr2[i3] = Math.min(iArr2[i4] + 1, Math.min(iArr[i3] + 1, iArr[i4] + (str.charAt(i2 + (-1)) == str2.charAt(i4) ? 0 : 1)));
                            if (i3 == length4) {
                                break;
                            }
                            i3++;
                        }
                    }
                    AbstractC0450Ei.o(0, 0, 14, iArr2, iArr);
                    if (i2 == length3) {
                        break;
                    }
                    i2++;
                }
            }
            length = iArr[str2.length()];
        }
        return 1.0f - (length / Math.max(str.length(), str2.length()));
    }
}
