package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class MD1 {
    public static final float a = 68;

    public static final void a(C6986pz0 c6986pz0, String str, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi1B;
        long jC;
        c7639sQ.d0(100613173);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.e(AbstractC7183qh3.a(c2527Yh1, RW1.b(16)), false, null, null, interfaceC0035Ai0, 7), 10, 6);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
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
            Ve3.g(c7639sQ, mp, mmA);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(c2527Yh1, 48), RW1.a);
            if (AbstractC6647oh3.g()) {
                interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, KH.R, 999);
            } else {
                C4506gi.a.a();
                interfaceC3170bi1B = androidx.compose.foundation.a.b(c2527Yh1, C4506gi.c().i, AbstractC5416k63.a);
            }
            InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1A.k(interfaceC3170bi1B);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K);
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
            if (AbstractC6647oh3.g()) {
                jC = AbstractC8407vH.c();
            } else {
                C4506gi.a.a();
                jC = C4506gi.c().k;
            }
            AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 24), jC, c7639sQ, (i3 & 14) | 432, 0);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 4));
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi.a.a();
            DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, (i3 >> 3) & 14, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new FD1(c6986pz0, str, interfaceC0035Ai0, i, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x032b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0343  */
    /* JADX WARN: Code duplicated, block: B:109:0x0356  */
    /* JADX WARN: Code duplicated, block: B:111:0x0395  */
    /* JADX WARN: Code duplicated, block: B:97:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:98:0x02f0  */
    public static final void b(boolean z, InterfaceC0555Fi0 interfaceC0555Fi0, boolean z2, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        InterfaceC6123mk1 interfaceC6123mk3;
        boolean z3;
        float f;
        C6536oI c6536oI;
        C2527Yh1 c2527Yh1;
        InterfaceC6123mk1 interfaceC6123mk4;
        boolean z4;
        boolean z5;
        boolean z6;
        C6536oI c6536oI2;
        Object objI;
        InterfaceC6123mk1 interfaceC6123mk5;
        InterfaceC6123mk1 interfaceC6123mk6;
        C6536oI c6536oI3;
        C6536oI c6536oI4;
        boolean z7;
        boolean z8;
        Object objQ;
        c7639sQ.d0(115205884);
        if ((i & 14) == 0) {
            i2 = i | (c7639sQ.h(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? 32 : 16;
        }
        int i4 = i2 | 384;
        if ((i4 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            z6 = z2;
        } else {
            c7639sQ.b0(-251238499);
            Object objQ2 = c7639sQ.Q();
            C6536oI c6536oI5 = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ2 == c6536oI5) {
                objQ2 = T03.h(CD1.DIGITS, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objQ2;
            Object objI2 = AbstractC9355yo2.i(-251236404, c7639sQ, false);
            if (objI2 == c6536oI5) {
                objI2 = T03.h("", h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-251234804, c7639sQ, false);
            if (objI3 == c6536oI5) {
                objI3 = T03.h("", h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-251233073, c7639sQ, false);
            if (objI4 == c6536oI5) {
                objI4 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(-251231328, c7639sQ, false);
            if (objI5 == c6536oI5) {
                objI5 = T03.h(null, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) objI5;
            c7639sQ.r(false);
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            CD1 cd1 = (CD1) interfaceC6123mk7.getValue();
            CD1 cd2 = CD1.DIGITS;
            if (cd1 == cd2 && !c(interfaceC6123mk10)) {
                i3 = R.string.settings_safety_applock_new_pin;
            } else if (((CD1) interfaceC6123mk7.getValue()) == cd2) {
                i3 = R.string.settings_safety_applock_new_pin_again;
            } else {
                i3 = !c(interfaceC6123mk10) ? R.string.settings_safety_applock_new_password : R.string.settings_safety_applock_new_password_again;
            }
            String strI = AbstractC5952m63.i(i3, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().p, 0L, null, C1794Rg0.U, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 196608, 0, 64986);
            String strI2 = AbstractC5952m63.i(((CD1) AbstractC6494o8.i(c2527Yh2, (float) 4, c7639sQ, interfaceC6123mk7)) == cd2 ? R.string.settings_safety_applock_new_pin_rule : R.string.settings_safety_applock_new_password_rule, c7639sQ);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65018);
            float f2 = 14;
            InterfaceC6123mk1 interfaceC6123mk12 = interfaceC6123mk7;
            if (((CD1) AbstractC6494o8.i(c2527Yh2, f2, c7639sQ, interfaceC6123mk12)) == cd2) {
                c7639sQ.b0(1837860419);
                e((c(interfaceC6123mk10) ? (String) interfaceC6123mk9.getValue() : (String) interfaceC6123mk8.getValue()).length(), ((Boolean) interfaceC6123mk10.getValue()).booleanValue() ? ((String) interfaceC6123mk8.getValue()).length() : 6, ((DD1) interfaceC6123mk11.getValue()) != null, c7639sQ, 0);
                DD1 dd1 = (DD1) AbstractC6494o8.i(c2527Yh2, 10, c7639sQ, interfaceC6123mk11);
                c7639sQ.b0(-910539965);
                if (dd1 != null) {
                    g(dd1, c7639sQ, 0);
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 12));
                boolean z9 = !z;
                c7639sQ.b0(-910534990);
                boolean z10 = (i4 & 112) == 32;
                Object objQ3 = c7639sQ.Q();
                if (z10) {
                    c6536oI2 = c6536oI5;
                } else {
                    c6536oI2 = c6536oI5;
                    if (objQ3 == c6536oI2) {
                    }
                    InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ3;
                    objI = AbstractC9355yo2.i(-910523878, c7639sQ, false);
                    if (objI == c6536oI2) {
                        interfaceC6123mk5 = interfaceC6123mk10;
                        interfaceC6123mk2 = interfaceC6123mk8;
                        interfaceC6123mk6 = interfaceC6123mk9;
                        objI = new C6911ph(interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk2, 1);
                        c7639sQ.l0(objI);
                    } else {
                        interfaceC6123mk5 = interfaceC6123mk10;
                        interfaceC6123mk2 = interfaceC6123mk8;
                        interfaceC6123mk6 = interfaceC6123mk9;
                    }
                    c7639sQ.r(false);
                    c6536oI3 = c6536oI2;
                    interfaceC6123mk1 = interfaceC6123mk5;
                    interfaceC6123mk3 = interfaceC6123mk6;
                    f(z9, interfaceC0139Bi0, (InterfaceC0035Ai0) objI, null, c7639sQ, 384, 8);
                    if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                        c6536oI4 = c6536oI3;
                        z7 = false;
                    } else {
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f2));
                        if (!z || ((String) interfaceC6123mk2.getValue()).length() < 4) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh2, 0.86f);
                        c7639sQ.b0(-910517251);
                        objQ = c7639sQ.Q();
                        if (objQ == c6536oI3) {
                            objQ = new GD1(interfaceC6123mk2, interfaceC6123mk12, interfaceC6123mk11, interfaceC6123mk1, 0);
                            c7639sQ.l0(objQ);
                        }
                        c7639sQ.r(false);
                        c6536oI4 = c6536oI3;
                        z7 = false;
                        IH.c((InterfaceC0035Ai0) objQ, interfaceC3170bi1D2, z8, null, null, null, null, null, null, AbstractC3886eP.b, c7639sQ, 805306422, 504);
                    }
                    c7639sQ.r(z7);
                    z4 = z7;
                    interfaceC6123mk4 = 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x03a2: MOVE (r27v6 'interfaceC6123mk4' mk1) = (r5v31 mk1) in method: MD1.b(boolean, Fi0, boolean, sQ, int):void, file: classes.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v31 mk1
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 1656
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.MD1.b(boolean, Fi0, boolean, sQ, int):void");
                }

                public static final boolean c(InterfaceC6123mk1 interfaceC6123mk1) {
                    return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                }

                /* JADX WARN: Code duplicated, block: B:31:0x0054  */
                /* JADX WARN: Code duplicated, block: B:33:0x005a  */
                /* JADX WARN: Code duplicated, block: B:34:0x005d  */
                /* JADX WARN: Code duplicated, block: B:42:0x0073  */
                /* JADX WARN: Code duplicated, block: B:44:0x0076  */
                /* JADX WARN: Code duplicated, block: B:45:0x0078  */
                /* JADX WARN: Code duplicated, block: B:49:0x008b  */
                /* JADX WARN: Code duplicated, block: B:51:0x0091  */
                /* JADX WARN: Code duplicated, block: B:52:0x009b  */
                /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
                /* JADX WARN: Code duplicated, block: B:57:0x00ed  */
                /* JADX WARN: Code duplicated, block: B:58:0x00f1  */
                /* JADX WARN: Code duplicated, block: B:61:0x0104  */
                /* JADX WARN: Code duplicated, block: B:63:0x0112  */
                /* JADX WARN: Code duplicated, block: B:67:0x0128  */
                /* JADX WARN: Code duplicated, block: B:69:0x013c  */
                /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
                public static final void d(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z2, JN jn, C7639sQ c7639sQ, int i, int i2) {
                    int i3;
                    boolean z3;
                    boolean z4;
                    InterfaceC3170bi1 interfaceC3170bi1B;
                    QW1 qw1;
                    InterfaceC2611Zc1 interfaceC2611Zc1E;
                    int i4;
                    AB1 ab1N;
                    InterfaceC3170bi1 interfaceC3170bi1C;
                    C4643hD0 c4643hD0;
                    MP mp;
                    BO1 bo1V;
                    int i5;
                    c7639sQ.d0(611629503);
                    if ((i & 14) == 0) {
                        i3 = (c7639sQ.h(z) ? 4 : 2) | i;
                    } else {
                        i3 = i;
                    }
                    if ((i & 112) == 0) {
                        i3 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
                    }
                    int i6 = i2 & 4;
                    if (i6 == 0) {
                        if ((i & 896) == 0) {
                            z3 = z2;
                            i3 |= c7639sQ.h(z3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                        }
                        if ((i & 7168) == 0) {
                            if (c7639sQ.i(jn)) {
                                i5 = 2048;
                            } else {
                                i5 = 1024;
                            }
                            i3 |= i5;
                        }
                        if ((i3 & 5851) == 1170 || !c7639sQ.F()) {
                            if (i6 != 0) {
                                z4 = false;
                            } else {
                                z4 = z3;
                            }
                            interfaceC3170bi1B = C2527Yh1.b;
                            InterfaceC3170bi1 interfaceC3170bi1L = d.l(interfaceC3170bi1B, a);
                            qw1 = RW1.a;
                            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1L, qw1);
                            if (!z4) {
                                if (AbstractC6647oh3.g()) {
                                    interfaceC3170bi1B = AbstractC6647oh3.f(interfaceC3170bi1B, KH.R, 999);
                                } else {
                                    C4506gi c4506gi = C4506gi.a;
                                    c4506gi.a();
                                    InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(interfaceC3170bi1B, C4506gi.c().i, AbstractC5416k63.a);
                                    c4506gi.a();
                                    interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B2, qw1);
                                }
                            }
                            InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(interfaceC3170bi1A.k(interfaceC3170bi1B), z, null, null, interfaceC0035Ai0, 6);
                            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                            i4 = c7639sQ.P;
                            ab1N = c7639sQ.n();
                            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E);
                            InterfaceC5228jQ.g.getClass();
                            c4643hD0 = C4962iQ.b;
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
                            mp = C4962iQ.g;
                            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                            }
                            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                            AbstractC1258Mc0.l((i3 >> 9) & 14, jn, c7639sQ, true);
                        } else {
                            c7639sQ.V();
                            z4 = z3;
                        }
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new J82(z, interfaceC0035Ai0, z4, jn, i, i2);
                        }
                    }
                    i3 |= 384;
                    z3 = z2;
                    if ((i & 7168) == 0) {
                        if (c7639sQ.i(jn)) {
                            i5 = 2048;
                        } else {
                            i5 = 1024;
                        }
                        i3 |= i5;
                    }
                    if ((i3 & 5851) == 1170) {
                        if (i6 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        interfaceC3170bi1B = C2527Yh1.b;
                        InterfaceC3170bi1 interfaceC3170bi1L2 = d.l(interfaceC3170bi1B, a);
                        qw1 = RW1.a;
                        InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(interfaceC3170bi1L2, qw1);
                        if (!z4) {
                            if (AbstractC6647oh3.g()) {
                                interfaceC3170bi1B = AbstractC6647oh3.f(interfaceC3170bi1B, KH.R, 999);
                            } else {
                                C4506gi c4506gi2 = C4506gi.a;
                                c4506gi2.a();
                                InterfaceC3170bi1 interfaceC3170bi1B3 = androidx.compose.foundation.a.b(interfaceC3170bi1B, C4506gi.c().i, AbstractC5416k63.a);
                                c4506gi2.a();
                                interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B3, qw1);
                            }
                        }
                        InterfaceC3170bi1 interfaceC3170bi1E2 = androidx.compose.foundation.a.e(interfaceC3170bi1A2.k(interfaceC3170bi1B), z, null, null, interfaceC0035Ai0, 6);
                        interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                        i4 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E2);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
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
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                        } else {
                            AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        AbstractC1258Mc0.l((i3 >> 9) & 14, jn, c7639sQ, true);
                    } else {
                        if (i6 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        interfaceC3170bi1B = C2527Yh1.b;
                        InterfaceC3170bi1 interfaceC3170bi1L3 = d.l(interfaceC3170bi1B, a);
                        qw1 = RW1.a;
                        InterfaceC3170bi1 interfaceC3170bi1A3 = AbstractC7183qh3.a(interfaceC3170bi1L3, qw1);
                        if (!z4) {
                            if (AbstractC6647oh3.g()) {
                                interfaceC3170bi1B = AbstractC6647oh3.f(interfaceC3170bi1B, KH.R, 999);
                            } else {
                                C4506gi c4506gi3 = C4506gi.a;
                                c4506gi3.a();
                                InterfaceC3170bi1 interfaceC3170bi1B4 = androidx.compose.foundation.a.b(interfaceC3170bi1B, C4506gi.c().i, AbstractC5416k63.a);
                                c4506gi3.a();
                                interfaceC3170bi1B = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1B4, qw1);
                            }
                        }
                        InterfaceC3170bi1 interfaceC3170bi1E3 = androidx.compose.foundation.a.e(interfaceC3170bi1A3.k(interfaceC3170bi1B), z, null, null, interfaceC0035Ai0, 6);
                        interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                        i4 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E3);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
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
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                        } else {
                            AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        AbstractC1258Mc0.l((i3 >> 9) & 14, jn, c7639sQ, true);
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new J82(z, interfaceC0035Ai0, z4, jn, i, i2);
                    }
                }

                public static final void e(int i, int i2, boolean z, C7639sQ c7639sQ, int i3) {
                    int i4;
                    long jC;
                    c7639sQ.d0(-1161533578);
                    if ((i3 & 14) == 0) {
                        i4 = (c7639sQ.e(i) ? 4 : 2) | i3;
                    } else {
                        i4 = i3;
                    }
                    if ((i3 & 112) == 0) {
                        i4 |= c7639sQ.e(i2) ? 32 : 16;
                    }
                    if ((i3 & 896) == 0) {
                        i4 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                    }
                    if ((i4 & 731) == 146 && c7639sQ.F()) {
                        c7639sQ.V();
                    } else {
                        int iMax = (4 > i2 || i2 >= 7) ? Math.max(4, i) : i2;
                        float f = 14;
                        C7184qi c7184qiG = AbstractC8255ui.g(f);
                        C1309Mp c1309Mp = C8289uq0.Y;
                        C2527Yh1 c2527Yh1 = C2527Yh1.b;
                        C3118bX1 c3118bX1B = AbstractC2850aX1.b(c7184qiG, c1309Mp, c7639sQ, 54);
                        int i5 = c7639sQ.P;
                        AB1 ab1N = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                        c7639sQ.b0(241103669);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= iMax) {
                                break;
                            }
                            boolean z2 = i6 < i;
                            if (z) {
                                C4506gi.a.a();
                                jC = C4506gi.c().o;
                            } else if (!z2) {
                                C4506gi.a.a();
                                jC = C4506gi.c().j;
                            } else if (AbstractC6647oh3.g()) {
                                jC = AbstractC8407vH.c();
                            } else {
                                C4506gi.a.a();
                                jC = C4506gi.c().k;
                            }
                            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f);
                            QW1 qw1 = RW1.a;
                            AbstractC1837Rr.a(AbstractC7183qh3.a(interfaceC3170bi1L, qw1).k(z2 ? androidx.compose.foundation.a.b(c2527Yh1, jC, AbstractC5416k63.a) : C4401gJ2.b(2, jC, c2527Yh1, qw1)), c7639sQ, 0);
                            i6++;
                        }
                        c7639sQ.r(false);
                        c7639sQ.r(true);
                    }
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new JD1(i, i2, i3, z);
                    }
                }

                /* JADX WARN: Code duplicated, block: B:101:0x023d  */
                /* JADX WARN: Code duplicated, block: B:104:0x025d  */
                /* JADX WARN: Code duplicated, block: B:106:0x0264  */
                /* JADX WARN: Code duplicated, block: B:107:0x0268  */
                /* JADX WARN: Code duplicated, block: B:110:0x0275  */
                /* JADX WARN: Code duplicated, block: B:112:0x0283  */
                /* JADX WARN: Code duplicated, block: B:116:0x0292  */
                /* JADX WARN: Code duplicated, block: B:119:0x02b0  */
                /* JADX WARN: Code duplicated, block: B:120:0x02b2  */
                /* JADX WARN: Code duplicated, block: B:123:0x02b9  */
                /* JADX WARN: Code duplicated, block: B:125:0x02bd  */
                /* JADX WARN: Code duplicated, block: B:129:0x0311  */
                /* JADX WARN: Code duplicated, block: B:131:0x0324  */
                /* JADX WARN: Code duplicated, block: B:133:0x0329  */
                /* JADX WARN: Code duplicated, block: B:135:0x032e  */
                /* JADX WARN: Code duplicated, block: B:137:0x01e9 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:138:0x01e4 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:42:0x0072 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:43:0x0074  */
                /* JADX WARN: Code duplicated, block: B:44:0x0076  */
                /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
                /* JADX WARN: Code duplicated, block: B:49:0x00b4  */
                /* JADX WARN: Code duplicated, block: B:50:0x00b8  */
                /* JADX WARN: Code duplicated, block: B:53:0x00cb  */
                /* JADX WARN: Code duplicated, block: B:55:0x00d9  */
                /* JADX WARN: Code duplicated, block: B:59:0x00f5  */
                /* JADX WARN: Code duplicated, block: B:61:0x011b  */
                /* JADX WARN: Code duplicated, block: B:63:0x0124  */
                /* JADX WARN: Code duplicated, block: B:64:0x0128  */
                /* JADX WARN: Code duplicated, block: B:67:0x013b  */
                /* JADX WARN: Code duplicated, block: B:69:0x0149  */
                /* JADX WARN: Code duplicated, block: B:73:0x015e  */
                /* JADX WARN: Code duplicated, block: B:75:0x016e  */
                /* JADX WARN: Code duplicated, block: B:76:0x0170  */
                /* JADX WARN: Code duplicated, block: B:79:0x0179  */
                /* JADX WARN: Code duplicated, block: B:82:0x0183  */
                /* JADX WARN: Code duplicated, block: B:85:0x0192 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:86:0x0194  */
                /* JADX WARN: Code duplicated, block: B:93:0x0211  */
                /* JADX WARN: Code duplicated, block: B:95:0x0218  */
                /* JADX WARN: Code duplicated, block: B:96:0x021c  */
                /* JADX WARN: Code duplicated, block: B:99:0x022f  */
                public static final void f(boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i, int i2) {
                    int i3;
                    InterfaceC0555Fi0 interfaceC0555Fi1;
                    int i4;
                    InterfaceC0555Fi0 interfaceC0555Fi2;
                    List listI;
                    C2527Yh1 c2527Yh1;
                    MM mmA;
                    int i5;
                    AB1 ab1N;
                    InterfaceC3170bi1 interfaceC3170bi1C;
                    C4643hD0 c4643hD0;
                    boolean z2;
                    MP mp;
                    Iterator it;
                    boolean zHasNext;
                    C6536oI c6536oI;
                    C2527Yh1 c2527Yh2;
                    C3118bX1 c3118bX1B;
                    int i6;
                    AB1 ab1N2;
                    InterfaceC3170bi1 interfaceC3170bi1C2;
                    C4643hD0 c4643hD1;
                    MP mp2;
                    MP mp3;
                    MP mp4;
                    MP mp5;
                    InterfaceC2611Zc1 interfaceC2611Zc1E;
                    int i7;
                    AB1 ab1N3;
                    InterfaceC3170bi1 interfaceC3170bi1C3;
                    boolean z3;
                    Object objQ;
                    InterfaceC0555Fi0 interfaceC0555Fi3;
                    String str;
                    C3118bX1 c3118bX1B2;
                    int i8;
                    AB1 ab1N4;
                    InterfaceC3170bi1 interfaceC3170bi1C4;
                    C4643hD0 c4643hD2;
                    MP mp6;
                    int i9;
                    char cCharAt;
                    boolean z4;
                    Object objI;
                    boolean z5;
                    boolean z6;
                    Object objQ2;
                    BO1 bo1V;
                    c7639sQ.d0(843778172);
                    if ((i & 14) == 0) {
                        i3 = (c7639sQ.h(z) ? 4 : 2) | i;
                    } else {
                        i3 = i;
                    }
                    if ((i & 112) == 0) {
                        i3 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
                    }
                    if ((i & 896) == 0) {
                        i3 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                    }
                    int i10 = i2 & 8;
                    if (i10 == 0) {
                        if ((i & 7168) == 0) {
                            interfaceC0555Fi1 = interfaceC0555Fi0;
                            i3 |= c7639sQ.i(interfaceC0555Fi1) ? 2048 : 1024;
                        }
                        i4 = i3;
                        if ((i4 & 5851) == 1170 || !c7639sQ.F()) {
                            if (i10 != 0) {
                                interfaceC0555Fi2 = null;
                            } else {
                                interfaceC0555Fi2 = interfaceC0555Fi1;
                            }
                            listI = AbstractC6820pM.i("123", "456", "789");
                            C7184qi c7184qiG = AbstractC8255ui.g(12);
                            C1206Lp c1206Lp = C8289uq0.b0;
                            c2527Yh1 = C2527Yh1.b;
                            mmA = KM.a(c7184qiG, c1206Lp, c7639sQ, 54);
                            i5 = c7639sQ.P;
                            ab1N = c7639sQ.n();
                            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                            Ve3.g(c7639sQ, C4962iQ.f, mmA);
                            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                            mp = C4962iQ.g;
                            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
                            }
                            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                            c7639sQ.b0(-1754155767);
                            it = listI.iterator();
                            while (true) {
                                zHasNext = it.hasNext();
                                c6536oI = C6300nQ.a;
                                if (!zHasNext) {
                                    c2527Yh2 = c2527Yh1;
                                    c7639sQ.r(false);
                                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(18), C8289uq0.Y, c7639sQ, 54);
                                    i6 = c7639sQ.P;
                                    ab1N2 = c7639sQ.n();
                                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                                    InterfaceC5228jQ.g.getClass();
                                    c4643hD1 = C4962iQ.b;
                                    if (!z2) {
                                        AbstractC2904ai3.m();
                                        throw null;
                                    }
                                    c7639sQ.f0();
                                    if (c7639sQ.O) {
                                        c7639sQ.m(c4643hD1);
                                    } else {
                                        c7639sQ.o0();
                                    }
                                    mp2 = C4962iQ.f;
                                    Ve3.g(c7639sQ, mp2, c3118bX1B);
                                    mp3 = C4962iQ.e;
                                    Ve3.g(c7639sQ, mp3, ab1N2);
                                    mp4 = C4962iQ.g;
                                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                                        AbstractC6494o8.n(i6, c7639sQ, i6, mp4);
                                    }
                                    mp5 = C4962iQ.d;
                                    Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                                    InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh2, a);
                                    interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                                    i7 = c7639sQ.P;
                                    ab1N3 = c7639sQ.n();
                                    interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L);
                                    if (!z2) {
                                        AbstractC2904ai3.m();
                                        throw null;
                                    }
                                    c7639sQ.f0();
                                    if (c7639sQ.O) {
                                        c7639sQ.m(c4643hD1);
                                    } else {
                                        c7639sQ.o0();
                                    }
                                    Ve3.g(c7639sQ, mp2, interfaceC2611Zc1E);
                                    Ve3.g(c7639sQ, mp3, ab1N3);
                                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                                        AbstractC6494o8.n(i7, c7639sQ, i7, mp4);
                                    }
                                    Ve3.g(c7639sQ, mp5, interfaceC3170bi1C3);
                                    c7639sQ.b0(-1014013321);
                                    if (interfaceC0555Fi2 != null) {
                                        interfaceC0555Fi2.j(c7639sQ, Integer.valueOf((i4 >> 9) & 14));
                                    }
                                    c7639sQ.r(false);
                                    c7639sQ.r(true);
                                    c7639sQ.b0(1048088224);
                                    if ((i4 & 112) == 32) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    objQ = c7639sQ.Q();
                                    if (z3 || objQ == c6536oI) {
                                        objQ = new C4863i3(17, interfaceC0139Bi0);
                                        c7639sQ.l0(objQ);
                                    }
                                    c7639sQ.r(false);
                                    int i11 = i4 & 14;
                                    d(z, (InterfaceC0035Ai0) objQ, false, AbstractC3886eP.a, c7639sQ, i11 | 3072, 4);
                                    d(z, interfaceC0035Ai0, true, ZF2.m(1450628905, c7639sQ, new C2237Vn(AbstractC5952m63.i(R.string.settings_safety_applock_pad_delete, c7639sQ), 18)), c7639sQ, i11 | 3456 | ((i4 >> 3) & 112), 0);
                                    c7639sQ.r(true);
                                    c7639sQ.r(true);
                                    interfaceC0555Fi3 = interfaceC0555Fi2;
                                    break;
                                }
                                str = (String) it.next();
                                c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(18), C8289uq0.X, c7639sQ, 6);
                                i8 = c7639sQ.P;
                                ab1N4 = c7639sQ.n();
                                interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                                InterfaceC5228jQ.g.getClass();
                                c4643hD2 = C4962iQ.b;
                                if (!z2) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                C2527Yh1 c2527Yh3 = c2527Yh1;
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD2);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B2);
                                Ve3.g(c7639sQ, C4962iQ.e, ab1N4);
                                mp6 = C4962iQ.g;
                                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                                    AbstractC6494o8.n(i8, c7639sQ, i8, mp6);
                                }
                                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C4);
                                c7639sQ.b0(-1014023037);
                                i9 = 0;
                                while (i9 < str.length()) {
                                    cCharAt = str.charAt(i9);
                                    c7639sQ.b0(-55831332);
                                    if ((i4 & 112) == 32) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    objI = c7639sQ.I();
                                    if ((objI instanceof Character) || cCharAt != ((Character) objI).charValue()) {
                                        c7639sQ.m0(Character.valueOf(cCharAt));
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    z6 = z4 | z5;
                                    objQ2 = c7639sQ.Q();
                                    if (z6 || objQ2 == c6536oI) {
                                        objQ2 = new KD1(interfaceC0139Bi0, cCharAt);
                                        c7639sQ.l0(objQ2);
                                    }
                                    c7639sQ.r(false);
                                    d(z, (InterfaceC0035Ai0) objQ2, false, ZF2.m(1506666949, c7639sQ, new LD1(cCharAt)), c7639sQ, (i4 & 14) | 3072, 4);
                                    i9++;
                                    str = str;
                                    c6536oI = c6536oI;
                                }
                                c7639sQ.r(false);
                                c7639sQ.r(true);
                                c2527Yh1 = c2527Yh3;
                            }
                        } else {
                            c7639sQ.V();
                            interfaceC0555Fi3 = interfaceC0555Fi1;
                        }
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new C8643w90(z, interfaceC0139Bi0, interfaceC0035Ai0, interfaceC0555Fi3, i, i2);
                        }
                    }
                    i3 |= 3072;
                    interfaceC0555Fi1 = interfaceC0555Fi0;
                    i4 = i3;
                    if ((i4 & 5851) == 1170) {
                        if (i10 != 0) {
                            interfaceC0555Fi2 = null;
                        } else {
                            interfaceC0555Fi2 = interfaceC0555Fi1;
                        }
                        listI = AbstractC6820pM.i("123", "456", "789");
                        C7184qi c7184qiG2 = AbstractC8255ui.g(12);
                        C1206Lp c1206Lp2 = C8289uq0.b0;
                        c2527Yh1 = C2527Yh1.b;
                        mmA = KM.a(c7184qiG2, c1206Lp2, c7639sQ, 54);
                        i5 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                        Ve3.g(c7639sQ, C4962iQ.f, mmA);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i5, c7639sQ, i5, mp);
                        } else {
                            AbstractC6494o8.n(i5, c7639sQ, i5, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        c7639sQ.b0(-1754155767);
                        it = listI.iterator();
                        while (true) {
                            zHasNext = it.hasNext();
                            c6536oI = C6300nQ.a;
                            if (!zHasNext) {
                                c2527Yh2 = c2527Yh1;
                                c7639sQ.r(false);
                                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(18), C8289uq0.Y, c7639sQ, 54);
                                i6 = c7639sQ.P;
                                ab1N2 = c7639sQ.n();
                                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                                InterfaceC5228jQ.g.getClass();
                                c4643hD1 = C4962iQ.b;
                                if (!z2) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD1);
                                } else {
                                    c7639sQ.o0();
                                }
                                mp2 = C4962iQ.f;
                                Ve3.g(c7639sQ, mp2, c3118bX1B);
                                mp3 = C4962iQ.e;
                                Ve3.g(c7639sQ, mp3, ab1N2);
                                mp4 = C4962iQ.g;
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i6, c7639sQ, i6, mp4);
                                } else {
                                    AbstractC6494o8.n(i6, c7639sQ, i6, mp4);
                                }
                                mp5 = C4962iQ.d;
                                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                                InterfaceC3170bi1 interfaceC3170bi1L2 = d.l(c2527Yh2, a);
                                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                                i7 = c7639sQ.P;
                                ab1N3 = c7639sQ.n();
                                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L2);
                                if (!z2) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD1);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp2, interfaceC2611Zc1E);
                                Ve3.g(c7639sQ, mp3, ab1N3);
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i7, c7639sQ, i7, mp4);
                                } else {
                                    AbstractC6494o8.n(i7, c7639sQ, i7, mp4);
                                }
                                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C3);
                                c7639sQ.b0(-1014013321);
                                if (interfaceC0555Fi2 != null) {
                                    interfaceC0555Fi2.j(c7639sQ, Integer.valueOf((i4 >> 9) & 14));
                                }
                                c7639sQ.r(false);
                                c7639sQ.r(true);
                                c7639sQ.b0(1048088224);
                                if ((i4 & 112) == 32) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                objQ = c7639sQ.Q();
                                if (z3) {
                                    objQ = new C4863i3(17, interfaceC0139Bi0);
                                    c7639sQ.l0(objQ);
                                } else {
                                    objQ = new C4863i3(17, interfaceC0139Bi0);
                                    c7639sQ.l0(objQ);
                                }
                                c7639sQ.r(false);
                                int i12 = i4 & 14;
                                d(z, (InterfaceC0035Ai0) objQ, false, AbstractC3886eP.a, c7639sQ, i12 | 3072, 4);
                                d(z, interfaceC0035Ai0, true, ZF2.m(1450628905, c7639sQ, new C2237Vn(AbstractC5952m63.i(R.string.settings_safety_applock_pad_delete, c7639sQ), 18)), c7639sQ, i12 | 3456 | ((i4 >> 3) & 112), 0);
                                c7639sQ.r(true);
                                c7639sQ.r(true);
                                interfaceC0555Fi3 = interfaceC0555Fi2;
                                break;
                            }
                            str = (String) it.next();
                            c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(18), C8289uq0.X, c7639sQ, 6);
                            i8 = c7639sQ.P;
                            ab1N4 = c7639sQ.n();
                            interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                            InterfaceC5228jQ.g.getClass();
                            c4643hD2 = C4962iQ.b;
                            if (!z2) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            C2527Yh1 c2527Yh4 = c2527Yh1;
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD2);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B2);
                            Ve3.g(c7639sQ, C4962iQ.e, ab1N4);
                            mp6 = C4962iQ.g;
                            if (c7639sQ.O) {
                                AbstractC6494o8.n(i8, c7639sQ, i8, mp6);
                            } else {
                                AbstractC6494o8.n(i8, c7639sQ, i8, mp6);
                            }
                            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C4);
                            c7639sQ.b0(-1014023037);
                            i9 = 0;
                            while (i9 < str.length()) {
                                cCharAt = str.charAt(i9);
                                c7639sQ.b0(-55831332);
                                if ((i4 & 112) == 32) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                objI = c7639sQ.I();
                                if (objI instanceof Character) {
                                    c7639sQ.m0(Character.valueOf(cCharAt));
                                    z5 = true;
                                } else {
                                    c7639sQ.m0(Character.valueOf(cCharAt));
                                    z5 = true;
                                }
                                z6 = z4 | z5;
                                objQ2 = c7639sQ.Q();
                                if (z6) {
                                    objQ2 = new KD1(interfaceC0139Bi0, cCharAt);
                                    c7639sQ.l0(objQ2);
                                } else {
                                    objQ2 = new KD1(interfaceC0139Bi0, cCharAt);
                                    c7639sQ.l0(objQ2);
                                }
                                c7639sQ.r(false);
                                d(z, (InterfaceC0035Ai0) objQ2, false, ZF2.m(1506666949, c7639sQ, new LD1(cCharAt)), c7639sQ, (i4 & 14) | 3072, 4);
                                i9++;
                                str = str;
                                c6536oI = c6536oI;
                            }
                            c7639sQ.r(false);
                            c7639sQ.r(true);
                            c2527Yh1 = c2527Yh4;
                        }
                    } else {
                        if (i10 != 0) {
                            interfaceC0555Fi2 = null;
                        } else {
                            interfaceC0555Fi2 = interfaceC0555Fi1;
                        }
                        listI = AbstractC6820pM.i("123", "456", "789");
                        C7184qi c7184qiG3 = AbstractC8255ui.g(12);
                        C1206Lp c1206Lp3 = C8289uq0.b0;
                        c2527Yh1 = C2527Yh1.b;
                        mmA = KM.a(c7184qiG3, c1206Lp3, c7639sQ, 54);
                        i5 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                        Ve3.g(c7639sQ, C4962iQ.f, mmA);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        mp = C4962iQ.g;
                        if (c7639sQ.O) {
                            AbstractC6494o8.n(i5, c7639sQ, i5, mp);
                        } else {
                            AbstractC6494o8.n(i5, c7639sQ, i5, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        c7639sQ.b0(-1754155767);
                        it = listI.iterator();
                        while (true) {
                            zHasNext = it.hasNext();
                            c6536oI = C6300nQ.a;
                            if (!zHasNext) {
                                c2527Yh2 = c2527Yh1;
                                c7639sQ.r(false);
                                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(18), C8289uq0.Y, c7639sQ, 54);
                                i6 = c7639sQ.P;
                                ab1N2 = c7639sQ.n();
                                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                                InterfaceC5228jQ.g.getClass();
                                c4643hD1 = C4962iQ.b;
                                if (!z2) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD1);
                                } else {
                                    c7639sQ.o0();
                                }
                                mp2 = C4962iQ.f;
                                Ve3.g(c7639sQ, mp2, c3118bX1B);
                                mp3 = C4962iQ.e;
                                Ve3.g(c7639sQ, mp3, ab1N2);
                                mp4 = C4962iQ.g;
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i6, c7639sQ, i6, mp4);
                                } else {
                                    AbstractC6494o8.n(i6, c7639sQ, i6, mp4);
                                }
                                mp5 = C4962iQ.d;
                                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                                InterfaceC3170bi1 interfaceC3170bi1L3 = d.l(c2527Yh2, a);
                                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                                i7 = c7639sQ.P;
                                ab1N3 = c7639sQ.n();
                                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L3);
                                if (!z2) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                c7639sQ.f0();
                                if (c7639sQ.O) {
                                    c7639sQ.m(c4643hD1);
                                } else {
                                    c7639sQ.o0();
                                }
                                Ve3.g(c7639sQ, mp2, interfaceC2611Zc1E);
                                Ve3.g(c7639sQ, mp3, ab1N3);
                                if (c7639sQ.O) {
                                    AbstractC6494o8.n(i7, c7639sQ, i7, mp4);
                                } else {
                                    AbstractC6494o8.n(i7, c7639sQ, i7, mp4);
                                }
                                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C3);
                                c7639sQ.b0(-1014013321);
                                if (interfaceC0555Fi2 != null) {
                                    interfaceC0555Fi2.j(c7639sQ, Integer.valueOf((i4 >> 9) & 14));
                                }
                                c7639sQ.r(false);
                                c7639sQ.r(true);
                                c7639sQ.b0(1048088224);
                                if ((i4 & 112) == 32) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                objQ = c7639sQ.Q();
                                if (z3) {
                                    objQ = new C4863i3(17, interfaceC0139Bi0);
                                    c7639sQ.l0(objQ);
                                } else {
                                    objQ = new C4863i3(17, interfaceC0139Bi0);
                                    c7639sQ.l0(objQ);
                                }
                                c7639sQ.r(false);
                                int i13 = i4 & 14;
                                d(z, (InterfaceC0035Ai0) objQ, false, AbstractC3886eP.a, c7639sQ, i13 | 3072, 4);
                                d(z, interfaceC0035Ai0, true, ZF2.m(1450628905, c7639sQ, new C2237Vn(AbstractC5952m63.i(R.string.settings_safety_applock_pad_delete, c7639sQ), 18)), c7639sQ, i13 | 3456 | ((i4 >> 3) & 112), 0);
                                c7639sQ.r(true);
                                c7639sQ.r(true);
                                interfaceC0555Fi3 = interfaceC0555Fi2;
                                break;
                            }
                            str = (String) it.next();
                            c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(18), C8289uq0.X, c7639sQ, 6);
                            i8 = c7639sQ.P;
                            ab1N4 = c7639sQ.n();
                            interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                            InterfaceC5228jQ.g.getClass();
                            c4643hD2 = C4962iQ.b;
                            if (!z2) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ.f0();
                            C2527Yh1 c2527Yh5 = c2527Yh1;
                            if (c7639sQ.O) {
                                c7639sQ.m(c4643hD2);
                            } else {
                                c7639sQ.o0();
                            }
                            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B2);
                            Ve3.g(c7639sQ, C4962iQ.e, ab1N4);
                            mp6 = C4962iQ.g;
                            if (c7639sQ.O) {
                                AbstractC6494o8.n(i8, c7639sQ, i8, mp6);
                            } else {
                                AbstractC6494o8.n(i8, c7639sQ, i8, mp6);
                            }
                            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C4);
                            c7639sQ.b0(-1014023037);
                            i9 = 0;
                            while (i9 < str.length()) {
                                cCharAt = str.charAt(i9);
                                c7639sQ.b0(-55831332);
                                if ((i4 & 112) == 32) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                objI = c7639sQ.I();
                                if (objI instanceof Character) {
                                    c7639sQ.m0(Character.valueOf(cCharAt));
                                    z5 = true;
                                } else {
                                    c7639sQ.m0(Character.valueOf(cCharAt));
                                    z5 = true;
                                }
                                z6 = z4 | z5;
                                objQ2 = c7639sQ.Q();
                                if (z6) {
                                    objQ2 = new KD1(interfaceC0139Bi0, cCharAt);
                                    c7639sQ.l0(objQ2);
                                } else {
                                    objQ2 = new KD1(interfaceC0139Bi0, cCharAt);
                                    c7639sQ.l0(objQ2);
                                }
                                c7639sQ.r(false);
                                d(z, (InterfaceC0035Ai0) objQ2, false, ZF2.m(1506666949, c7639sQ, new LD1(cCharAt)), c7639sQ, (i4 & 14) | 3072, 4);
                                i9++;
                                str = str;
                                c6536oI = c6536oI;
                            }
                            c7639sQ.r(false);
                            c7639sQ.r(true);
                            c2527Yh1 = c2527Yh5;
                        }
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C8643w90(z, interfaceC0139Bi0, interfaceC0035Ai0, interfaceC0555Fi3, i, i2);
                    }
                }

                public static final void g(DD1 dd1, C7639sQ c7639sQ, int i) {
                    int i2;
                    int i3;
                    c7639sQ.d0(1731271576);
                    if ((i & 14) == 0) {
                        i2 = (c7639sQ.g(dd1) ? 4 : 2) | i;
                    } else {
                        i2 = i;
                    }
                    if ((i2 & 11) == 2 && c7639sQ.F()) {
                        c7639sQ.V();
                    } else {
                        int iOrdinal = dd1.ordinal();
                        if (iOrdinal == 0) {
                            i3 = R.string.settings_safety_applock_problem_short;
                        } else if (iOrdinal == 1) {
                            i3 = R.string.settings_safety_applock_problem_long;
                        } else if (iOrdinal == 2) {
                            i3 = R.string.settings_safety_applock_problem_digits;
                        } else if (iOrdinal == 3) {
                            i3 = R.string.settings_safety_applock_problem_simple;
                        } else {
                            if (iOrdinal != 4) {
                                throw new C6288nN();
                            }
                            i3 = R.string.settings_safety_applock_problem_mismatch;
                        }
                        String strI = AbstractC5952m63.i(i3, c7639sQ);
                        ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strI, null, C4506gi.c().o, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65018);
                    }
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C7550s5(dd1, i, 16);
                    }
                }

                /* JADX WARN: Code duplicated, block: B:10:0x002e A[EDGE_INSN: B:10:0x002e->B:53:0x00cf BREAK  A[LOOP:0: B:18:0x0048->B:29:0x0064]] */
                /* JADX WARN: Code duplicated, block: B:14:0x003d A[EDGE_INSN: B:14:0x003d->B:53:0x00cf BREAK  A[LOOP:0: B:18:0x0048->B:29:0x0064]] */
                /* JADX WARN: Code duplicated, block: B:7:0x0023 A[EDGE_INSN: B:7:0x0023->B:53:0x00cf BREAK  A[LOOP:0: B:18:0x0048->B:29:0x0064]] */
                public static final void h(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
                    Iterable iterable;
                    String str = (String) interfaceC6123mk1.getValue();
                    int iOrdinal = ((CD1) interfaceC6123mk2.getValue()).ordinal();
                    DD1 dd1 = DD1.R;
                    DD1 dd2 = DD1.P;
                    DD1 dd3 = DD1.O;
                    if (iOrdinal == 0) {
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= str.length()) {
                                if (str.length() >= 4) {
                                    if (str.length() <= 6) {
                                        if (str.length() < 2 || AbstractC5868ln2.r0(str).size() == 1) {
                                            break;
                                            break;
                                        }
                                        int length = str.length() - 1;
                                        if (length < 1) {
                                            iterable = Q50.O;
                                        } else {
                                            ArrayList arrayList = new ArrayList(length);
                                            while (i < length) {
                                                char cCharAt = str.charAt(i);
                                                i++;
                                                arrayList.add(Integer.valueOf(str.charAt(i) - cCharAt));
                                            }
                                            iterable = arrayList;
                                        }
                                        Set setT0 = AbstractC6552oM.t0(iterable);
                                        if (!setT0.equals(Collections.singleton(1)) && !setT0.equals(Collections.singleton(-1))) {
                                            dd1 = null;
                                            break;
                                        } else {
                                            break;
                                            break;
                                        }
                                    }
                                    dd1 = dd2;
                                    break;
                                }
                                dd1 = dd3;
                                break;
                            }
                            char cCharAt2 = str.charAt(i2);
                            if (!('0' <= cCharAt2 && cCharAt2 < ':')) {
                                dd1 = DD1.Q;
                                break;
                            }
                            i2++;
                        }
                    } else {
                        if (iOrdinal != 1) {
                            throw new C6288nN();
                        }
                        if (str.length() >= 6) {
                            if (str.length() <= 64) {
                                if (AbstractC5868ln2.r0(str).size() != 1) {
                                    dd1 = null;
                                    break;
                                }
                            } else {
                                dd1 = dd2;
                                break;
                            }
                        } else {
                            dd1 = dd3;
                            break;
                        }
                    }
                    interfaceC6123mk3.setValue(dd1);
                    if (((DD1) interfaceC6123mk3.getValue()) == null) {
                        interfaceC6123mk4.setValue(Boolean.TRUE);
                    }
                }

                public static final void i(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
                    if (AbstractC2894ag3.b((String) interfaceC6123mk1.getValue(), (String) interfaceC6123mk2.getValue())) {
                        interfaceC0555Fi0.j((String) interfaceC6123mk2.getValue(), (CD1) interfaceC6123mk4.getValue());
                    } else {
                        interfaceC6123mk3.setValue(DD1.S);
                        interfaceC6123mk1.setValue("");
                    }
                }

                public static final void j(int i, C7639sQ c7639sQ, String str) {
                    int i2;
                    long jD;
                    c7639sQ.d0(-137285626);
                    if ((i & 14) == 0) {
                        i2 = (c7639sQ.g(str) ? 4 : 2) | i;
                    } else {
                        i2 = i;
                    }
                    if ((i2 & 11) == 2 && c7639sQ.F()) {
                        c7639sQ.V();
                    } else {
                        long jM = Xa3.m(26);
                        C1794Rg0 c1794Rg0 = C1794Rg0.U;
                        if (AbstractC6647oh3.g()) {
                            jD = AbstractC8407vH.d();
                        } else {
                            C4506gi.a.a();
                            jD = C4506gi.c().p;
                        }
                        DA2.b(str, null, jD, jM, null, c1794Rg0, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, (i2 & 14) | 199680, 0, 131026);
                    }
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C7005q3(str, i, 9);
                    }
                }
            }
