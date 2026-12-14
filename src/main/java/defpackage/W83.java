package defpackage;

import android.content.Context;
import android.os.Looper;
import androidx.compose.animation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public abstract class W83 {
    public static volatile boolean a;

    public static final void a(C5 c5, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC3170bi1 interfaceC3170bi2;
        int i3 = 1;
        int i4 = 4;
        c7639sQ.d0(1319610535);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c5) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i5 = i2 | 48;
        if ((i5 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            interfaceC3170bi2 = C2527Yh1.b;
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            boolean z = c5 != null;
            C4616h70 c4616h70A = AbstractC3545d70.a(null, 3);
            G1 g1 = G1.V;
            Map map = AbstractC8430vM2.a;
            C2294Wb0 c2294Wb0 = null;
            C8123uD c8123uD = null;
            boolean z2 = false;
            LinkedHashMap linkedHashMap = null;
            a.c(z, interfaceC3170bi2, c4616h70A.a(new C4616h70(new PE2(null, new C0013Ac2(new C2265Vu(i4, g1), Ea3.f(0.0f, 400.0f, new WB0(Kf3.a(1, 1)), 1)), null, null, false, null, 61))), AbstractC3545d70.b(null, 3).a(new B80(new PE2(c2294Wb0, new C0013Ac2(new C2265Vu(5, G1.W), Ea3.f(0.0f, 400.0f, new WB0(Kf3.a(1, 1)), 1)), c8123uD, null, z2, linkedHashMap, 61))), null, ZF2.m(-607857457, c7639sQ, new C4064f4(i3, c5, context)), c7639sQ, (i5 & 112) | 200064, 16);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(c5, interfaceC3170bi2, i, 2);
        }
    }

    public static final void b(C5 c5, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1452447377);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c5) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(d.d(C2527Yh1.b, 1.0f), 0.0f, 4, 1);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i3 = c7639sQ.P;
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            a(c5, null, c7639sQ, i2 & 14);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(c5, i, 0);
        }
    }

    public static final void c(EnumC2025Tm enumC2025Tm, float f, boolean z, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        C7639sQ c7639sQ2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(1098485223);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC2025Tm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.d(f) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i3 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            BA0 ba0H = AbstractC9048xf3.h(0, c7639sQ, "liveAvatar");
            int i4 = z ? 1300 : 2600;
            CV cv = AbstractC6207n40.a;
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(Ea3.h(i4, 0, cv, 2), 2, 4), "bob", c7639sQ, 29112, 0);
            C9184yA0 c9184yA0C2 = AbstractC9048xf3.c(ba0H, -1.0f, 1.0f, Ea3.d(Ea3.h((i4 * 13) / 10, 0, cv, 2), 2, 4), "sway", c7639sQ, 29112, 0);
            C5407k5 c5407k5 = AbstractC6207n40.d;
            C9184yA0 c9184yA0C3 = AbstractC9048xf3.c(ba0H, 0.0f, 360.0f, Ea3.d(Ea3.h(1600, 0, c5407k5, 2), 0, 6), "spin", c7639sQ, 29112, 0);
            C9184yA0 c9184yA0C4 = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(Ea3.h(1200, 0, c5407k5, 2), 0, 6), "twinkle", c7639sQ, 29112, 0);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, f);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1L);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            FillElement fillElement = d.c;
            c7639sQ.b0(-567317862);
            int i6 = i3 & 112;
            boolean zG = ((i3 & 896) == 256) | (i6 == 32) | c7639sQ.g(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0182: ARITH (r0v13 'zG' boolean) = (wrap boolean:0x017d: ARITH (wrap boolean:0x0178: ARITH (wrap boolean:?: TERNARY null = ((wrap int:0x016f: ARITH (r0v6 'i3' int) & (896 int) A[WRAPPED]) == (256 int)) ? true : false) | (wrap boolean:0x016d: ARITH (wrap boolean:?: TERNARY null = ((r11v8 'i6' int) == (32 int)) ? true : false) | (wrap boolean:0x0169: INVOKE (r29v0 'c7639sQ' sQ), (r23v0 java.lang.Object) VIRTUAL call: sQ.g(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DONT_WRAP, WRAPPED]) A[DONT_WRAP, WRAPPED]) | (wrap boolean:0x0179: INVOKE (r29v0 'c7639sQ' sQ), (r15v6 'c9184yA0C3' yA0) VIRTUAL call: sQ.g(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DONT_WRAP, WRAPPED]) | (wrap boolean:0x017e: INVOKE (r29v0 'c7639sQ' sQ), (r8v15 'c9184yA0C4' yA0) VIRTUAL call: sQ.g(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED]) A[DECLARE_VAR] in method: W83.c(Tm, float, boolean, bi1, sQ, int):void, file: classes.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 556
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: defpackage.W83.c(Tm, float, boolean, bi1, sQ, int):void");
        }

        public static Object d(C8795wi3 c8795wi3) throws InterruptedException {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                throw new IllegalStateException("Must not be called on the main application thread");
            }
            Je3.g();
            Je3.i(c8795wi3, "Task must not be null");
            if (c8795wi3.h()) {
                return p(c8795wi3);
            }
            RF0 rf0 = new RF0(21);
            ExecutorC3510d00 executorC3510d00 = AbstractC2376Wv2.b;
            c8795wi3.c(executorC3510d00, rf0);
            c8795wi3.b(executorC3510d00, rf0);
            c8795wi3.b.A(new V63(executorC3510d00, (InterfaceC1004Jq1) rf0));
            c8795wi3.p();
            ((CountDownLatch) rf0.P).await();
            return p(c8795wi3);
        }

        public static Object e(C8795wi3 c8795wi3, long j, TimeUnit timeUnit) throws TimeoutException {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                throw new IllegalStateException("Must not be called on the main application thread");
            }
            Je3.g();
            Je3.i(c8795wi3, "Task must not be null");
            Je3.i(timeUnit, "TimeUnit must not be null");
            if (c8795wi3.h()) {
                return p(c8795wi3);
            }
            RF0 rf0 = new RF0(21);
            ExecutorC3510d00 executorC3510d00 = AbstractC2376Wv2.b;
            c8795wi3.c(executorC3510d00, rf0);
            c8795wi3.b(executorC3510d00, rf0);
            c8795wi3.b.A(new V63(executorC3510d00, (InterfaceC1004Jq1) rf0));
            c8795wi3.p();
            if (((CountDownLatch) rf0.P).await(j, timeUnit)) {
                return p(c8795wi3);
            }
            throw new TimeoutException("Timed out waiting for Task");
        }

        public static C8795wi3 f(Executor executor, Callable callable) {
            Je3.i(executor, "Executor must not be null");
            C8795wi3 c8795wi3 = new C8795wi3();
            executor.execute(new dj3(0, c8795wi3, callable));
            return c8795wi3;
        }

        public static final int g(EnumC2025Tm enumC2025Tm) {
            switch (enumC2025Tm.ordinal()) {
                case 0:
                    return R.drawable.agent_scientist;
                case 1:
                    return R.drawable.agent_man_detective;
                case 2:
                    return R.drawable.agent_money_mouth_face;
                case 3:
                    return R.drawable.agent_artist;
                case 4:
                    return R.drawable.agent_woman_technologist;
                case 5:
                    return R.drawable.agent_technologist;
                case 6:
                    return R.drawable.agent_office_worker;
                case 7:
                    return R.drawable.agent_singer;
                case 8:
                    return R.drawable.agent_ninja;
                case 9:
                    return R.drawable.agent_guard;
                case 10:
                    return R.drawable.agent_pilot;
                case 11:
                    return R.drawable.agent_mechanic;
                case 12:
                    return R.drawable.agent_person_superhero;
                case TYPE_UINT32_VALUE:
                    return R.drawable.agent_astronaut;
                case TYPE_ENUM_VALUE:
                    return R.drawable.agent_teacher;
                case TYPE_SFIXED32_VALUE:
                    return R.drawable.agent_student;
                case 16:
                    return R.drawable.agent_nerd_face;
                case TYPE_SINT32_VALUE:
                    return R.drawable.agent_person_mage;
                case TYPE_SINT64_VALUE:
                    return R.drawable.agent_crystal_ball;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    return R.drawable.agent_ghost;
                case 20:
                    return R.drawable.agent_alien;
                case 21:
                    return R.drawable.agent_robot;
                case 22:
                    return R.drawable.agent_judge;
                case 23:
                    return R.drawable.agent_person_genie;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    return R.drawable.agent_brain;
                case 25:
                    return R.drawable.agent_cat_with_wry_smile;
                case 26:
                    return R.drawable.agent_cook;
                case 27:
                    return R.drawable.agent_health_worker;
                default:
                    throw new C6288nN();
            }
        }

        public static final C0751Hf0 h(C0751Hf0 c0751Hf0) {
            int iOrdinal = c0751Hf0.R0().ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    AbstractC2902ai1 abstractC2902ai1 = c0751Hf0.O;
                    if (!abstractC2902ai1.a0) {
                        throw new IllegalStateException("visitChildren called on an unattached node".toString());
                    }
                    C8266uk1 c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                    AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T;
                    if (abstractC2902ai2 == null) {
                        S03.a(c8266uk1, abstractC2902ai1);
                    } else {
                        c8266uk1.c(abstractC2902ai2);
                    }
                    while (c8266uk1.m()) {
                        AbstractC2902ai1 abstractC2902ai1B = (AbstractC2902ai1) c8266uk1.o(c8266uk1.Q - 1);
                        if ((abstractC2902ai1B.R & 1024) == 0) {
                            S03.a(c8266uk1, abstractC2902ai1B);
                        } else {
                            while (abstractC2902ai1B != null) {
                                if ((abstractC2902ai1B.Q & 1024) != 0) {
                                    C8266uk1 c8266uk2 = null;
                                    while (abstractC2902ai1B != null) {
                                        if (abstractC2902ai1B instanceof C0751Hf0) {
                                            C0751Hf0 c0751Hf0H = h((C0751Hf0) abstractC2902ai1B);
                                            if (c0751Hf0H != null) {
                                                return c0751Hf0H;
                                            }
                                        } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                            int i = 0;
                                            for (AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.T) {
                                                if ((abstractC2902ai3.Q & 1024) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        abstractC2902ai1B = abstractC2902ai3;
                                                    } else {
                                                        if (c8266uk2 == null) {
                                                            c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                                                        }
                                                        if (abstractC2902ai1B != null) {
                                                            c8266uk2.c(abstractC2902ai1B);
                                                            abstractC2902ai1B = null;
                                                        }
                                                        c8266uk2.c(abstractC2902ai3);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        abstractC2902ai1B = S03.b(c8266uk2);
                                    }
                                    break;
                                }
                                abstractC2902ai1B = abstractC2902ai1B.T;
                            }
                        }
                    }
                    return null;
                }
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        return null;
                    }
                    throw new C6288nN();
                }
            }
            return c0751Hf0;
        }

        public static final C6298nP1 i(C0751Hf0 c0751Hf0) {
            AbstractC0472En1 abstractC0472En1 = c0751Hf0.V;
            return abstractC0472En1 != null ? Sg3.f(abstractC0472En1).P(abstractC0472En1, false) : C6298nP1.e;
        }

        public static C8795wi3 j(Exception exc) {
            C8795wi3 c8795wi3 = new C8795wi3();
            c8795wi3.k(exc);
            return c8795wi3;
        }

        public static C8795wi3 k(Object obj) {
            C8795wi3 c8795wi3 = new C8795wi3();
            c8795wi3.l(obj);
            return c8795wi3;
        }

        public static final C0751Hf0 l(C0751Hf0 c0751Hf0) {
            int iOrdinal;
            AbstractC2902ai1 abstractC2902ai1 = c0751Hf0.O;
            boolean z = abstractC2902ai1.a0;
            if (!z) {
                return null;
            }
            if (!z) {
                throw new IllegalStateException("visitChildren called on an unattached node".toString());
            }
            C8266uk1 c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
            AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T;
            if (abstractC2902ai2 == null) {
                S03.a(c8266uk1, abstractC2902ai1);
            } else {
                c8266uk1.c(abstractC2902ai2);
            }
            while (c8266uk1.m()) {
                AbstractC2902ai1 abstractC2902ai1B = (AbstractC2902ai1) c8266uk1.o(c8266uk1.Q - 1);
                if ((abstractC2902ai1B.R & 1024) == 0) {
                    S03.a(c8266uk1, abstractC2902ai1B);
                } else {
                    while (abstractC2902ai1B != null) {
                        if ((abstractC2902ai1B.Q & 1024) != 0) {
                            C8266uk1 c8266uk2 = null;
                            while (abstractC2902ai1B != null) {
                                if (abstractC2902ai1B instanceof C0751Hf0) {
                                    C0751Hf0 c0751Hf1 = (C0751Hf0) abstractC2902ai1B;
                                    if (c0751Hf1.O.a0 && ((iOrdinal = c0751Hf1.R0().ordinal()) == 0 || iOrdinal == 1 || iOrdinal == 2)) {
                                        return c0751Hf1;
                                    }
                                } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                    int i = 0;
                                    for (AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.T) {
                                        if ((abstractC2902ai3.Q & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                abstractC2902ai1B = abstractC2902ai3;
                                            } else {
                                                if (c8266uk2 == null) {
                                                    c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                                                }
                                                if (abstractC2902ai1B != null) {
                                                    c8266uk2.c(abstractC2902ai1B);
                                                    abstractC2902ai1B = null;
                                                }
                                                c8266uk2.c(abstractC2902ai3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                abstractC2902ai1B = S03.b(c8266uk2);
                            }
                            break;
                        }
                        abstractC2902ai1B = abstractC2902ai1B.T;
                    }
                }
            }
            return null;
        }

        public static final boolean m(C0751Hf0 c0751Hf0) {
            HI0 hi0;
            AbstractC0472En1 abstractC0472En1;
            HI0 hi1;
            AbstractC0472En1 abstractC0472En2 = c0751Hf0.V;
            return (abstractC0472En2 == null || (hi0 = abstractC0472En2.Z) == null || !hi0.F() || (abstractC0472En1 = c0751Hf0.V) == null || (hi1 = abstractC0472En1.Z) == null || !hi1.E()) ? false : true;
        }

        public static void n(Context context, String str, Throwable th) {
            Throwable cause;
            int i = 0;
            Throwable th2 = th;
            while (true) {
                int i2 = i + 1;
                if (i >= 12 || (cause = th2.getCause()) == null || cause == th2) {
                    break;
                }
                th2 = cause;
                i = i2;
            }
            C4561gv1 c4561gv1G = C4561gv1.g.g(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String simpleName = th2.getClass().getSimpleName();
            Boolean bool = Boolean.FALSE;
            C5911ly1 c5911ly1 = new C5911ly1("exc_class", th2.getClass().getName());
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            C5911ly1 c5911ly2 = new C5911ly1("message", message);
            C5911ly1 c5911ly3 = new C5911ly1("thread", str);
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            try {
                th.printStackTrace(printWriter);
                AbstractC8254uh3.a(printWriter, null);
                String string = stringWriter.toString();
                if (string.length() > 16000) {
                    string = AbstractC5868ln2.p0(16000, string).concat("\n…truncated");
                }
                C3223bv1 c3223bv1 = new C3223bv1(jCurrentTimeMillis, "crash", simpleName, bool, PU0.g(c5911ly1, c5911ly2, c5911ly3, new C5911ly1("stack", string)), 16);
                c4561gv1G.x(c4561gv1G.v(4000) + Y83.h(c3223bv1) + "\n");
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC8254uh3.a(printWriter, th3);
                    throw th4;
                }
            }
        }

        public static final C5 o(C7639sQ c7639sQ) {
            c7639sQ.b0(1154688695);
            String str = (String) AbstractC6552oM.S((List) I2.f(MayaForegroundService.W6, c7639sQ).getValue());
            C5 c5A = str != null ? D5.a(str) : null;
            c7639sQ.b0(1720494887);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = T03.h(null, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            c7639sQ.b0(1720497357);
            boolean zG = c7639sQ.g(c5A);
            Object objQ2 = c7639sQ.Q();
            if (zG || objQ2 == obj) {
                objQ2 = new C8622w5(c5A, interfaceC6123mk1, null);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, c5A);
            C5 c5 = (C5) interfaceC6123mk1.getValue();
            c7639sQ.r(false);
            return c5;
        }

        public static Object p(C8795wi3 c8795wi3) throws ExecutionException {
            if (c8795wi3.i()) {
                return c8795wi3.g();
            }
            if (c8795wi3.d) {
                throw new CancellationException("Task is already canceled");
            }
            throw new ExecutionException(c8795wi3.f());
        }
    }
