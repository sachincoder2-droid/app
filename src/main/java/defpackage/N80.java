package defpackage;

import android.content.res.Configuration;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class N80 {
    public static final float a = 16;

    public static final void a(boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        Throwable th;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(2067579792);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        int i4 = i2 | 384;
        if ((i & 3072) == 0) {
            i4 |= c7639sQ.i(jn) ? 2048 : 1024;
        }
        int i5 = i4;
        if ((i5 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            Object obj = (Configuration) c7639sQ.l(AndroidCompositionLocals_androidKt.a);
            View view = (View) c7639sQ.l(AndroidCompositionLocals_androidKt.f);
            GY gy = (GY) c7639sQ.l(CQ.f);
            int iV = gy.V(AbstractC5831lf1.a);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ == c6536oI) {
                objQ = T03.h(null, h53);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = R03.d(0);
                c7639sQ.l0(objQ2);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objQ2;
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                objQ3 = R03.d(0);
                c7639sQ.l0(objQ3);
            }
            C8322uy1 c8322uy2 = (C8322uy1) objQ3;
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == c6536oI) {
                objQ4 = new C0335Df0();
                c7639sQ.l0(objQ4);
            }
            C0335Df0 c0335Df0 = (C0335Df0) objQ4;
            InterfaceC0141Bi2 interfaceC0141Bi2 = (InterfaceC0141Bi2) c7639sQ.l(CQ.n);
            String strE = AbstractC6756p63.e(R.string.m3c_dropdown_menu_expanded, c7639sQ);
            String strE2 = AbstractC6756p63.e(R.string.m3c_dropdown_menu_collapsed, c7639sQ);
            String strE3 = AbstractC6756p63.e(R.string.m3c_dropdown_menu_toggle, c7639sQ);
            Object objQ5 = c7639sQ.Q();
            if (objQ5 == c6536oI) {
                objQ5 = T03.h(new C3155bf1(), h53);
                c7639sQ.l0(objQ5);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ5;
            int i6 = i5 & 14;
            int i7 = i5 & 112;
            boolean zG = (i6 == 4) | (i7 == 32) | c7639sQ.g(obj) | c7639sQ.g(view) | c7639sQ.g(gy);
            Object objQ6 = c7639sQ.Q();
            if (zG || objQ6 == c6536oI) {
                i3 = i6;
                th = null;
                Object i80 = new I80(c0335Df0, z, strE, strE2, strE3, interfaceC0141Bi2, interfaceC6123mk2, interfaceC0139Bi0, c8322uy1, c8322uy2);
                c7639sQ.l0(i80);
                objQ6 = i80;
            } else {
                i3 = i6;
                th = null;
            }
            I80 i81 = (I80) objQ6;
            boolean zI = c7639sQ.i(view) | c7639sQ.e(iV);
            Object objQ7 = c7639sQ.Q();
            if (zI || objQ7 == c6536oI) {
                objQ7 = new LM(view, iV, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0193: CONSTRUCTOR (r2v5 'objQ7' java.lang.Object) = 
                      (r6v1 'view' android.view.View)
                      (r4v0 'iV' int)
                      (r19v0 ?? I:java.lang.Object)
                      (r20v1 'c8322uy1' uy1)
                      (r9v5 'c8322uy2' uy1)
                      (1 int)
                     A[MD:(java.lang.Object, int, java.lang.Object, mk1, mk1, int):void (m)] call: LM.<init>(java.lang.Object, int, java.lang.Object, mk1, mk1, int):void type: CONSTRUCTOR in method: N80.a(boolean, Bi0, bi1, JN, sQ, int):void, file: classes.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 665
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.N80.a(boolean, Bi0, bi1, JN, sQ, int):void");
            }

            public static final void b(View view, GY gy, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
                int i2;
                c7639sQ.d0(-1319522472);
                if ((i & 6) == 0) {
                    i2 = (c7639sQ.i(view) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= c7639sQ.g(gy) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= c7639sQ.i(interfaceC0035Ai0) ? 256 : 128;
                }
                if ((i2 & 147) == 146 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    boolean zI = ((i2 & 896) == 256) | c7639sQ.i(view);
                    Object objQ = c7639sQ.Q();
                    if (zI || objQ == C6300nQ.a) {
                        objQ = new C1(27, view, interfaceC0035Ai0);
                        c7639sQ.l0(objQ);
                    }
                    A03.b(view, gy, (InterfaceC0139Bi0) objQ, c7639sQ);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new B1((Object) view, (Object) gy, (Object) interfaceC0035Ai0, i, 18);
                }
            }

            /* JADX WARN: Code duplicated, block: B:8:0x0021  */
            public static final int c(int i, C6298nP1 c6298nP1, C6298nP1 c6298nP2) {
                int iL;
                float f = i;
                float f2 = c6298nP1.b;
                float f3 = f2 + f;
                float f4 = c6298nP1.d;
                float f5 = f4 - f;
                float f6 = c6298nP2.b;
                if (f6 <= f4) {
                    float f7 = c6298nP2.d;
                    if (f7 < f2) {
                        iL = AbstractC7404rY0.l(f5 - f3);
                    } else {
                        iL = AbstractC7404rY0.l(Math.max(f6 - f3, f5 - f7));
                    }
                } else {
                    iL = AbstractC7404rY0.l(f5 - f3);
                }
                return Math.max(iL, 0);
            }
        }
