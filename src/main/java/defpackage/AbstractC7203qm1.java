package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: qm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7203qm1 {
    public static final float a = 400;
    public static final float b = 240;
    public static final RF2 c = new RF2(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, (InterfaceC5939m40) null, 6);

    public static final void a(float f, int i, long j, long j2, JN jn, C7639sQ c7639sQ, InterfaceC3170bi1 interfaceC3170bi1, E92 e92, UU2 uu2) {
        int i2;
        c7639sQ.d0(-151557245);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(null) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(uu2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.g(e92) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.f(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.f(j2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= c7639sQ.d(f) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= c7639sQ.i(jn) ? 8388608 : 4194304;
        }
        if ((4793491 & i2) == 4793490 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            int i3 = i2 >> 6;
            AbstractC0169Bp2.a(d.o(interfaceC3170bi1, b, 0.0f, AbstractC4864i30.b, 10).k(C2527Yh1.b).k(d.b), e92, j, j2, f, 0.0f, null, ZF2.m(669057502, c7639sQ, new S8(c7639sQ.l(CQ.l) == EnumC8144uI0.P, uu2, jn)), c7639sQ, (i3 & 112) | 12582912 | (i3 & 896) | (i3 & 7168) | (i3 & 57344), 96);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5595km1(uu2, interfaceC3170bi1, e92, j, j2, f, jn, i);
        }
    }

    public static final void b(float f, int i, long j, long j2, JN jn, C7639sQ c7639sQ, InterfaceC3170bi1 interfaceC3170bi1, E92 e92, UU2 uu2) {
        int i2;
        long jB;
        UU2 c8700wN0;
        E92 e93;
        float f2;
        int i3;
        float f3;
        E92 e94;
        UU2 uu3;
        long j3;
        c7639sQ.d0(1001163336);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        int i4 = i2 | 24576;
        if ((196608 & i) == 0) {
            i4 = 90112 | i2;
        }
        if ((1572864 & i) == 0) {
            i4 |= c7639sQ.i(jn) ? 1048576 : 524288;
        }
        if ((599187 & i4) == 599186 && c7639sQ.F()) {
            c7639sQ.V();
            f3 = f;
            j3 = j2;
            e94 = e92;
            uu3 = uu2;
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                float f4 = AbstractC4864i30.a;
                float f5 = AbstractC7470rm1.a;
                E92 e92A = I92.a(7, c7639sQ);
                jB = BM.b(j, c7639sQ);
                float f6 = AbstractC4864i30.a;
                WeakHashMap weakHashMap = C7930tV2.v;
                int i5 = i4 & (-466033);
                c8700wN0 = new C8700wN0(UF0.o(c7639sQ).g, Eg3.g | Eg3.b);
                e93 = e92A;
                f2 = f6;
                i3 = i5;
            } else {
                c7639sQ.V();
                int i6 = i4 & (-466033);
                jB = j2;
                e93 = e92;
                c8700wN0 = uu2;
                i3 = i6;
                f2 = f;
            }
            c7639sQ.s();
            int i7 = i3 << 6;
            a(f2, 6 | (i7 & 896) | (57344 & i7) | (i7 & 3670016) | ((i3 << 3) & 29360128), j, jB, jn, c7639sQ, interfaceC3170bi1, e93, c8700wN0);
            long j4 = jB;
            f3 = f2;
            e94 = e93;
            uu3 = c8700wN0;
            j3 = j4;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5595km1(interfaceC3170bi1, e94, j, j3, f3, uu3, jn, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x021e  */
    /* JADX WARN: Code duplicated, block: B:104:0x023f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0243  */
    /* JADX WARN: Code duplicated, block: B:116:0x0263  */
    /* JADX WARN: Code duplicated, block: B:119:0x0268  */
    /* JADX WARN: Code duplicated, block: B:120:0x026d  */
    /* JADX WARN: Code duplicated, block: B:124:0x028f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0295  */
    /* JADX WARN: Code duplicated, block: B:130:0x029f A[PHI: r31
  0x029f: PHI (r31v3 int) = (r31v1 int), (r31v4 int) binds: [B:129:0x029d, B:127:0x0298] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:131:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:140:0x02da  */
    /* JADX WARN: Code duplicated, block: B:142:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:148:0x02ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:152:0x0309  */
    /* JADX WARN: Code duplicated, block: B:154:0x030f  */
    /* JADX WARN: Code duplicated, block: B:160:0x0324 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x0326  */
    /* JADX WARN: Code duplicated, block: B:164:0x033c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0342  */
    /* JADX WARN: Code duplicated, block: B:172:0x0357 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x0359  */
    /* JADX WARN: Code duplicated, block: B:176:0x0379  */
    /* JADX WARN: Code duplicated, block: B:178:0x0380  */
    /* JADX WARN: Code duplicated, block: B:180:0x0386  */
    /* JADX WARN: Code duplicated, block: B:183:0x0396  */
    /* JADX WARN: Code duplicated, block: B:185:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:191:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:193:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:195:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:71:0x0124  */
    /* JADX WARN: Code duplicated, block: B:74:0x013c  */
    /* JADX WARN: Code duplicated, block: B:75:0x013e  */
    /* JADX WARN: Code duplicated, block: B:78:0x015b  */
    /* JADX WARN: Code duplicated, block: B:79:0x015e  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x0203  */
    public static final void c(JN jn, InterfaceC3170bi1 interfaceC3170bi1, C5398k30 c5398k30, boolean z, long j, JN jn2, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        long jB;
        InterfaceC3170bi1 interfaceC3170bi2;
        String str;
        boolean z2;
        boolean zG;
        Object objQ;
        boolean z3;
        C9274yW2 c9274yW2;
        boolean z4;
        String str2;
        InterfaceC3170bi1 interfaceC3170bi3;
        C1413Np c1413Np;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        boolean z5;
        MP mp;
        MP mp2;
        MP mp3;
        MP mp4;
        InterfaceC2611Zc1 interfaceC2611Zc1E2;
        int i5;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        boolean z6;
        boolean zI;
        Object objQ2;
        C6536oI c6536oI;
        int i6;
        boolean z7;
        boolean z8;
        Object objQ3;
        int i7;
        int i8;
        boolean z9;
        Object objQ4;
        boolean zG2;
        Object objQ5;
        boolean zG3;
        Object objQ6;
        InterfaceC2611Zc1 interfaceC2611Zc1;
        int i9;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        int i10;
        long j2;
        c7639sQ.d0(-1169303680);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(jn) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i11 = i2 | 48;
        if ((i & 384) == 0) {
            i11 |= c7639sQ.g(c5398k30) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i11 |= c7639sQ.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i11 |= 8192;
        }
        if ((196608 & i) == 0) {
            i11 |= c7639sQ.i(jn2) ? 131072 : 65536;
        }
        if ((74899 & i11) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi3 = interfaceC3170bi1;
            j2 = j;
        } else {
            c7639sQ.X();
            int i12 = i & 1;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            if (i12 == 0 || c7639sQ.D()) {
                float f = AbstractC4864i30.a;
                i3 = i11 & (-57345);
                jB = C8427vM.b(0.32f, BM.d(30, c7639sQ));
                interfaceC3170bi2 = c2527Yh1;
            } else {
                c7639sQ.V();
                i3 = i11 & (-57345);
                interfaceC3170bi2 = interfaceC3170bi1;
                jB = j;
            }
            int i13 = i3;
            c7639sQ.s();
            Object objQ7 = c7639sQ.Q();
            C6536oI c6536oI2 = C6300nQ.a;
            if (objQ7 == c6536oI2) {
                objQ7 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ7).O;
            String strE = AbstractC6756p63.e(R.string.navigation_menu, c7639sQ);
            GY gy = (GY) c7639sQ.l(CQ.f);
            Object objQ8 = c7639sQ.Q();
            if (objQ8 == c6536oI2) {
                objQ8 = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ8);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ8;
            boolean zG4 = c7639sQ.g(gy);
            Object objQ9 = c7639sQ.Q();
            if (zG4 || objQ9 == c6536oI2) {
                objQ9 = Xe3.c(0.0f);
                c7639sQ.l0(objQ9);
            }
            C8054ty1 c8054ty1 = (C8054ty1) objQ9;
            int i14 = (i13 & 896) ^ 384;
            if (i14 <= 256 || !c7639sQ.g(c5398k30)) {
                str = strE;
                if ((i13 & 384) != 256) {
                    z2 = false;
                }
                zG = z2 | c7639sQ.g(gy);
                objQ = c7639sQ.Q();
                if (zG || objQ == c6536oI2) {
                    objQ = new C5806la1(5, c5398k30, gy);
                    c7639sQ.l0(objQ);
                }
                A03.j((InterfaceC0035Ai0) objQ, c7639sQ);
                if (c7639sQ.l(CQ.l) == EnumC8144uI0.P) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi2.k(d.c);
                c9274yW2 = c5398k30.a;
                EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.P;
                AW2 aw2 = (AW2) c9274yW2.f;
                if (((C9126xy1) c9274yW2.l).getValue() != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                str2 = str;
                interfaceC3170bi3 = interfaceC3170bi2;
                InterfaceC3170bi1 interfaceC3170bi1A = O20.a(interfaceC3170bi1K, aw2, enumC1855Rv1, z, null, z4, new C7035q9(c9274yW2, null), z3, 32);
                c1413Np = C8289uq0.O;
                interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z5 = c7639sQ.a instanceof InterfaceC5041ii;
                if (z5) {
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
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                i5 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                if (z5) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                jn2.j(c7639sQ, Integer.valueOf((i13 >> 15) & 14));
                c7639sQ.r(true);
                boolean zC = c5398k30.c();
                if ((i13 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zI = z6 | ((i14 <= 256 && c7639sQ.g(c5398k30)) || (i13 & 384) == 256) | c7639sQ.i(wu);
                objQ2 = c7639sQ.Q();
                if (zI) {
                    c6536oI = c6536oI2;
                } else {
                    c6536oI = c6536oI2;
                    if (objQ2 == c6536oI) {
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ2;
                    boolean zG5 = c7639sQ.g(c8054ty1);
                    if (i14 > 256 || !c7639sQ.g(c5398k30)) {
                        i6 = i14;
                        if ((i13 & 384) != 256) {
                            z7 = false;
                        }
                        z8 = z7 | zG5;
                        objQ3 = c7639sQ.Q();
                        if (!z8 || objQ3 == c6536oI) {
                            i7 = 6;
                            objQ3 = new C5806la1(i7, c5398k30, c8054ty1);
                            c7639sQ.l0(objQ3);
                        } else {
                            i7 = 6;
                        }
                        i8 = i6;
                        e(zC, interfaceC0035Ai0, (InterfaceC0035Ai0) objQ3, jB, c7639sQ, 0);
                        z9 = (i8 <= 256 && c7639sQ.g(c5398k30)) || (i13 & 384) == 256;
                        objQ4 = c7639sQ.Q();
                        if (z9 || objQ4 == c6536oI) {
                            objQ4 = new C2650Zm0(c5398k30, 29);
                            c7639sQ.l0(objQ4);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1I = a.i(c2527Yh1, (InterfaceC0139Bi0) objQ4);
                        zG2 = c7639sQ.g(str2) | ((i8 <= 256 && c7639sQ.g(c5398k30)) || (i13 & 384) == 256) | c7639sQ.i(wu);
                        objQ5 = c7639sQ.Q();
                        if (zG2 || objQ5 == c6536oI) {
                            objQ5 = new C7081qK0(str2, c5398k30, (C3639dU) wu, 12);
                            c7639sQ.l0(objQ5);
                        }
                        boolean z10 = false;
                        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1I, false, (InterfaceC0139Bi0) objQ5);
                        if ((i8 <= 256 && c7639sQ.g(c5398k30)) || (i13 & 384) == 256) {
                            z10 = true;
                        }
                        zG3 = z10 | c7639sQ.g(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0350: ARITH (r6v26 'zG3' boolean) = (r6v25 'z10' boolean) | (wrap boolean:0x034c: INVOKE (r47v0 'c7639sQ' sQ), (r36v0 java.lang.Object) VIRTUAL call: sQ.g(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) in method: qm1.c(JN, bi1, k30, boolean, long, JN, sQ, int):void, file: classes.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r36v0 java.lang.Object
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 1001
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC7203qm1.c(JN, bi1, k30, boolean, long, JN, sQ, int):void");
                    }

                    public static final void d(JN jn, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, E92 e92, C4722hX c4722hX, C1703Qj1 c1703Qj1, C7639sQ c7639sQ, int i) {
                        int i2;
                        int i3;
                        E92 e92A;
                        C1703Qj1 c1703Qj2;
                        E92 e93;
                        C1703Qj1 c1703Qj3;
                        c7639sQ.d0(-1304626543);
                        if ((i & 6) == 0) {
                            i2 = (c7639sQ.i(jn) ? 4 : 2) | i;
                        } else {
                            i2 = i;
                        }
                        if ((i & 48) == 0) {
                            i2 |= c7639sQ.h(z) ? 32 : 16;
                        }
                        if ((i & 384) == 0) {
                            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                        }
                        if ((i & 3072) == 0) {
                            i2 |= c7639sQ.g(interfaceC3170bi1) ? 2048 : 1024;
                        }
                        if ((i & 24576) == 0) {
                            i2 |= c7639sQ.i(interfaceC0555Fi0) ? 16384 : 8192;
                        }
                        if ((196608 & i) == 0) {
                            i2 |= c7639sQ.i(interfaceC0555Fi1) ? 131072 : 65536;
                        }
                        if ((1572864 & i) == 0) {
                            i2 |= 524288;
                        }
                        if ((12582912 & i) == 0) {
                            i2 |= c7639sQ.g(c4722hX) ? 8388608 : 4194304;
                        }
                        int i4 = i2 | 100663296;
                        if ((38347923 & i4) == 38347922 && c7639sQ.F()) {
                            c7639sQ.V();
                            e93 = e92;
                            c1703Qj3 = c1703Qj1;
                        } else {
                            c7639sQ.X();
                            if ((i & 1) == 0 || c7639sQ.D()) {
                                float f = AbstractC7470rm1.a;
                                i3 = i4 & (-3670017);
                                e92A = I92.a(5, c7639sQ);
                                c1703Qj2 = null;
                            } else {
                                c7639sQ.V();
                                i3 = i4 & (-3670017);
                                e92A = e92;
                                c1703Qj2 = c1703Qj1;
                            }
                            c7639sQ.s();
                            InterfaceC3170bi1 interfaceC3170bi1D = d.d(d.h(AbstractC5673l42.b(interfaceC3170bi1, false, C0880Il1.Z), AbstractC7470rm1.a, 0.0f, 2), 1.0f);
                            int i5 = i3 >> 3;
                            c4722hX.getClass();
                            c7639sQ.b0(-433512770);
                            InterfaceC6123mk1 interfaceC6123mk1O = T03.o(new C8427vM(z ? c4722hX.e : c4722hX.f), c7639sQ);
                            c7639sQ.r(false);
                            AbstractC0169Bp2.b(z, interfaceC0035Ai0, interfaceC3170bi1D, false, e92A, ((C8427vM) interfaceC6123mk1O.getValue()).a, 0.0f, null, c1703Qj2, ZF2.m(191488423, c7639sQ, new C0694Gr(interfaceC0555Fi0, c4722hX, z, interfaceC0555Fi1, jn, 4)), c7639sQ, i5 & 126, 968);
                            e93 = e92A;
                            c1703Qj3 = c1703Qj2;
                        }
                        BO1 bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C1203Lo0(jn, z, interfaceC0035Ai0, interfaceC3170bi1, interfaceC0555Fi0, interfaceC0555Fi1, e93, c4722hX, c1703Qj3, i);
                        }
                    }

                    public static final void e(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, long j, C7639sQ c7639sQ, int i) {
                        int i2;
                        c7639sQ.d0(2106487387);
                        if ((i & 6) == 0) {
                            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
                        } else {
                            i2 = i;
                        }
                        if ((i & 48) == 0) {
                            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
                        }
                        if ((i & 384) == 0) {
                            i2 |= c7639sQ.i(interfaceC0035Ai1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                        }
                        if ((i & 3072) == 0) {
                            i2 |= c7639sQ.f(j) ? 2048 : 1024;
                        }
                        if ((i2 & 1171) == 1170 && c7639sQ.F()) {
                            c7639sQ.V();
                        } else {
                            String strE = AbstractC6756p63.e(R.string.close_drawer, c7639sQ);
                            c7639sQ.b0(-1784754787);
                            Object obj = C6300nQ.a;
                            InterfaceC3170bi1 interfaceC3170bi1B = C2527Yh1.b;
                            if (z) {
                                int i3 = i2 & 112;
                                boolean z2 = i3 == 32;
                                Object objQ = c7639sQ.Q();
                                if (z2 || objQ == obj) {
                                    objQ = new C6935pm1(interfaceC0035Ai0, null);
                                    c7639sQ.l0(objQ);
                                }
                                InterfaceC3170bi1 interfaceC3170bi1A = AbstractC2456Xp2.a(interfaceC3170bi1B, interfaceC0035Ai0, (InterfaceC0555Fi0) objQ);
                                boolean zG = (i3 == 32) | c7639sQ.g(strE);
                                Object objQ2 = c7639sQ.Q();
                                if (zG || objQ2 == obj) {
                                    objQ2 = new C1279Mh1(1, interfaceC0035Ai0, strE);
                                    c7639sQ.l0(objQ2);
                                }
                                interfaceC3170bi1B = AbstractC5673l42.b(interfaceC3170bi1A, true, (InterfaceC0139Bi0) objQ2);
                            }
                            c7639sQ.r(false);
                            InterfaceC3170bi1 interfaceC3170bi1K = d.c.k(interfaceC3170bi1B);
                            boolean z3 = ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
                            Object objQ3 = c7639sQ.Q();
                            if (z3 || objQ3 == obj) {
                                objQ3 = new C3252c20(j, interfaceC0035Ai1, 7);
                                c7639sQ.l0(objQ3);
                            }
                            AbstractC6106mg3.a(interfaceC3170bi1K, (InterfaceC0139Bi0) objQ3, c7639sQ, 0);
                        }
                        BO1 bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C0475Eo0(z, interfaceC0035Ai0, interfaceC0035Ai1, j, i);
                        }
                    }

                    public static final C5398k30 f(C7639sQ c7639sQ) {
                        C0880Il1 c0880Il1 = C0880Il1.a0;
                        Object[] objArr = new Object[0];
                        MP mp = MP.o0;
                        C2265Vu c2265Vu = new C2265Vu(1, c0880Il1);
                        YJ1 yj1 = AbstractC3389cY1.a;
                        YJ1 yj2 = new YJ1(16, mp, c2265Vu);
                        boolean zG = c7639sQ.g(c0880Il1);
                        Object objQ = c7639sQ.Q();
                        if (zG || objQ == C6300nQ.a) {
                            objQ = new C5806la1(c0880Il1);
                            c7639sQ.l0(objQ);
                        }
                        return (C5398k30) AbstractC6374ng3.d(objArr, yj2, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4);
                    }
                }
