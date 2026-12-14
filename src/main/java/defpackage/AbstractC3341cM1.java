package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: cM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3341cM1 {
    public static final float a;
    public static final InterfaceC3170bi1 b;
    public static final float c = 240;
    public static final float d;
    public static final float e;
    public static final CV f;
    public static final CV g;
    public static final CV h;
    public static final CV i;
    public static final CV j;

    static {
        float f2 = 10;
        a = f2;
        b = a.o(AbstractC5673l42.b(androidx.compose.ui.layout.a.b(C2527Yh1.b, TP.n0), true, FI1.W), 0.0f, f2, 1);
        float f3 = AbstractC3609dM1.c;
        d = f3;
        e = AbstractC3609dM1.d - (f3 * 2);
        f = new CV(0.2f, 0.0f, 0.8f, 1.0f);
        g = new CV(0.4f, 0.0f, 1.0f, 1.0f);
        h = new CV(0.0f, 0.0f, 0.65f, 1.0f);
        i = new CV(0.1f, 0.0f, 0.45f, 1.0f);
        j = new CV(0.4f, 0.0f, 0.2f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:76:0x0218  */
    /* JADX WARN: Code duplicated, block: B:77:0x021a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0224  */
    /* JADX WARN: Code duplicated, block: B:82:0x022a  */
    /* JADX WARN: Code duplicated, block: B:88:0x023b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0246  */
    /* JADX WARN: Code duplicated, block: B:96:0x0274  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, long j2, float f2, long j3, int i2, C7639sQ c7639sQ, int i3, int i4) {
        InterfaceC3170bi1 interfaceC3170bi2;
        int i5;
        float f3;
        long j4;
        int i6;
        InterfaceC3170bi1 interfaceC3170bi3;
        float f4;
        InterfaceC3170bi1 interfaceC3170bi4;
        int i7;
        int i8;
        long j5;
        float f5;
        C8279un2 c8279un2;
        int i9;
        long j6;
        float f6;
        C9184yA0 c9184yA0D;
        C9184yA0 c9184yA0C;
        C9184yA0 c9184yA0C2;
        C9184yA0 c9184yA0C3;
        boolean z;
        boolean z2;
        Object objQ;
        int i10;
        InterfaceC3170bi1 interfaceC3170bi5;
        long j7;
        int i11;
        BO1 bo1V;
        int i12;
        c7639sQ.d0(-115871647);
        int i13 = i4 & 1;
        if (i13 != 0) {
            i5 = i3 | 6;
            interfaceC3170bi2 = interfaceC3170bi1;
        } else if ((i3 & 6) == 0) {
            interfaceC3170bi2 = interfaceC3170bi1;
            i5 = (c7639sQ.g(interfaceC3170bi2) ? 4 : 2) | i3;
        } else {
            interfaceC3170bi2 = interfaceC3170bi1;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= c7639sQ.f(j2) ? 32 : 16;
        }
        int i14 = i4 & 4;
        if (i14 == 0) {
            if ((i3 & 384) == 0) {
                f3 = f2;
                i5 |= c7639sQ.d(f3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            if ((i3 & 3072) == 0) {
                j4 = j3;
                if ((i4 & 8) == 0 || !c7639sQ.f(j4)) {
                    i12 = 1024;
                } else {
                    i12 = 2048;
                }
                i5 |= i12;
            } else {
                j4 = j3;
            }
            i6 = i5 | 24576;
            if ((i6 & 9363) == 9362 || !c7639sQ.F()) {
                c7639sQ.X();
                if ((i3 & 1) != 0 || c7639sQ.D()) {
                    if (i13 != 0) {
                        interfaceC3170bi3 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi3 = interfaceC3170bi2;
                    }
                    if (i14 != 0) {
                        f4 = UL1.a;
                    } else {
                        f4 = f3;
                    }
                    if ((i4 & 8) != 0) {
                        float f7 = UL1.a;
                        i6 &= -7169;
                        j4 = C8427vM.g;
                    }
                    interfaceC3170bi4 = interfaceC3170bi3;
                    i7 = UL1.c;
                    i8 = i6;
                    j5 = j4;
                    f5 = f4;
                } else {
                    c7639sQ.V();
                    if ((i4 & 8) != 0) {
                        i6 &= -7169;
                    }
                    i7 = i2;
                    interfaceC3170bi4 = interfaceC3170bi2;
                    j5 = j4;
                    f5 = f3;
                    i8 = i6;
                }
                c7639sQ.s();
                c8279un2 = new C8279un2(((GY) c7639sQ.l(CQ.f)).C(f5), 0.0f, i7, 0, null, 26);
                BA0 ba0H = AbstractC9048xf3.h(1, c7639sQ, null);
                UF2 uf2 = VJ2.b;
                C5407k5 c5407k5 = AbstractC6207n40.d;
                i9 = i8;
                j6 = j5;
                f6 = f5;
                InterfaceC3170bi1 interfaceC3170bi6 = interfaceC3170bi4;
                c9184yA0D = AbstractC9048xf3.d(ba0H, 0, 5, uf2, Ea3.d(Ea3.h(6660, 0, c5407k5, 2), 0, 6), null, c7639sQ, 33208, 16);
                c9184yA0C = AbstractC9048xf3.c(ba0H, 0.0f, 286.0f, Ea3.d(Ea3.h(1332, 0, c5407k5, 2), 0, 6), null, c7639sQ, 4536, 8);
                C5062in c5062in = new C5062in(6);
                c5062in.a = 1332;
                CG0 cg0A = c5062in.a(0, Float.valueOf(0.0f));
                CV cv = j;
                cg0A.b = cv;
                c5062in.a(666, Float.valueOf(290.0f));
                c9184yA0C2 = AbstractC9048xf3.c(ba0H, 0.0f, 290.0f, Ea3.d(new DG0(c5062in), 0, 6), null, c7639sQ, 4536, 8);
                C5062in c5062in2 = new C5062in(6);
                c5062in2.a = 1332;
                c5062in2.a(666, Float.valueOf(0.0f)).b = cv;
                c5062in2.a(c5062in2.a, Float.valueOf(290.0f));
                c9184yA0C3 = AbstractC9048xf3.c(ba0H, 0.0f, 290.0f, Ea3.d(new DG0(c5062in2), 0, 6), null, c7639sQ, 4536, 8);
                InterfaceC3170bi1 interfaceC3170bi1L = d.l(AbstractC5673l42.b(interfaceC3170bi6, true, FI1.X), e);
                boolean zI = ((((i9 & 7168) ^ 3072) <= 2048 && c7639sQ.f(j6)) || (i9 & 3072) == 2048) | c7639sQ.i(
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x020e: ARITH (r2v28 'zI' boolean) = (wrap boolean:0x0208: ARITH (wrap boolean:0x0202: ARITH (wrap boolean:0x01fc: ARITH (wrap boolean:0x01f6: ARITH (wrap boolean:?: TERNARY null = ((((wrap int:0x01d9: ARITH (wrap int:0x01d7: ARITH (r28v0 'i9' int) & (7168 int) A[WRAPPED]) ^ (3072 int) A[WRAPPED]) <= (2048 int) && (wrap boolean:0x01e1: INVOKE (r39v0 'c7639sQ' sQ), (r29v0 'j6' long) VIRTUAL call: sQ.f(long):boolean A[MD:(long):boolean (m), WRAPPED]) == true) || (wrap int:0x01e7: ARITH (r28v0 'i9' int) & (3072 int) A[WRAPPED]) == (2048 int))) ? true : false) | (wrap boolean:0x01f2: INVOKE (r39v0 'c7639sQ' sQ), (r27v0 java.lang.Object) VIRTUAL call: sQ.i(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DONT_WRAP, WRAPPED]) | (wrap boolean:0x01f8: INVOKE (r39v0 'c7639sQ' sQ), (r8v4 'c9184yA0D' yA0) VIRTUAL call: sQ.g(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DONT_WRAP, WRAPPED]) | (wrap boolean:0x01fe: INVOKE (r39v0 'c7639sQ' sQ), (r7v7 'c9184yA0C2' yA0) VIRTUAL call: sQ.g(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DONT_WRAP, WRAPPED]) | (wrap boolean:0x0204: INVOKE (r39v0 'c7639sQ' sQ), (r6v10 'c9184yA0C3' yA0) VIRTUAL call: sQ.g(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DONT_WRAP, WRAPPED]) | (wrap boolean:0x020a: INVOKE (r39v0 'c7639sQ' sQ), (r15v2 'c9184yA0C' yA0) VIRTUAL call: sQ.g(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DECLARE_VAR] in method: cM1.a(bi1, long, float, long, int, sQ, int, int):void, file: classes.dex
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
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r27v0 java.lang.Object
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 643
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC3341cM1.a(bi1, long, float, long, int, sQ, int, int):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v9 ??, still in use, count: 1, list:
                  (r1v9 ?? I:java.lang.Object) from 0x01af: INVOKE (r28v0 ?? I:sQ), (r1v9 ?? I:java.lang.Object) VIRTUAL call: sQ.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
                */
            public static final void b(
            /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v9 ??, still in use, count: 1, list:
                  (r1v9 ?? I:java.lang.Object) from 0x01af: INVOKE (r28v0 ?? I:sQ), (r1v9 ?? I:java.lang.Object) VIRTUAL call: sQ.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                */
            /*  JADX ERROR: Method generation error
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
                	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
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
                */

            public static final void c(InterfaceC3170bi1 interfaceC3170bi1, long j2, long j3, int i2, float f2, C7639sQ c7639sQ, int i3) {
                int i4;
                int i5;
                long j4;
                int i6;
                float f3;
                long j5;
                long j6;
                long j7;
                int i7;
                float f4;
                long j8;
                c7639sQ.d0(567589233);
                if ((i3 & 6) == 0) {
                    i4 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i3;
                } else {
                    i4 = i3;
                }
                if ((i3 & 48) == 0) {
                    i4 |= 16;
                }
                if ((i3 & 384) == 0) {
                    i4 |= 128;
                }
                int i8 = i4 | 27648;
                if ((i8 & 9363) == 9362 && c7639sQ.F()) {
                    c7639sQ.V();
                    j8 = j2;
                    j7 = j3;
                    i7 = i2;
                    f4 = f2;
                } else {
                    c7639sQ.X();
                    if ((i3 & 1) == 0 || c7639sQ.D()) {
                        float f5 = UL1.a;
                        float f6 = AbstractC3609dM1.a;
                        long jD = BM.d(26, c7639sQ);
                        long jD2 = BM.d(32, c7639sQ);
                        i5 = i8 & (-1009);
                        j4 = jD;
                        i6 = UL1.b;
                        f3 = UL1.e;
                        j5 = jD2;
                    } else {
                        c7639sQ.V();
                        j4 = j2;
                        j5 = j3;
                        i6 = i2;
                        f3 = f2;
                        i5 = i8 & (-1009);
                    }
                    c7639sQ.s();
                    BA0 ba0H = AbstractC9048xf3.h(1, c7639sQ, null);
                    C5062in c5062in = new C5062in(6);
                    c5062in.a = 1800;
                    c5062in.a(0, Float.valueOf(0.0f)).b = f;
                    c5062in.a(750, Float.valueOf(1.0f));
                    long j9 = j5;
                    C9184yA0 c9184yA0C = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(new DG0(c5062in), 0, 6), null, c7639sQ, 4536, 8);
                    C5062in c5062in2 = new C5062in(6);
                    c5062in2.a = 1800;
                    c5062in2.a(333, Float.valueOf(0.0f)).b = g;
                    c5062in2.a(1183, Float.valueOf(1.0f));
                    C9184yA0 c9184yA0C2 = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(new DG0(c5062in2), 0, 6), null, c7639sQ, 4536, 8);
                    C5062in c5062in3 = new C5062in(6);
                    c5062in3.a = 1800;
                    c5062in3.a(1000, Float.valueOf(0.0f)).b = h;
                    c5062in3.a(1567, Float.valueOf(1.0f));
                    C9184yA0 c9184yA0C3 = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(new DG0(c5062in3), 0, 6), null, c7639sQ, 4536, 8);
                    C5062in c5062in4 = new C5062in(6);
                    c5062in4.a = 1800;
                    c5062in4.a(1267, Float.valueOf(0.0f)).b = i;
                    c5062in4.a(1800, Float.valueOf(1.0f));
                    C9184yA0 c9184yA0C4 = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(new DG0(c5062in4), 0, 6), null, c7639sQ, 4536, 8);
                    InterfaceC3170bi1 interfaceC3170bi1M = d.m(AbstractC5673l42.b(interfaceC3170bi1.k(b), true, FI1.X), c, d);
                    boolean zG = ((i5 & 7168) == 2048) | ((57344 & i5) == 16384) | c7639sQ.g(c9184yA0C) | c7639sQ.f(j9) | c7639sQ.g(c9184yA0C2) | c7639sQ.f(j4) | c7639sQ.g(c9184yA0C3) | c7639sQ.g(c9184yA0C4);
                    Object objQ = c7639sQ.Q();
                    if (zG || objQ == C6300nQ.a) {
                        j6 = j4;
                        objQ = new C2806aM1(i6, f3, c9184yA0C, j9, c9184yA0C2, j6, c9184yA0C3, c9184yA0C4);
                        c7639sQ.l0(objQ);
                    } else {
                        j6 = j4;
                    }
                    AbstractC6106mg3.a(interfaceC3170bi1M, (InterfaceC0139Bi0) objQ, c7639sQ, 0);
                    j7 = j9;
                    i7 = i6;
                    f4 = f3;
                    j8 = j6;
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C3074bM1(interfaceC3170bi1, j8, j7, i7, f4, i3);
                }
            }

            public static final void d(InterfaceC2990b30 interfaceC2990b30, float f2, float f3, long j2, float f4, int i2) {
                float fD = C2088Ub2.d(interfaceC2990b30.d());
                float fB = C2088Ub2.b(interfaceC2990b30.d());
                float f5 = 2;
                float f6 = fB / f5;
                boolean z = interfaceC2990b30.getLayoutDirection() == EnumC8144uI0.O;
                float f7 = (z ? f2 : 1.0f - f3) * fD;
                float f8 = (z ? f3 : 1.0f - f2) * fD;
                if (AbstractC7291r63.a(i2, 0) || fB > fD) {
                    interfaceC2990b30.y(j2, R73.a(f7, f6), R73.a(f8, f6), f4, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                    return;
                }
                float f9 = f4 / f5;
                C7875tI c7875tI = new C7875tI(f9, fD - f9);
                float fFloatValue = ((Number) AbstractC9316yf3.k(Float.valueOf(f7), c7875tI)).floatValue();
                float fFloatValue2 = ((Number) AbstractC9316yf3.k(Float.valueOf(f8), c7875tI)).floatValue();
                if (Math.abs(f3 - f2) > 0.0f) {
                    interfaceC2990b30.y(j2, R73.a(fFloatValue, f6), R73.a(fFloatValue2, f6), f4, (496 & 16) != 0 ? 0 : i2, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                }
            }

            public static final void e(InterfaceC2990b30 interfaceC2990b30, float f2, float f3, long j2, C8279un2 c8279un2) {
                float f4 = 2;
                float f5 = c8279un2.a / f4;
                float fD = C2088Ub2.d(interfaceC2990b30.d()) - (f4 * f5);
                interfaceC2990b30.j0(j2, f2, f3, R73.a(f5, f5), AbstractC4986iW.a(fD, fD), 1.0f, c8279un2, null, 3);
            }
        }
