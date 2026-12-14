package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: Po0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1618Po0 {
    public static final List a;

    static {
        float f = 12;
        a = AbstractC6820pM.i(new C2654Zn0(62, 70, f, C0247Cj0.n, 0), new C2654Zn0(214, 116, 10, C0247Cj0.y, 500), new C2654Zn0(176, 226, f, C0247Cj0.q, 1000));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:28:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x004a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x006b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, W8 w8, JN jn, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        InterfaceC3170bi1 interfaceC3170bi2;
        W8 w9;
        BO1 bo1V;
        int i4;
        c7639sQ.d0(1731765619);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 112) == 0) {
                i3 |= c7639sQ.g(w8) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                if (c7639sQ.i(jn)) {
                    i4 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i3 & 731) == 146 || !c7639sQ.F()) {
                if (i5 != 0) {
                    interfaceC3170bi2 = C2527Yh1.b;
                } else {
                    interfaceC3170bi2 = interfaceC3170bi1;
                }
                if (i6 != 0) {
                    w9 = C8289uq0.b0;
                } else {
                    w9 = w8;
                }
                AbstractC3692df3.a(a.b(interfaceC3170bi2.k(d.c), C0247Cj0.a, AbstractC5416k63.a), null, false, ZF2.m(837629897, c7639sQ, new C4064f4(10, w9, jn)), c7639sQ, 3072);
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                w9 = w8;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C2185Va(interfaceC3170bi2, w9, jn, i, i2, 1);
            }
        }
        i3 |= 48;
        if ((i & 896) == 0) {
            if (c7639sQ.i(jn)) {
                i4 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        if ((i3 & 731) == 146) {
            if (i5 != 0) {
                interfaceC3170bi2 = C2527Yh1.b;
            } else {
                interfaceC3170bi2 = interfaceC3170bi1;
            }
            if (i6 != 0) {
                w9 = C8289uq0.b0;
            } else {
                w9 = w8;
            }
            AbstractC3692df3.a(a.b(interfaceC3170bi2.k(d.c), C0247Cj0.a, AbstractC5416k63.a), null, false, ZF2.m(837629897, c7639sQ, new C4064f4(10, w9, jn)), c7639sQ, 3072);
        } else {
            if (i5 != 0) {
                interfaceC3170bi2 = C2527Yh1.b;
            } else {
                interfaceC3170bi2 = interfaceC3170bi1;
            }
            if (i6 != 0) {
                w9 = C8289uq0.b0;
            } else {
                w9 = w8;
            }
            AbstractC3692df3.a(a.b(interfaceC3170bi2.k(d.c), C0247Cj0.a, AbstractC5416k63.a), null, false, ZF2.m(837629897, c7639sQ, new C4064f4(10, w9, jn)), c7639sQ, 3072);
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2185Va(interfaceC3170bi2, w9, jn, i, i2, 1);
        }
    }

    public static final void b(InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-2099904996);
        if (((i | 6) & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            Ki3 ki3 = AbstractC8255ui.a;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.h(6), C8289uq0.Y, c7639sQ, 54);
            int i2 = c7639sQ.P;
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
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            C6986pz0 c6986pz0 = (C6986pz0) C0787Ho0.e.getValue();
            long j = C0247Cj0.j;
            AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, AbstractC0039Aj0.q0), j, c7639sQ, 432, 0);
            DA2.b(AbstractC5952m63.i(R.string.toolsui_gz_mm_fair, c7639sQ), null, j, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC0143Bj0.O, c7639sQ, 0, 1572864, 65018);
            c7639sQ.r(true);
            interfaceC3170bi2 = c2527Yh1;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1733Qr(interfaceC3170bi2, i, 3);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r38v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r38v0 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r38v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r38v0 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r38v0 sQ, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    public static final void c(String str, String str2, InterfaceC3170bi1 interfaceC3170bi1, String str3, InterfaceC0035Ai0 interfaceC0035Ai0, String str4, InterfaceC0035Ai0 interfaceC0035Ai1, String str5, InterfaceC0035Ai0 interfaceC0035Ai2, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-1779548925);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 7168) == 0) {
            i3 |= c7639sQ.g(str3) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i3 |= c7639sQ.g(str4) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai1) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i3 |= c7639sQ.g(str5) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai2) ? 67108864 : 33554432;
        }
        int i4 = i3;
        if ((i4 & 191739611) == 38347922 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            float f = 12;
            MM mmA = KM.a(AbstractC8255ui.g(f), C8289uq0.a0, c7639sQ, 6);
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
            float f2 = 6;
            Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, AbstractC8255ui.g(f2), null, ZF2.m(830502824, c7639sQ, new C1306Mo0(str, 0, str2)), c7639sQ, 12779526, 94);
            InterfaceC3170bi1 interfaceC3170bi1H = d.h(d.d(c2527Yh1, 1.0f), AbstractC0039Aj0.m0, 0.0f, 2);
            C2175Ux1 c2175Ux1 = new C2175Ux1(f, f2, f, f2);
            c7639sQ.b0(-694536125);
            if (interfaceC0035Ai0 != null && str3 != null) {
                int i6 = i4 >> 9;
                Bb3.f(str3, interfaceC0035Ai0, AbstractC4532go0.a, interfaceC3170bi1H, false, false, c2175Ux1, c7639sQ, (i6 & 14) | 1576320 | (i6 & 112), 48);
            }
            c7639sQ.r(false);
            c7639sQ.b0(-694532000);
            if (interfaceC0035Ai1 != null && str4 != null) {
                int i7 = i4 >> 15;
                Bb3.f(str4, interfaceC0035Ai1, AbstractC4532go0.h, interfaceC3170bi1H, false, false, c2175Ux1, c7639sQ, (i7 & 14) | 1576320 | (i7 & 112), 48);
            }
            c7639sQ.r(r12);
            c7639sQ.b0(-694527968);
            if (interfaceC0035Ai2 != null && str5 != null) {
                int i8 = i4 >> 21;
                Bb3.f(str5, interfaceC0035Ai2, AbstractC4532go0.m, interfaceC3170bi1H, false, false, c2175Ux1, c7639sQ, (i8 & 14) | 1576320 | (i8 & 112), 48);
            }
            
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01fd: INVOKE (r12v2 ?? I:??[OBJECT, ARRAY]), false VIRTUAL call: sQ.r(boolean):void A[MD:(boolean):void (m)] in method: Po0.c(java.lang.String, java.lang.String, bi1, java.lang.String, Ai0, java.lang.String, Ai0, java.lang.String, Ai0, sQ, int):void, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r12v2 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 556
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC1618Po0.c(java.lang.String, java.lang.String, bi1, java.lang.String, Ai0, java.lang.String, Ai0, java.lang.String, Ai0, sQ, int):void");
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0053  */
        /* JADX WARN: Code duplicated, block: B:30:0x0057  */
        /* JADX WARN: Code duplicated, block: B:31:0x0059  */
        /* JADX WARN: Code duplicated, block: B:34:0x0081  */
        /* JADX WARN: Code duplicated, block: B:36:0x0088  */
        /* JADX WARN: Code duplicated, block: B:37:0x008c  */
        /* JADX WARN: Code duplicated, block: B:40:0x009f  */
        /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:49:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:50:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:55:0x010b  */
        /* JADX WARN: Code duplicated, block: B:58:0x0192  */
        /* JADX WARN: Code duplicated, block: B:62:0x01aa  */
        /* JADX WARN: Code duplicated, block: B:64:0x01ba  */
        /* JADX WARN: Code duplicated, block: B:66:0x01bf  */
        /* JADX WARN: Code duplicated, block: B:68:0x01cb  */
        /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
        public static final void d(String str, InterfaceC3170bi1 interfaceC3170bi1, String str2, C7639sQ c7639sQ, int i, int i2) {
            int i3;
            String str3;
            int i4;
            C2527Yh1 c2527Yh1;
            String str4;
            C3118bX1 c3118bX1B;
            int i5;
            AB1 ab1N;
            InterfaceC3170bi1 interfaceC3170bi1C;
            C4643hD0 c4643hD0;
            boolean z;
            MP mp;
            MP mp2;
            MP mp3;
            MP mp4;
            String str5;
            MM mmA;
            int i6;
            AB1 ab1N2;
            InterfaceC3170bi1 interfaceC3170bi1C2;
            String str6;
            InterfaceC3170bi1 interfaceC3170bi2;
            BO1 bo1V;
            c7639sQ.d0(-496741470);
            if ((i & 14) == 0) {
                i3 = (c7639sQ.g(str) ? 4 : 2) | i;
            } else {
                i3 = i;
            }
            int i7 = i3 | 48;
            int i8 = i2 & 4;
            if (i8 == 0) {
                if ((i & 896) == 0) {
                    str3 = str2;
                    i7 |= c7639sQ.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                }
                i4 = i7;
                if ((i4 & 731) == 146 || !c7639sQ.F()) {
                    c2527Yh1 = C2527Yh1.b;
                    if (i8 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    i5 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    z = c7639sQ.a instanceof InterfaceC5041ii;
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
                    mp = C4962iQ.f;
                    Ve3.g(c7639sQ, mp, c3118bX1B);
                    mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ, mp2, ab1N);
                    mp3 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                    }
                    mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    str5 = str4;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ, 6);
                    i6 = c7639sQ.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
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
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_gz_rm_title, c7639sQ), null, C0247Cj0.n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.x, c7639sQ, 0, 1572864, 65530);
                    DA2.b(str, AbstractC5673l42.b(c2527Yh1, false, C3461co0.h0), C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.k, c7639sQ, i4 & 14, 1572864, 65528);
                    c7639sQ.r(true);
                    c7639sQ.b0(-123305373);
                    if (str5 != null) {
                        g(str5, null, c7639sQ, (i4 >> 6) & 14);
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                    str6 = str5;
                    interfaceC3170bi2 = c2527Yh1;
                } else {
                    c7639sQ.V();
                    str6 = str3;
                    interfaceC3170bi2 = interfaceC3170bi1;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C2185Va(str, interfaceC3170bi2, str6, i, i2, 2);
                }
            }
            i7 = i3 | 432;
            str3 = str2;
            i4 = i7;
            if ((i4 & 731) == 146) {
                c2527Yh1 = C2527Yh1.b;
                if (i8 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i5 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D2);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z = c7639sQ.a instanceof InterfaceC5041ii;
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
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, c3118bX1B);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                } else {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                str5 = str4;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ, 6);
                i6 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement2);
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
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                } else {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                DA2.b(AbstractC5952m63.i(R.string.toolsui_gz_rm_title, c7639sQ), null, C0247Cj0.n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.x, c7639sQ, 0, 1572864, 65530);
                DA2.b(str, AbstractC5673l42.b(c2527Yh1, false, C3461co0.h0), C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.k, c7639sQ, i4 & 14, 1572864, 65528);
                c7639sQ.r(true);
                c7639sQ.b0(-123305373);
                if (str5 != null) {
                    g(str5, null, c7639sQ, (i4 >> 6) & 14);
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                str6 = str5;
                interfaceC3170bi2 = c2527Yh1;
            } else {
                c2527Yh1 = C2527Yh1.b;
                if (i8 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh1, 1.0f);
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                i5 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D3);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z = c7639sQ.a instanceof InterfaceC5041ii;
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
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, c3118bX1B);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                } else {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                str5 = str4;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement3 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ, 6);
                i6 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement3);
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
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                } else {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                DA2.b(AbstractC5952m63.i(R.string.toolsui_gz_rm_title, c7639sQ), null, C0247Cj0.n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.x, c7639sQ, 0, 1572864, 65530);
                DA2.b(str, AbstractC5673l42.b(c2527Yh1, false, C3461co0.h0), C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.k, c7639sQ, i4 & 14, 1572864, 65528);
                c7639sQ.r(true);
                c7639sQ.b0(-123305373);
                if (str5 != null) {
                    g(str5, null, c7639sQ, (i4 >> 6) & 14);
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                str6 = str5;
                interfaceC3170bi2 = c2527Yh1;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C2185Va(str, interfaceC3170bi2, str6, i, i2, 2);
            }
        }

        /* JADX WARN: Code duplicated, block: B:113:0x014f  */
        /* JADX WARN: Code duplicated, block: B:115:0x0157  */
        /* JADX WARN: Code duplicated, block: B:117:0x015c  */
        /* JADX WARN: Code duplicated, block: B:126:0x0187  */
        /* JADX WARN: Code duplicated, block: B:128:0x018c  */
        /* JADX WARN: Code duplicated, block: B:129:0x018e  */
        /* JADX WARN: Code duplicated, block: B:131:0x0192  */
        /* JADX WARN: Code duplicated, block: B:133:0x0195  */
        /* JADX WARN: Code duplicated, block: B:134:0x0197  */
        /* JADX WARN: Code duplicated, block: B:136:0x019b  */
        /* JADX WARN: Code duplicated, block: B:137:0x019d  */
        /* JADX WARN: Code duplicated, block: B:139:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:140:0x01a4  */
        /* JADX WARN: Code duplicated, block: B:143:0x01a9  */
        /* JADX WARN: Code duplicated, block: B:147:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:126:0x0187, please report this as an issue */
        public static final void e(String str, String str2, String str3, String str4, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, String str5, String str6, String str7, String str8, boolean z, InterfaceC0035Ai0 interfaceC0035Ai1, String str9, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i, int i2, int i3) {
            int i4;
            String str10;
            int i5;
            String str11;
            String str12;
            boolean z2;
            InterfaceC0035Ai0 interfaceC0035Ai2;
            boolean z3;
            InterfaceC0035Ai0 interfaceC0035Ai3;
            InterfaceC3170bi1 interfaceC3170bi2;
            String str13;
            String str14;
            String str15;
            String str16;
            BO1 bo1V;
            c7639sQ.d0(-597598745);
            if ((i & 14) == 0) {
                i4 = (c7639sQ.g(str) ? 4 : 2) | i;
            } else {
                i4 = i;
            }
            if ((i & 112) == 0) {
                i4 |= c7639sQ.g(str2) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                i4 |= c7639sQ.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            if ((i & 7168) == 0) {
                i4 |= c7639sQ.g(str4) ? 2048 : 1024;
            }
            if ((i & 57344) == 0) {
                i4 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
            }
            int i6 = i4 | 196608;
            if ((i & 3670016) == 0) {
                i6 |= c7639sQ.g(str5) ? 1048576 : 524288;
            }
            int i7 = i3 & 128;
            if (i7 != 0) {
                i6 |= 12582912;
            } else if ((i & 29360128) == 0) {
                i6 |= c7639sQ.g(str6) ? 8388608 : 4194304;
            }
            int i8 = i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            if (i8 != 0) {
                i6 |= 100663296;
                str10 = str7;
            } else {
                str10 = str7;
                if ((i & 234881024) == 0) {
                    i6 |= c7639sQ.g(str10) ? 67108864 : 33554432;
                }
            }
            int i9 = i3 & 512;
            if (i9 != 0) {
                i6 |= 805306368;
            } else if ((i & 1879048192) == 0) {
                i6 |= c7639sQ.g(str8) ? 536870912 : 268435456;
            }
            int i10 = i3 & 1024;
            if (i10 != 0) {
                i5 = i2 | 6;
            } else if ((i2 & 14) == 0) {
                i5 = i2 | (c7639sQ.h(z) ? 4 : 2);
            } else {
                i5 = i2;
            }
            int i11 = i3 & 2048;
            if (i11 != 0) {
                i5 |= 48;
            } else if ((i2 & 112) == 0) {
                i5 |= c7639sQ.i(interfaceC0035Ai1) ? 32 : 16;
            }
            int i12 = i5;
            int i13 = i3 & 4096;
            if (i13 == 0) {
                if ((i2 & 896) == 0) {
                    i12 |= c7639sQ.g(str9) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                }
                if ((i2 & 7168) != 0) {
                    i12 |= c7639sQ.i(interfaceC0555Fi0) ? 2048 : 1024;
                }
                if ((i6 & 1533916891) != 306783378 && (i12 & 5851) == 1170 && c7639sQ.F()) {
                    c7639sQ.V();
                    interfaceC3170bi2 = interfaceC3170bi1;
                    str16 = str6;
                    z3 = z;
                    interfaceC0035Ai3 = interfaceC0035Ai1;
                    str13 = str9;
                    str14 = str10;
                    str15 = str8;
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    if (i7 != 0) {
                        str11 = null;
                    } else {
                        str11 = str6;
                    }
                    if (i8 != 0) {
                        str10 = null;
                    }
                    if (i9 != 0) {
                        str12 = null;
                    } else {
                        str12 = str8;
                    }
                    if (i10 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i11 != 0) {
                        interfaceC0035Ai2 = C0683Go0.R;
                    } else {
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                    }
                    String str17 = i13 == 0 ? str9 : null;
                    a(c2527Yh1, null, ZF2.m(-1118728669, c7639sQ, new C1410No0(str, str5, interfaceC0555Fi0, str2, str11, str10, str12, z2, interfaceC0035Ai2, str3, str4, str17, interfaceC0035Ai0)), c7639sQ, ((i6 >> 15) & 14) | 384, 2);
                    z3 = z2;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    interfaceC3170bi2 = c2527Yh1;
                    str13 = str17;
                    str14 = str10;
                    str15 = str12;
                    str16 = str11;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C1514Oo0(str, str2, str3, str4, interfaceC0035Ai0, interfaceC3170bi2, str5, str16, str14, str15, z3, interfaceC0035Ai3, str13, interfaceC0555Fi0, i, i2, i3);
                }
            }
            i12 |= 384;
            if ((i2 & 7168) != 0) {
                i12 |= c7639sQ.i(interfaceC0555Fi0) ? 2048 : 1024;
            }
            if ((i6 & 1533916891) != 306783378) {
                C2527Yh1 c2527Yh2 = C2527Yh1.b;
                if (i7 != 0) {
                    str11 = null;
                } else {
                    str11 = str6;
                }
                if (i8 != 0) {
                    str10 = null;
                }
                if (i9 != 0) {
                    str12 = null;
                } else {
                    str12 = str8;
                }
                if (i10 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i11 != 0) {
                    interfaceC0035Ai2 = C0683Go0.R;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                if (i13 == 0) {
                }
                a(c2527Yh2, null, ZF2.m(-1118728669, c7639sQ, new C1410No0(str, str5, interfaceC0555Fi0, str2, str11, str10, str12, z2, interfaceC0035Ai2, str3, str4, str17, interfaceC0035Ai0)), c7639sQ, ((i6 >> 15) & 14) | 384, 2);
                z3 = z2;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                interfaceC3170bi2 = c2527Yh2;
                str13 = str17;
                str14 = str10;
                str15 = str12;
                str16 = str11;
            } else {
                C2527Yh1 c2527Yh3 = C2527Yh1.b;
                if (i7 != 0) {
                    str11 = null;
                } else {
                    str11 = str6;
                }
                if (i8 != 0) {
                    str10 = null;
                }
                if (i9 != 0) {
                    str12 = null;
                } else {
                    str12 = str8;
                }
                if (i10 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i11 != 0) {
                    interfaceC0035Ai2 = C0683Go0.R;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                if (i13 == 0) {
                }
                a(c2527Yh3, null, ZF2.m(-1118728669, c7639sQ, new C1410No0(str, str5, interfaceC0555Fi0, str2, str11, str10, str12, z2, interfaceC0035Ai2, str3, str4, str17, interfaceC0035Ai0)), c7639sQ, ((i6 >> 15) & 14) | 384, 2);
                z3 = z2;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                interfaceC3170bi2 = c2527Yh3;
                str13 = str17;
                str14 = str10;
                str15 = str12;
                str16 = str11;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C1514Oo0(str, str2, str3, str4, interfaceC0035Ai0, interfaceC3170bi2, str5, str16, str14, str15, z3, interfaceC0035Ai3, str13, interfaceC0555Fi0, i, i2, i3);
            }
        }

        public static final void f(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
            int i2;
            InterfaceC3170bi1 interfaceC3170bi2;
            c7639sQ.d0(-1846672);
            if ((i & 14) == 0) {
                i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = i2 | 48;
            if ((i3 & 91) == 18 && c7639sQ.F()) {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
            } else {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                QW1 qw1B = RW1.b(AbstractC0039Aj0.j0);
                float f = 12;
                InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(C4401gJ2.b(1, C0247Cj0.d0, a.b(d.d(c2527Yh1, 1.0f), C0247Cj0.c0, qw1B), qw1B), 14, f);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f), C8289uq0.Y, c7639sQ, 54);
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
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                String strI = AbstractC5952m63.i(R.string.toolsui_gz_mm_offer, c7639sQ);
                ZA2 za2 = AbstractC0143Bj0.K;
                long j = C0247Cj0.e0;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                DA2.b(strI, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 0, 1572864, 65528);
                float f2 = 4;
                interfaceC3170bi2 = c2527Yh1;
                Bb3.f(AbstractC5952m63.i(R.string.toolsui_gz_mm_offer_button, c7639sQ), interfaceC0035Ai0, AbstractC4532go0.h, d.h(c2527Yh1, AbstractC0039Aj0.k0, 0.0f, 2), false, false, new C2175Ux1(f, f2, f, f2), c7639sQ, ((i3 << 3) & 112) | 1576320, 48);
                c7639sQ.r(true);
            }
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3781e1(interfaceC0035Ai0, interfaceC3170bi2, i, 2);
            }
        }

        public static final void g(String str, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
            int i2;
            InterfaceC3170bi1 interfaceC3170bi2;
            c7639sQ.d0(-770853446);
            if ((i & 14) == 0) {
                i2 = (c7639sQ.g(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = i2 | 48;
            if ((i3 & 91) == 18 && c7639sQ.F()) {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
            } else {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                QW1 qw1B = RW1.b(AbstractC0039Aj0.r0);
                float f = 6;
                InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(C4401gJ2.b(1, C0247Cj0.h, a.b(c2527Yh1, C0247Cj0.c, qw1B), qw1B), 10, f);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f), C8289uq0.Y, c7639sQ, 54);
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
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                Bb3.a(0.0f, 0, C0247Cj0.A, c7639sQ, null);
                DA2.b(str, null, C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.N, c7639sQ, i3 & 14, 1575936, 57338);
                c7639sQ.r(true);
                interfaceC3170bi2 = c2527Yh1;
            }
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C3728do0(i, 2, interfaceC3170bi2, str);
            }
        }

        public static final void h(String str, InterfaceC3170bi1 interfaceC3170bi1, long j, C7639sQ c7639sQ, int i) {
            int i2;
            int i3;
            long j2;
            long j3;
            c7639sQ.d0(503873726);
            if ((i & 14) == 0) {
                i2 = (c7639sQ.g(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 112) == 0) {
                i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                i2 |= 128;
            }
            if ((i2 & 731) == 146 && c7639sQ.F()) {
                c7639sQ.V();
                j3 = j;
            } else {
                c7639sQ.X();
                if ((i & 1) == 0 || c7639sQ.D()) {
                    i3 = i2 & (-897);
                    j2 = C0247Cj0.u;
                } else {
                    c7639sQ.V();
                    j2 = j;
                    i3 = i2 & (-897);
                }
                c7639sQ.s();
                C9184yA0 c9184yA0C = AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "gzRadar"), 0.0f, 4800, Ea3.d(Ea3.h(4800, 0, AbstractC6207n40.d, 2), 1, 4), "gzRadarT", c7639sQ, 28728, 0);
                InterfaceC3170bi1 interfaceC3170bi1A = AbstractC5673l42.a(d.l(interfaceC3170bi1, AbstractC0039Aj0.b0), C3461co0.k0);
                InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                int i4 = c7639sQ.P;
                AB1 ab1N = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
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
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                FillElement fillElement = d.c;
                c7639sQ.b0(-805864958);
                boolean zG = c7639sQ.g(c9184yA0C);
                Object objQ = c7639sQ.Q();
                if (zG || objQ == C6300nQ.a) {
                    objQ = new C8731wV(c9184yA0C, 2);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                AbstractC6106mg3.a(fillElement, (InterfaceC0139Bi0) objQ, c7639sQ, 6);
                AbstractC6349nb3.a(str, j2, C0247Cj0.q, EnumC2550Yn0.U, null, null, c7639sQ, (i3 & 14) | 3072, 48);
                c7639sQ.r(true);
                j3 = j2;
            }
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C9085xo0(str, interfaceC3170bi1, j3, i, 1);
            }
        }

        public static final void i(String str, String str2, long j, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
            int i2;
            c7639sQ.d0(101951167);
            if ((i & 14) == 0) {
                i2 = (c7639sQ.g(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 112) == 0) {
                i2 |= c7639sQ.g(str2) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                i2 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            if ((i & 7168) == 0) {
                i2 |= c7639sQ.g(interfaceC3170bi1) ? 2048 : 1024;
            }
            if ((i2 & 5851) == 1170 && c7639sQ.F()) {
                c7639sQ.V();
            } else {
                float f = 10;
                Bb3.d(interfaceC3170bi1, AbstractC0039Aj0.i0, 0L, null, new C2175Ux1(f, f, f, f), AbstractC8255ui.c, C8289uq0.b0, ZF2.m(1616375728, c7639sQ, new C8334v1(1, j, str, str2)), c7639sQ, ((i2 >> 9) & 14) | 14377008, 12);
            }
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C5448kE(str, str2, j, interfaceC3170bi1, i);
            }
        }
    }
