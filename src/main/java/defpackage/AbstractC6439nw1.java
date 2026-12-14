package defpackage;

/* JADX INFO: renamed from: nw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6439nw1 {
    public static final float a = 4;
    public static final long b;

    static {
        C1290Mk0 c1290Mk0 = AbstractC2783aG2.a;
        long j = AbstractC2783aG2.l;
        Xa3.j(j);
        b = Xa3.p(C3298cB2.c(j) / 2, 1095216660480L & j);
    }

    public static final void a(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, boolean z2, ZA2 za2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, InterfaceC0555Fi0 interfaceC0555Fi3, InterfaceC0555Fi0 interfaceC0555Fi4, InterfaceC0555Fi0 interfaceC0555Fi5, InterfaceC0555Fi0 interfaceC0555Fi6, boolean z3, InterfaceC9234yM2 interfaceC9234yM2, C9476zG0 c9476zG0, C8940xG0 c8940xG0, boolean z4, int i, int i2, C1703Qj1 c1703Qj1, E92 e92, C1041Jz2 c1041Jz2, C7639sQ c7639sQ, int i3, int i4, int i5) {
        int i6;
        int i7;
        C1703Qj1 c1703Qj2;
        C1703Qj1 c1703Qj3;
        C1703Qj1 c1703Qj4;
        c7639sQ.d0(-1922450045);
        if ((i3 & 6) == 0) {
            i6 = (c7639sQ.g(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= c7639sQ.g(interfaceC3170bi1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= c7639sQ.h(z) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i6 |= c7639sQ.h(z2) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i6 |= c7639sQ.g(za2) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= c7639sQ.i(interfaceC0555Fi0) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= c7639sQ.i(interfaceC0555Fi1) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= c7639sQ.i(interfaceC0555Fi2) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i6 |= c7639sQ.i(interfaceC0555Fi3) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i7 = (c7639sQ.i(interfaceC0555Fi4) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= c7639sQ.i(interfaceC0555Fi5) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i7 |= c7639sQ.i(interfaceC0555Fi6) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i7 |= c7639sQ.h(z3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i7 |= c7639sQ.g(interfaceC9234yM2) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i7 |= c7639sQ.g(c9476zG0) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i7 |= c7639sQ.g(c8940xG0) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i7 |= c7639sQ.h(z4) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i7 |= c7639sQ.e(i) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i7 |= c7639sQ.e(i2) ? 536870912 : 268435456;
        }
        int i8 = i5 | 6;
        if ((i5 & 48) == 0) {
            i8 |= c7639sQ.g(e92) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i8 |= c7639sQ.g(c1041Jz2) ? 256 : 128;
        }
        int i9 = i8;
        if ((i6 & 306783379) == 306783378 && (i7 & 306783379) == 306783378 && (i9 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            c1703Qj4 = c1703Qj1;
        } else {
            c7639sQ.X();
            if ((i3 & 1) == 0 || c7639sQ.D()) {
                c1703Qj2 = null;
            } else {
                c7639sQ.V();
                c1703Qj2 = c1703Qj1;
            }
            c7639sQ.s();
            c7639sQ.b0(30062948);
            if (c1703Qj2 == null) {
                Object objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = AbstractC1329Mu.a(c7639sQ);
                }
                c1703Qj3 = (C1703Qj1) objQ;
            } else {
                c1703Qj3 = c1703Qj2;
            }
            c7639sQ.r(false);
            c7639sQ.b0(30069058);
            long jC = za2.c();
            if (jC == 16) {
                boolean zBooleanValue = ((Boolean) G83.i(c1703Qj3, c7639sQ, 0).getValue()).booleanValue();
                if (!z) {
                    jC = c1041Jz2.c;
                } else if (z3) {
                    jC = c1041Jz2.d;
                } else {
                    jC = zBooleanValue ? c1041Jz2.a : c1041Jz2.b;
                }
            }
            long j = jC;
            c7639sQ.r(false);
            AbstractC4242fi3.a(VA2.a.a(c1041Jz2.k), ZF2.m(-1886965181, c7639sQ, new C5367jw1(interfaceC3170bi1, interfaceC0555Fi0, (GY) c7639sQ.l(CQ.f), z3, c1041Jz2, str, interfaceC0139Bi0, z, z2, za2.e(new ZA2(j, 0L, null, null, 0L, null, 0, 0L, null, 16777214)), c9476zG0, c8940xG0, z4, i, i2, interfaceC9234yM2, c1703Qj3, interfaceC0555Fi1, interfaceC0555Fi2, interfaceC0555Fi3, interfaceC0555Fi4, interfaceC0555Fi5, interfaceC0555Fi6, e92)), c7639sQ, 56);
            c1703Qj4 = c1703Qj2;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5635kw1(str, interfaceC0139Bi0, interfaceC3170bi1, z, z2, za2, interfaceC0555Fi0, interfaceC0555Fi1, interfaceC0555Fi2, interfaceC0555Fi3, interfaceC0555Fi4, interfaceC0555Fi5, interfaceC0555Fi6, z3, interfaceC9234yM2, c9476zG0, c8940xG0, z4, i, i2, c1703Qj4, e92, c1041Jz2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v23 */
    public static final void b(InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, JN jn2, JN jn3, JN jn4, JN jn5, JN jn6, boolean z, float f, InterfaceC0139Bi0 interfaceC0139Bi0, JN jn7, JN jn8, InterfaceC1967Sx1 interfaceC1967Sx1, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        int i4;
        InterfaceC1967Sx1 interfaceC1967Sx2;
        ?? r3;
        C4643hD0 c4643hD0;
        boolean z2;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        c7639sQ.d0(1408290209);
        if ((i & 6) == 0) {
            i3 = (c7639sQ.g(c2527Yh1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= c7639sQ.i(jn) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= c7639sQ.i(jn2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= c7639sQ.i(jn3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= c7639sQ.i(jn4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= c7639sQ.i(jn5) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= c7639sQ.i(jn6) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= c7639sQ.h(z) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= c7639sQ.d(f) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = (c7639sQ.i(interfaceC0139Bi0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c7639sQ.i(jn7) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= c7639sQ.i(jn8) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            interfaceC1967Sx2 = interfaceC1967Sx1;
            i4 |= c7639sQ.g(interfaceC1967Sx2) ? 2048 : 1024;
        } else {
            interfaceC1967Sx2 = interfaceC1967Sx1;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            boolean z3 = ((i4 & 14) == 4) | ((234881024 & i3) == 67108864) | ((1879048192 & i3) == 536870912) | ((i4 & 7168) == 2048);
            Object objQ = c7639sQ.Q();
            if (z3 || objQ == C6300nQ.a) {
                objQ = new C6975pw1(interfaceC0139Bi0, z, f, interfaceC1967Sx2);
                c7639sQ.l0(objQ);
            }
            C6975pw1 c6975pw1 = (C6975pw1) objQ;
            EnumC8144uI0 enumC8144uI0 = (EnumC8144uI0) c7639sQ.l(CQ.l);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0190: INVOKE (r10v1 'interfaceC3170bi1C' bi1) = (r52v0 'c7639sQ' sQ), (r23v0 ?? I:??[OBJECT, ARRAY]) STATIC call: bi3.c(sQ, bi1):bi1 A[DECLARE_VAR, MD:(sQ, bi1):bi1 (m)] in method: nw1.b(Fi0, JN, JN, JN, JN, JN, JN, boolean, float, Bi0, JN, JN, Sx1, sQ, int, int):void, file: classes.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1446
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC6439nw1.b(Fi0, JN, JN, JN, JN, JN, JN, boolean, float, Bi0, JN, JN, Sx1, sQ, int, int):void");
        }

        public static final int c(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, long j, float f2, InterfaceC1967Sx1 interfaceC1967Sx1) {
            int[] iArr = {i7, i3, i4, ZF2.k(f, i6, 0)};
            for (int i9 = 0; i9 < 4; i9++) {
                i5 = Math.max(i5, iArr[i9]);
            }
            float fD = interfaceC1967Sx1.d() * f2;
            return Math.max(C5772lS.j(j), Math.max(i, Math.max(i2, AbstractC7404rY0.l(ZF2.j(fD, Math.max(fD, i6 / 2.0f), f) + i5 + (interfaceC1967Sx1.c() * f2)))) + i8);
        }

        public static final int d(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, float f2, InterfaceC1967Sx1 interfaceC1967Sx1) {
            int i8 = i3 + i4;
            int iMax = Math.max(i5 + i8, Math.max(i7 + i8, ZF2.k(f, i6, 0))) + i + i2;
            EnumC8144uI0 enumC8144uI0 = EnumC8144uI0.O;
            return Math.max(iMax, Math.max(AbstractC7404rY0.l((i6 + ((interfaceC1967Sx1.b(enumC8144uI0) + interfaceC1967Sx1.a(enumC8144uI0)) * f2)) * f), C5772lS.k(j)));
        }

        public static final int e(boolean z, int i, int i2, AbstractC4380gE1 abstractC4380gE1, AbstractC4380gE1 abstractC4380gE2) {
            if (z) {
                i2 = Math.round((1 + 0.0f) * ((i - abstractC4380gE2.P) / 2.0f));
            }
            return Math.max(i2, AbstractC2184Uz2.e(abstractC4380gE1) / 2);
        }
    }
