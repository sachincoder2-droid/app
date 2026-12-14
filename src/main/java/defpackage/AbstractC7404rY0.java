package defpackage;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.c;
import androidx.compose.ui.focus.a;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: rY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7404rY0 {
    public static final float[][] a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] c = {95.047f, 100.0f, 108.883f};
    public static final float[][] d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* JADX WARN: Code duplicated, block: B:188:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:226:0x04da  */
    /* JADX WARN: Code duplicated, block: B:231:0x0528  */
    /* JADX WARN: Code duplicated, block: B:245:0x0577  */
    /* JADX WARN: Code duplicated, block: B:251:0x05af  */
    /* JADX WARN: Code duplicated, block: B:254:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:255:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:258:0x05df  */
    /* JADX WARN: Code duplicated, block: B:259:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:265:0x060a  */
    /* JADX WARN: Code duplicated, block: B:268:0x062e  */
    /* JADX WARN: Code duplicated, block: B:269:0x0639  */
    /* JADX WARN: Code duplicated, block: B:272:0x0667  */
    /* JADX WARN: Code duplicated, block: B:273:0x0669  */
    /* JADX WARN: Code duplicated, block: B:279:0x067e  */
    /* JADX WARN: Code duplicated, block: B:282:0x069c  */
    /* JADX WARN: Code duplicated, block: B:283:0x069e  */
    /* JADX WARN: Code duplicated, block: B:286:0x06af  */
    /* JADX WARN: Code duplicated, block: B:287:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:293:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:296:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:297:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:300:0x0704  */
    /* JADX WARN: Code duplicated, block: B:301:0x0706  */
    /* JADX WARN: Code duplicated, block: B:304:0x0713  */
    /* JADX WARN: Code duplicated, block: B:305:0x0715  */
    /* JADX WARN: Code duplicated, block: B:316:0x0746  */
    /* JADX WARN: Code duplicated, block: B:319:0x074e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:322:0x0760  */
    /* JADX WARN: Code duplicated, block: B:325:0x0793 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:331:0x07af  */
    /* JADX WARN: Code duplicated, block: B:334:0x07ca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:335:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:338:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:339:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:342:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:344:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:350:0x080a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:353:0x0814  */
    /* JADX WARN: Code duplicated, block: B:356:0x083a  */
    /* JADX WARN: Code duplicated, block: B:357:0x083d  */
    /* JADX WARN: Code duplicated, block: B:360:0x087b  */
    /* JADX WARN: Code duplicated, block: B:362:0x0881  */
    /* JADX WARN: Code duplicated, block: B:368:0x0897 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:369:0x0899  */
    /* JADX WARN: Code duplicated, block: B:372:0x0906  */
    /* JADX WARN: Code duplicated, block: B:379:0x0925  */
    /* JADX WARN: Code duplicated, block: B:381:0x0929  */
    /* JADX WARN: Code duplicated, block: B:383:0x092f  */
    /* JADX WARN: Code duplicated, block: B:384:0x0931  */
    /* JADX WARN: Code duplicated, block: B:386:0x093f  */
    public static final void a(C6775pA2 c6775pA2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, ZA2 za2, InterfaceC9234yM2 interfaceC9234yM2, InterfaceC0139Bi0 interfaceC0139Bi1, C1703Qj1 c1703Qj1, AbstractC8032tt abstractC8032tt, boolean z, int i, int i2, C8593vz0 c8593vz0, C8940xG0 c8940xG0, boolean z2, boolean z3, InterfaceC0659Gi0 interfaceC0659Gi0, C7639sQ c7639sQ, int i3, int i4) {
        int i5;
        int i6;
        Object obj;
        Object de2;
        Object obj2;
        C8382vA2 c8382vA2;
        PG2 pg2;
        boolean zI;
        Object objQ;
        C0490Es c0490Es;
        InterfaceC2247Vp1 interfaceC2247Vp1;
        C8382vA2 c8382vA3;
        C4901iA2 c4901iA2;
        boolean z4;
        InterfaceC6123mk1 interfaceC6123mk1O;
        C8382vA2 c8382vA4;
        C4901iA2 c4901iA3;
        boolean zG;
        Object objQ2;
        boolean zI2;
        int i7;
        Object obj3;
        InterfaceC3170bi1 interfaceC3170bi1A;
        int i8;
        int i9;
        InterfaceC2247Vp1 interfaceC2247Vp2;
        boolean z5;
        Object objQ3;
        InterfaceC2247Vp1 interfaceC2247Vp3;
        int i10;
        InterfaceC0139Bi0 interfaceC0139Bi2;
        int i11;
        InterfaceC3170bi1 interfaceC3170bi1A2;
        int i12;
        InterfaceC2247Vp1 interfaceC2247Vp4;
        int i13;
        Object obj4;
        int i14;
        int i15;
        int i16;
        Object objQ4;
        SU2 su2;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i17;
        boolean z10;
        boolean z11;
        Object objQ5;
        InterfaceC2247Vp1 interfaceC2247Vp5;
        C4901iA2 c4901iA4;
        boolean z12;
        C4901iA2 c4901iA5;
        boolean zI3;
        Object obj5;
        boolean z13;
        int i18;
        boolean z14;
        Object objQ6;
        int i19;
        boolean z15;
        boolean z16;
        boolean zI4;
        Object objQ7;
        InterfaceC3170bi1 interfaceC3170bi2;
        InterfaceC3170bi1 interfaceC3170bi1A3;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        c7639sQ.d0(-958708118);
        if ((i3 & 6) == 0) {
            i5 = (c7639sQ.g(c6775pA2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        int i20 = i3 & 384;
        int i21 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        if (i20 == 0) {
            i5 |= c7639sQ.g(interfaceC3170bi1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= c7639sQ.g(za2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= c7639sQ.g(interfaceC9234yM2) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= c7639sQ.i(interfaceC0139Bi1) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= c7639sQ.g(c1703Qj1) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= c7639sQ.g(abstractC8032tt) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= c7639sQ.h(z) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= c7639sQ.e(i) ? 536870912 : 268435456;
        }
        int i22 = i5;
        if ((i4 & 6) == 0) {
            i6 = i4 | (c7639sQ.e(i2) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c7639sQ.g(c8593vz0) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            if (!c7639sQ.g(c8940xG0)) {
                i21 = 128;
            }
            i6 |= i21;
        }
        if ((i4 & 3072) == 0) {
            i6 |= c7639sQ.h(z2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= c7639sQ.h(z3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= c7639sQ.i(interfaceC0659Gi0) ? 131072 : 65536;
        }
        int i23 = i6;
        if ((i22 & 306783379) == 306783378 && (74899 & i23) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i3 & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            Object objQ8 = c7639sQ.Q();
            Object obj6 = C6300nQ.a;
            Object obj7 = objQ8;
            if (objQ8 == obj6) {
                Object c0335Df0 = new C0335Df0();
                c7639sQ.l0(c0335Df0);
                obj7 = c0335Df0;
            }
            C0335Df0 c0335Df1 = (C0335Df0) obj7;
            Object objQ9 = c7639sQ.Q();
            Object obj8 = objQ9;
            if (objQ9 == obj6) {
                C3073bM0 c3073bM0 = AbstractC3340cM0.a;
                Object c0006Ab = new C0006Ab();
                c7639sQ.l0(c0006Ab);
                obj8 = c0006Ab;
            }
            C0006Ab c0006Ab2 = (C0006Ab) obj8;
            Object objQ10 = c7639sQ.Q();
            Object obj9 = objQ10;
            if (objQ10 == obj6) {
                Object c8382vA5 = new C8382vA2(c0006Ab2);
                c7639sQ.l0(c8382vA5);
                obj9 = c8382vA5;
            }
            C8382vA2 c8382vA6 = (C8382vA2) obj9;
            GY gy = (GY) c7639sQ.l(CQ.f);
            InterfaceC7175qg0 interfaceC7175qg0 = (InterfaceC7175qg0) c7639sQ.l(CQ.i);
            long j = ((UA2) c7639sQ.l(VA2.a)).b;
            InterfaceC9045xf0 interfaceC9045xf0 = (InterfaceC9045xf0) c7639sQ.l(CQ.g);
            SU2 su3 = (SU2) c7639sQ.l(CQ.r);
            InterfaceC0141Bi2 interfaceC0141Bi2 = (InterfaceC0141Bi2) c7639sQ.l(CQ.n);
            Object obj10 = (i == 1 && !z && c8593vz0.a) ? EnumC1855Rv1.P : EnumC1855Rv1.O;
            Object[] objArr = {obj10};
            YJ1 yj1 = C4365gA2.f;
            boolean zG2 = c7639sQ.g(obj10);
            Object objQ11 = c7639sQ.Q();
            if (zG2 || objQ11 == obj6) {
                Object c8864x = new C8864x(obj10, 21);
                c7639sQ.l0(c8864x);
                obj = c8864x;
            } else {
                obj = objQ11;
            }
            C4365gA2 c4365gA2 = (C4365gA2) AbstractC6374ng3.d(objArr, yj1, (InterfaceC0035Ai0) obj, c7639sQ, 0, 4);
            int i24 = i22 & 14;
            boolean z17 = ((i22 & 57344) == 16384) | (i24 == 4);
            Object objQ12 = c7639sQ.Q();
            if (z17 || objQ12 == obj6) {
                DE2 de2A = OJ2.a(interfaceC9234yM2, c6775pA2.a);
                SA2 sa2 = c6775pA2.c;
                if (sa2 != null) {
                    long j2 = sa2.a;
                    int i25 = SA2.c;
                    InterfaceC2247Vp1 interfaceC2247Vp6 = de2A.b;
                    int iD = interfaceC2247Vp6.d((int) (j2 >> 32));
                    int iD2 = interfaceC2247Vp6.d((int) (j2 & 4294967295L));
                    int iMin = Math.min(iD, iD2);
                    int iMax = Math.max(iD, iD2);
                    C0742Hd c0742Hd = new C0742Hd(de2A.a);
                    c0742Hd.a(new C7192qj2(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, C0521Ez2.c, null, 61439), iMin, iMax);
                    de2 = new DE2(c0742Hd.g(), interfaceC2247Vp6);
                } else {
                    de2 = de2A;
                }
                c7639sQ.l0(de2);
                obj2 = de2;
            } else {
                obj2 = objQ12;
                i24 = i24;
                c4365gA2 = c4365gA2;
            }
            DE2 de3 = (DE2) obj2;
            C0950Jd c0950Jd = de3.a;
            BO1 bo1C = c7639sQ.C();
            if (bo1C == null) {
                throw new IllegalStateException("no recompose scope found".toString());
            }
            bo1C.a |= 1;
            boolean zG3 = c7639sQ.g(interfaceC0141Bi2);
            Object objQ13 = c7639sQ.Q();
            if (zG3 || objQ13 == obj6) {
                Object c3875eM0 = new C3875eM0(new C0729Gz2(c0950Jd, za2, Reader.READ_DONE, 1, z, 1, gy, interfaceC7175qg0, Q50.O), bo1C, interfaceC0141Bi2);
                c7639sQ.l0(c3875eM0);
                objQ13 = c3875eM0;
            }
            C3875eM0 c3875eM1 = (C3875eM0) objQ13;
            c3875eM1.h(c6775pA2.a, c0950Jd, za2, z, gy, interfaceC7175qg0, interfaceC0139Bi0, c8940xG0, interfaceC9045xf0, j);
            c3875eM1.d.J(c6775pA2, c3875eM1.e);
            Object objQ14 = c7639sQ.Q();
            Object obj11 = objQ14;
            if (objQ14 == obj6) {
                Object pg3 = new PG2();
                c7639sQ.l0(pg3);
                obj11 = pg3;
            }
            PG2 pg4 = (PG2) obj11;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (pg4.f) {
                pg4.e = Long.valueOf(jCurrentTimeMillis);
                pg4.a(c6775pA2);
            } else {
                Long l = pg4.e;
                if (jCurrentTimeMillis > (l != null ? l.longValue() : 0L) + ((long) 5000)) {
                    pg4.e = Long.valueOf(jCurrentTimeMillis);
                    pg4.a(c6775pA2);
                }
            }
            Object objQ15 = c7639sQ.Q();
            Object obj12 = objQ15;
            if (objQ15 == obj6) {
                Object c4901iA6 = new C4901iA2(pg4);
                c7639sQ.l0(c4901iA6);
                obj12 = c4901iA6;
            }
            C4901iA2 c4901iA7 = (C4901iA2) obj12;
            InterfaceC2247Vp1 interfaceC2247Vp7 = de3.b;
            c4901iA7.b = interfaceC2247Vp7;
            c4901iA7.f = interfaceC9234yM2;
            c4901iA7.c = c3875eM1.t;
            c4901iA7.d = c3875eM1;
            c4901iA7.s(c6775pA2);
            c4901iA7.g = (InterfaceC6268nI) c7639sQ.l(CQ.d);
            c4901iA7.h = (InterfaceC2763aB2) c7639sQ.l(CQ.o);
            c4901iA7.i = (InterfaceC2142Up0) c7639sQ.l(CQ.j);
            c4901iA7.j = c0335Df1;
            boolean z18 = !z3;
            c4901iA7.p(z18);
            c4901iA7.q(z2);
            Object objQ16 = c7639sQ.Q();
            Object objJ = objQ16;
            if (objQ16 == obj6) {
                objJ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objJ).O;
            Object objQ17 = c7639sQ.Q();
            Object obj13 = objQ17;
            if (objQ17 == obj6) {
                Object c0490Es2 = new C0490Es();
                c7639sQ.l0(c0490Es2);
                obj13 = c0490Es2;
            }
            C0490Es c0490Es3 = (C0490Es) obj13;
            int i26 = i23 & 7168;
            boolean zI5 = c7639sQ.i(c3875eM1) | (i26 == 2048);
            int i27 = i23 & 57344;
            int i28 = i24;
            boolean zI6 = zI5 | (i27 == 16384) | c7639sQ.i(c8382vA6) | (i28 == 4);
            int i29 = (i23 & 112) ^ 48;
            if (i29 > 32) {
                c8382vA2 = c8382vA6;
                if (c7639sQ.g(c8593vz0)) {
                    pg2 = pg4;
                }
                zI = zI6 | z | c7639sQ.i(interfaceC2247Vp7) | c7639sQ.i(wu) | c7639sQ.i(c0490Es3) | c7639sQ.i(c4901iA7);
                objQ = c7639sQ.Q();
                if (!zI || objQ == obj6) {
                    c0490Es = c0490Es3;
                    interfaceC2247Vp1 = interfaceC2247Vp7;
                    c8382vA3 = c8382vA2;
                    c4901iA2 = c4901iA7;
                    Object au = new AU(c3875eM1, z2, z3, c8382vA3, c6775pA2, c8593vz0, interfaceC2247Vp1, c4901iA2, wu, c0490Es);
                    c7639sQ.l0(au);
                    objQ = au;
                } else {
                    c0490Es = c0490Es3;
                    interfaceC2247Vp1 = interfaceC2247Vp7;
                    c4901iA2 = c4901iA7;
                    c8382vA3 = c8382vA2;
                }
                InterfaceC3170bi1 interfaceC3170bi1A4 = c.a(a.b(a.a(c2527Yh1, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x051e: INVOKE (r8v7 'interfaceC3170bi1A4' bi1) = 
                      (wrap bi1:0x0516: INVOKE 
                      (wrap bi1:0x0512: INVOKE (r0v0 'c2527Yh1' Yh1), (r39v1 ?? I:??[OBJECT, ARRAY]) STATIC call: androidx.compose.ui.focus.a.a(bi1, Df0):bi1 A[MD:(bi1, Df0):bi1 (m), WRAPPED])
                      (wrap Bi0:0x050e: CHECK_CAST (Bi0) (r4v26 'objQ' java.lang.Object))
                     STATIC call: androidx.compose.ui.focus.a.b(bi1, Bi0):bi1 A[MD:(bi1, Bi0):bi1 (m), WRAPPED])
                      (r103v0 'z2' boolean)
                      (r96v0 'c1703Qj1' Qj1)
                     STATIC call: androidx.compose.foundation.c.a(bi1, boolean, Qj1):bi1 A[DECLARE_VAR, MD:(bi1, boolean, Qj1):bi1 (m)] in method: rY0.a(pA2, Bi0, bi1, ZA2, yM2, Bi0, Qj1, tt, boolean, int, int, vz0, xG0, boolean, boolean, Gi0, sQ, int, int):void, file: classes2.dex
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
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r39v1 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2509
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC7404rY0.a(pA2, Bi0, bi1, ZA2, yM2, Bi0, Qj1, tt, boolean, int, int, vz0, xG0, boolean, boolean, Gi0, sQ, int, int):void");
            }

            public static final void b(InterfaceC3170bi1 interfaceC3170bi1, C4901iA2 c4901iA2, JN jn, C7639sQ c7639sQ, int i) {
                int i2;
                c7639sQ.d0(-20551815);
                if ((i & 6) == 0) {
                    i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= c7639sQ.i(c4901iA2) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= c7639sQ.i(jn) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                }
                if ((i2 & 147) == 146 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, true);
                    int i3 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1);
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    PU0.c(c4901iA2, jn, c7639sQ, (i2 >> 3) & 126);
                    c7639sQ.r(true);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new B1((Object) interfaceC3170bi1, (Object) c4901iA2, (Object) jn, i, 17);
                }
            }

            /* JADX WARN: Code duplicated, block: B:50:0x011e  */
            public static final void c(C4901iA2 c4901iA2, C7639sQ c7639sQ, int i) {
                int i2;
                C0729Gz2 c0729Gz2;
                int i3 = 1;
                int i4 = 0;
                int i5 = 4;
                c7639sQ.d0(-1436003720);
                if ((i & 6) == 0) {
                    i2 = (c7639sQ.i(c4901iA2) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i2 & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C3875eM0 c3875eM0 = c4901iA2.d;
                    if (c3875eM0 == null || !((Boolean) c3875eM0.o.getValue()).booleanValue()) {
                        c7639sQ.b0(-284257090);
                        c7639sQ.r(false);
                    } else {
                        C3875eM0 c3875eM1 = c4901iA2.d;
                        C0950Jd c0950Jd = (c3875eM1 == null || (c0729Gz2 = c3875eM1.a) == null) ? null : c0729Gz2.a;
                        if (c0950Jd == null || c0950Jd.O.length() <= 0) {
                            c7639sQ.b0(-284257090);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(-285446808);
                            boolean zG = c7639sQ.g(c4901iA2);
                            Object objQ = c7639sQ.Q();
                            Object obj = C6300nQ.a;
                            if (zG || objQ == obj) {
                                objQ = new C4633hA2(c4901iA2, i4);
                                c7639sQ.l0(objQ);
                            }
                            InterfaceC0937Iz2 interfaceC0937Iz2 = (InterfaceC0937Iz2) objQ;
                            GY gy = (GY) c7639sQ.l(CQ.f);
                            InterfaceC2247Vp1 interfaceC2247Vp1 = c4901iA2.b;
                            long j = c4901iA2.l().b;
                            int i6 = SA2.c;
                            int iD = interfaceC2247Vp1.d((int) (j >> 32));
                            C3875eM0 c3875eM2 = c4901iA2.d;
                            GA2 ga2 = (c3875eM2 != null ? c3875eM2.d() : null).a;
                            C6298nP1 c6298nP1C = ga2.c(AbstractC9316yf3.i(iD, 0, ga2.a.a.O.length()));
                            long jA = R73.a((gy.C(AbstractC1248Lz2.a) / 2) + c6298nP1C.a, c6298nP1C.d);
                            boolean zF = c7639sQ.f(jA);
                            Object objQ2 = c7639sQ.Q();
                            if (zF || objQ2 == obj) {
                                objQ2 = new GU(jA);
                                c7639sQ.l0(objQ2);
                            }
                            InterfaceC2455Xp1 interfaceC2455Xp1 = (InterfaceC2455Xp1) objQ2;
                            C2527Yh1 c2527Yh1 = C2527Yh1.b;
                            boolean zI = c7639sQ.i(interfaceC0937Iz2) | c7639sQ.i(c4901iA2);
                            Object objQ3 = c7639sQ.Q();
                            if (zI || objQ3 == obj) {
                                objQ3 = new KU(interfaceC0937Iz2, c4901iA2, null);
                                c7639sQ.l0(objQ3);
                            }
                            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC2456Xp2.a(c2527Yh1, interfaceC0937Iz2, (InterfaceC0555Fi0) objQ3);
                            boolean zF2 = c7639sQ.f(jA);
                            Object objQ4 = c7639sQ.Q();
                            if (zF2 || objQ4 == obj) {
                                objQ4 = new C1873Sa(i3, jA);
                                c7639sQ.l0(objQ4);
                            }
                            AbstractC1977Ta.a(interfaceC2455Xp1, AbstractC5673l42.b(interfaceC3170bi1A, false, (InterfaceC0139Bi0) objQ4), 0L, c7639sQ, 0);
                            c7639sQ.r(false);
                        }
                    }
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7550s5(c4901iA2, i, i5);
                }
            }

            public static final void d(C4901iA2 c4901iA2, boolean z, C7639sQ c7639sQ, int i) {
                int i2;
                HA2 ha2D;
                GA2 ga2;
                c7639sQ.d0(626339208);
                if ((i & 6) == 0) {
                    i2 = (c7639sQ.i(c4901iA2) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= c7639sQ.h(z) ? 32 : 16;
                }
                if ((i2 & 19) == 18 && c7639sQ.F()) {
                    c7639sQ.V();
                } else if (z) {
                    c7639sQ.b0(-1286242594);
                    C3875eM0 c3875eM0 = c4901iA2.d;
                    GA2 ga3 = null;
                    if (c3875eM0 != null && (ha2D = c3875eM0.d()) != null && (ga2 = ha2D.a) != null) {
                        C3875eM0 c3875eM1 = c4901iA2.d;
                        if (!(c3875eM1 != null ? c3875eM1.p : true)) {
                            ga3 = ga2;
                        }
                    }
                    if (ga3 == null) {
                        c7639sQ.b0(-1285984396);
                    } else {
                        c7639sQ.b0(-1285984395);
                        if (SA2.b(c4901iA2.l().b)) {
                            c7639sQ.b0(-1679637798);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(-1680616096);
                            int iD = c4901iA2.b.d((int) (c4901iA2.l().b >> 32));
                            int iD2 = c4901iA2.b.d((int) (c4901iA2.l().b & 4294967295L));
                            EnumC6050mU1 enumC6050mU1A = ga3.a(iD);
                            EnumC6050mU1 enumC6050mU1A2 = ga3.a(Math.max(iD2 - 1, 0));
                            C3875eM0 c3875eM2 = c4901iA2.d;
                            if (c3875eM2 == null || !((Boolean) c3875eM2.m.getValue()).booleanValue()) {
                                c7639sQ.b0(-1679975078);
                                c7639sQ.r(false);
                            } else {
                                c7639sQ.b0(-1680216289);
                                AbstractC7951ta3.d(true, enumC6050mU1A, c4901iA2, c7639sQ, ((i2 << 6) & 896) | 6);
                                c7639sQ.r(false);
                            }
                            C3875eM0 c3875eM3 = c4901iA2.d;
                            if (c3875eM3 == null || !((Boolean) c3875eM3.n.getValue()).booleanValue()) {
                                c7639sQ.b0(-1679655654);
                                c7639sQ.r(false);
                            } else {
                                c7639sQ.b0(-1679895904);
                                AbstractC7951ta3.d(false, enumC6050mU1A2, c4901iA2, c7639sQ, ((i2 << 6) & 896) | 6);
                                c7639sQ.r(false);
                            }
                            c7639sQ.r(false);
                        }
                        C3875eM0 c3875eM4 = c4901iA2.d;
                        if (c3875eM4 != null) {
                            boolean z2 = !AbstractC2894ag3.b(c4901iA2.s.a.O, c4901iA2.l().a.O);
                            C9126xy1 c9126xy1 = c3875eM4.l;
                            if (z2) {
                                c9126xy1.setValue(Boolean.FALSE);
                            }
                            if (c3875eM4.b()) {
                                if (((Boolean) c9126xy1.getValue()).booleanValue()) {
                                    c4901iA2.t();
                                } else {
                                    c4901iA2.m();
                                }
                            }
                        }
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(651305535);
                    c7639sQ.r(false);
                    c4901iA2.m();
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new H4(c4901iA2, z, i, 1);
                }
            }

            public static final void e(C3875eM0 c3875eM0) {
                AA2 aa2 = c3875eM0.e;
                if (aa2 != null) {
                    c3875eM0.t.k(C6775pA2.a((C6775pA2) c3875eM0.d.P, null, 0L, 3));
                    C8382vA2 c8382vA2 = aa2.a;
                    AtomicReference atomicReference = c8382vA2.b;
                    while (!atomicReference.compareAndSet(aa2, null)) {
                        if (atomicReference.get() != aa2) {
                        }
                    }
                    c8382vA2.a.g();
                }
                c3875eM0.e = null;
            }

            public static final void f(C8382vA2 c8382vA2, C3875eM0 c3875eM0, C6775pA2 c6775pA2, C8593vz0 c8593vz0, InterfaceC2247Vp1 interfaceC2247Vp1) {
                NY ny = c3875eM0.d;
                C5766lQ1 c5766lQ1 = new C5766lQ1();
                C0317Da2 c0317Da2 = new C0317Da2(ny, c3875eM0.t, c5766lQ1);
                InterfaceC8133uF1 interfaceC8133uF1 = c8382vA2.a;
                interfaceC8133uF1.b(c6775pA2, c8593vz0, c0317Da2, c3875eM0.u);
                AA2 aa2 = new AA2(c8382vA2, interfaceC8133uF1);
                c8382vA2.b.set(aa2);
                c5766lQ1.O = aa2;
                c3875eM0.e = aa2;
                i(c3875eM0, c6775pA2, interfaceC2247Vp1);
            }

            public static int g(float f) {
                if (f < 1.0f) {
                    return -16777216;
                }
                if (f > 99.0f) {
                    return -1;
                }
                float f2 = (f + 16.0f) / 116.0f;
                float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
                float f4 = f2 * f2 * f2;
                boolean z = f4 > 0.008856452f;
                float f5 = z ? f4 : ((f2 * 116.0f) - 16.0f) / 903.2963f;
                if (!z) {
                    f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
                }
                float[] fArr = c;
                return JM.a(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
            }

            public static float h(int i) {
                float f = i / 255.0f;
                return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
            }

            public static final void i(C3875eM0 c3875eM0, C6775pA2 c6775pA2, InterfaceC2247Vp1 interfaceC2247Vp1) {
                AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
                InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
                AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
                try {
                    HA2 ha2D = c3875eM0.d();
                    if (ha2D == null) {
                        return;
                    }
                    AA2 aa2 = c3875eM0.e;
                    if (aa2 == null) {
                        return;
                    }
                    InterfaceC7876tI0 interfaceC7876tI0C = c3875eM0.c();
                    if (interfaceC7876tI0C == null) {
                        return;
                    }
                    AbstractC3934ea3.d(c6775pA2, c3875eM0.a, ha2D.a, interfaceC7876tI0C, aa2, c3875eM0.b(), interfaceC2247Vp1);
                } finally {
                    E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                }
            }

            public static boolean j() {
                return n() != null;
            }

            public static int k(double d2) {
                if (Double.isNaN(d2)) {
                    throw new IllegalArgumentException("Cannot round NaN value.");
                }
                if (d2 > 2.147483647E9d) {
                    return Reader.READ_DONE;
                }
                if (d2 < -2.147483648E9d) {
                    return Integer.MIN_VALUE;
                }
                return (int) Math.round(d2);
            }

            public static int l(float f) {
                if (Float.isNaN(f)) {
                    throw new IllegalArgumentException("Cannot round NaN value.");
                }
                return Math.round(f);
            }

            public static long m(double d2) {
                if (Double.isNaN(d2)) {
                    throw new IllegalArgumentException("Cannot round NaN value.");
                }
                return Math.round(d2);
            }

            /* JADX WARN: Code duplicated, block: B:35:0x0057  */
            public static Double n() {
                int i;
                Object objValueOf;
                int i2 = 2;
                while (true) {
                    i = 8;
                    if (i2 >= 8) {
                        i2 = 8;
                        break;
                    }
                    try {
                        if (Log.isLoggable("MayaSlowVoice", i2)) {
                            break;
                        }
                        i2++;
                    } catch (Throwable th) {
                        objValueOf = new NU1(th);
                    }
                }
                for (int i3 = 2; i3 < 8; i3++) {
                    if (Log.isLoggable("MayaSlowVoiceUnset", i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i == 4) {
                    if (i2 == 2) {
                        objValueOf = Double.valueOf(1.5d);
                    } else if (i2 == 3) {
                        objValueOf = Double.valueOf(1.0d);
                    } else if (i2 == 5) {
                        objValueOf = Double.valueOf(1.9d);
                    }
                    return (Double) (objValueOf instanceof NU1 ? null : objValueOf);
                }
                objValueOf = null;
                return (Double) (objValueOf instanceof NU1 ? null : objValueOf);
            }

            public static List o(Context context) {
                String strF = AbstractC0094Ax.f(context, "maya_marketing", 0, "calendar_upcoming", "");
                List listD0 = AbstractC5868ln2.d0(strF != null ? strF : "", new char[]{','}, 0, 6);
                ArrayList arrayList = new ArrayList();
                Iterator it = listD0.iterator();
                while (it.hasNext()) {
                    Long lK = AbstractC7743sn2.k(AbstractC5868ln2.s0((String) it.next()).toString());
                    if (lK != null) {
                        arrayList.add(lK);
                    }
                }
                return AbstractC6552oM.j0(arrayList);
            }

            public static float p() {
                return ((float) Math.pow((((double) 50.0f) + 16.0d) / 116.0d, 3.0d)) * 100.0f;
            }
        }
