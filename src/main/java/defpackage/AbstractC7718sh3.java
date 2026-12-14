package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.VerticalAlignElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: sh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7718sh3 {
    public static C6986pz0 a;

    public static final void a(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-1298040267);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(1781607144);
            Object objQ2 = c7639sQ.Q();
            C4309fz1 c4309fz1 = C4309fz1.a;
            if (objQ2 == c6536oI) {
                objQ2 = Boolean.valueOf(c4309fz1.a(context));
                c7639sQ.l0(objQ2);
            }
            boolean zBooleanValue = ((Boolean) objQ2).booleanValue();
            c7639sQ.r(false);
            c7639sQ.b0(1781609368);
            Object objQ3 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ3 == c6536oI) {
                objQ3 = T03.h(Boolean.valueOf(c4309fz1.k(context)), h53);
                c7639sQ.l0(objQ3);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
            Object objI = AbstractC9355yo2.i(1781612214, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(c4309fz1.o(context), h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1781614866, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(c4309fz1.q(context), h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(1781617340, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(Boolean.valueOf(c4309fz1.j(context)), h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(1781620183, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h("", h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(1781621893, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = T03.h(null, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(1781623938, c7639sQ, false);
            if (objI6 == c6536oI) {
                objI6 = T03.h(null, h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI6;
            Object objI7 = AbstractC9355yo2.i(1781626021, c7639sQ, false);
            if (objI7 == c6536oI) {
                objI7 = T03.h(EnumC4567gx.O, h53);
                c7639sQ.l0(objI7);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI7;
            Object objI8 = AbstractC9355yo2.i(1781628054, c7639sQ, false);
            if (objI8 == c6536oI) {
                objI8 = AbstractC7896tN0.f(0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI8;
            Object objI9 = AbstractC9355yo2.i(1781629690, c7639sQ, false);
            if (objI9 == c6536oI) {
                objI9 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI9);
            }
            InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI9;
            Object objI10 = AbstractC9355yo2.i(1781631543, c7639sQ, false);
            if (objI10 == c6536oI) {
                objI10 = T03.h(null, h53);
                c7639sQ.l0(objI10);
            }
            InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) objI10;
            Object objI11 = AbstractC9355yo2.i(1781634266, c7639sQ, false);
            if (objI11 == c6536oI) {
                objI11 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI11);
            }
            InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) objI11;
            Object objI12 = AbstractC9355yo2.i(1781639196, c7639sQ, false);
            if (objI12 == c6536oI) {
                objI12 = Cf3.b(context);
                c7639sQ.l0(objI12);
            }
            Point point = (Point) objI12;
            c7639sQ.r(false);
            float f = point.y;
            int i2 = point.x;
            if (i2 < 1) {
                i2 = 1;
            }
            float fB = AbstractC9316yf3.b(f / i2, 1.0f);
            c7639sQ.b0(1781645219);
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == c6536oI) {
                objQ4 = c4309fz1.e(context);
                c7639sQ.l0(objQ4);
            }
            C3773dz1 c3773dz1 = (C3773dz1) objQ4;
            Object objI13 = AbstractC9355yo2.i(1781647257, c7639sQ, false);
            if (objI13 == c6536oI) {
                objI13 = T03.h(Float.valueOf((c3773dz1.a() / 2.0f) + c3773dz1.b), h53);
                c7639sQ.l0(objI13);
            }
            InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) objI13;
            Object objI14 = AbstractC9355yo2.i(1781650006, c7639sQ, false);
            if (objI14 == c6536oI) {
                objI14 = T03.h(Float.valueOf(c3773dz1.b()), h53);
                c7639sQ.l0(objI14);
            }
            InterfaceC6123mk1 interfaceC6123mk14 = (InterfaceC6123mk1) objI14;
            Object objI15 = AbstractC9355yo2.i(1781652670, c7639sQ, false);
            if (objI15 == c6536oI) {
                SharedPreferences sharedPreferencesR = c4309fz1.r(context);
                objI15 = AbstractC1329Mu.b(!((sharedPreferencesR == null || sharedPreferencesR.getBoolean("auto_grid", true)) ? false : true), h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk15 = (InterfaceC6123mk1) objI15;
            Object objI16 = AbstractC9355yo2.i(1781655608, c7639sQ, false);
            if (objI16 == c6536oI) {
                SharedPreferences sharedPreferencesR2 = c4309fz1.r(context);
                objI16 = T03.h(Integer.valueOf(AbstractC9316yf3.i(sharedPreferencesR2 != null ? sharedPreferencesR2.getInt("segment_ms", 150) : 150, 80, 400)), h53);
                c7639sQ.l0(objI16);
            }
            InterfaceC6123mk1 interfaceC6123mk16 = (InterfaceC6123mk1) objI16;
            Object objI17 = AbstractC9355yo2.i(1781658426, c7639sQ, false);
            if (objI17 == c6536oI) {
                objI17 = T03.h(c4309fz1.v(context), h53);
                c7639sQ.l0(objI17);
            }
            InterfaceC6123mk1 interfaceC6123mk17 = (InterfaceC6123mk1) objI17;
            c7639sQ.r(false);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-1201430017, c7639sQ, new C4851i02(zBooleanValue, (((List) interfaceC6123mk2.getValue()).isEmpty() ^ true) || ((String) interfaceC6123mk3.getValue()).length() > 0, interfaceC6123mk1, interfaceC6123mk4, context, interfaceC6123mk11, interfaceC6123mk2, interfaceC6123mk6, interfaceC6123mk9, interfaceC6123mk7, interfaceC6123mk8, interfaceC6123mk3, interfaceC6123mk5, interfaceC6123mk10, (C3639dU) wu, interfaceC6123mk12, interfaceC6123mk17, fB, interfaceC6123mk15, interfaceC6123mk13, interfaceC6123mk14, interfaceC6123mk16)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 13);
        }
    }

    public static final void b(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, String str, EnumC4567gx enumC4567gx) {
        interfaceC6123mk1.setValue(str);
        interfaceC6123mk2.setValue(enumC4567gx);
    }

    public static final void d(String str, String str2, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-602146353);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int i3 = i2 << 3;
            AbstractC2904ai3.h(z ? AbstractC3409cc3.c() : AbstractC3409cc3.c(), str, str2, interfaceC0035Ai0, null, 0L, "screenlock.tuning", c7639sQ, (i2 & 7168) | (i3 & 896) | (i3 & 112) | 1572864);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9173y8((Object) str, (Object) str2, z, (Object) interfaceC0035Ai0, i, 10);
        }
    }

    public static final void e(C3773dz1 c3773dz1, float f, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-768084831);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c3773dz1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.d(f) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            float fC = ((GY) c7639sQ.l(CQ.f)).C(3);
            float f2 = 104;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.e, C8289uq0.X, c7639sQ, 6);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.f(d.p(c2527Yh1, f2), f2 * f), RW1.b(16));
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, C4506gi.c().f, AbstractC5416k63.a);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i4 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            InterfaceC3170bi1 interfaceC3170bi1A2 = b.a.a();
            c7639sQ.b0(-704924323);
            boolean zD = ((i2 & 14) == 4) | c7639sQ.d(fC);
            Object objQ = c7639sQ.Q();
            if (zD || objQ == C6300nQ.a) {
                objQ = new C3996eo0(c3773dz1, fC, 1);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC6106mg3.a(interfaceC3170bi1A2, (InterfaceC0139Bi0) objQ, c7639sQ, 0);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.d));
            String strI = AbstractC5952m63.i(R.string.settings_safety_screenlock_grid_preview_note, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strI, new VerticalAlignElement(), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65528);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new ZZ1(c3773dz1, f, interfaceC3170bi1, i);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v8 ??, still in use, count: 1, list:
          (r5v8 ?? I:java.lang.Object) from 0x016c: INVOKE (r28v0 ?? I:sQ), (r5v8 ?? I:java.lang.Object) VIRTUAL call: sQ.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void f(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v8 ??, still in use, count: 1, list:
          (r5v8 ?? I:java.lang.Object) from 0x016c: INVOKE (r28v0 ?? I:sQ), (r5v8 ?? I:java.lang.Object) VIRTUAL call: sQ.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r25v0 ??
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

    public static final void g(C3773dz1 c3773dz1, C2628Zg2 c2628Zg2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, long j) {
        C5911ly1 c5911ly1 = (C5911ly1) interfaceC6123mk1.getValue();
        float fFloatValue = ((Number) c5911ly1.O).floatValue();
        float fFloatValue2 = ((Number) c5911ly1.P).floatValue();
        if (fFloatValue <= 0.0f || fFloatValue2 <= 0.0f) {
            return;
        }
        interfaceC6123mk2.setValue(new C1935Sp1(j));
        float fE = C1935Sp1.e(j);
        float f = C1935Sp1.f(j);
        float f2 = (int) fFloatValue;
        float f3 = (int) fFloatValue2;
        float fMin = (Math.min(c3773dz1.b() * f2, c3773dz1.a() * f3) / 3.0f) * 0.3f;
        Object objValueOf = null;
        float f4 = Float.MAX_VALUE;
        for (int i = 0; i < 9; i++) {
            float fHypot = (float) Math.hypot(fE - (((((((i % 3) * 2) + 1) / 6.0f) * c3773dz1.b()) + c3773dz1.a) * f2), f - (((((((i / 3) * 2) + 1) / 6.0f) * c3773dz1.a()) + c3773dz1.b) * f3));
            if (fHypot <= fMin && fHypot < f4) {
                objValueOf = Integer.valueOf(i);
                f4 = fHypot;
            }
        }
        if (objValueOf == null || c2628Zg2.contains(objValueOf)) {
            return;
        }
        ArrayList arrayListD0 = AbstractC6552oM.d0(objValueOf, c2628Zg2);
        ArrayList arrayList = new ArrayList(9);
        Iterator it = arrayListD0.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue >= 0 && iIntValue < 9 && !arrayList.contains(Integer.valueOf(iIntValue))) {
                Integer num = (Integer) AbstractC6552oM.S(arrayList);
                if (num != null) {
                    int iIntValue2 = (iIntValue / 3) - (num.intValue() / 3);
                    int iIntValue3 = (iIntValue % 3) - (num.intValue() % 3);
                    int iIntValue4 = num.intValue() / 3;
                    int iIntValue5 = num.intValue() % 3;
                    if (Math.abs(iIntValue2) == 2 && Math.abs(iIntValue3) != 1) {
                        iIntValue4 += iIntValue2 > 0 ? 1 : -1;
                    }
                    if (Math.abs(iIntValue3) == 2 && Math.abs(iIntValue2) != 1) {
                        iIntValue5 += iIntValue3 > 0 ? 1 : -1;
                    }
                    int i2 = (iIntValue4 * 3) + iIntValue5;
                    if (i2 != num.intValue() && !arrayList.contains(Integer.valueOf(i2))) {
                        arrayList.add(Integer.valueOf(i2));
                    }
                }
                arrayList.add(Integer.valueOf(iIntValue));
            }
        }
        c2628Zg2.clear();
        c2628Zg2.addAll(arrayList);
    }

    public static final void h(boolean z, boolean z2, boolean z3, C7639sQ c7639sQ, int i) {
        int i2;
        C7866tF2 c7866tF2;
        c7639sQ.d0(768049973);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (!z3) {
                c7639sQ.b0(1606999504);
                C4506gi.a.a();
                c7866tF2 = new C7866tF2(new C8427vM(C4506gi.c().r), AbstractC5952m63.i(R.string.settings_safety_screenlock_status_none_title, c7639sQ), AbstractC5952m63.i(R.string.settings_safety_screenlock_status_none_detail, c7639sQ));
                c7639sQ.r(false);
            } else if (!z) {
                c7639sQ.b0(1607007086);
                C4506gi.a.a();
                c7866tF2 = new C7866tF2(new C8427vM(C4506gi.c().r), AbstractC5952m63.i(R.string.settings_safety_screenlock_status_off_title, c7639sQ), AbstractC5952m63.i(R.string.settings_safety_screenlock_status_off_detail, c7639sQ));
                c7639sQ.r(false);
            } else if (z2) {
                c7639sQ.b0(1607014546);
                C4506gi.a.a();
                c7866tF2 = new C7866tF2(new C8427vM(C4506gi.c().m), AbstractC5952m63.i(R.string.settings_safety_screenlock_status_paused_title, c7639sQ), AbstractC5952m63.i(R.string.settings_safety_screenlock_status_paused_detail, c7639sQ));
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1607022065);
                C4506gi.a.a();
                c7866tF2 = new C7866tF2(new C8427vM(C4506gi.c().n), AbstractC5952m63.i(R.string.settings_safety_screenlock_status_ready_title, c7639sQ), AbstractC5952m63.i(R.string.settings_safety_screenlock_status_ready_detail, c7639sQ));
                c7639sQ.r(false);
            }
            long j = ((C8427vM) c7866tF2.O).a;
            String str = (String) c7866tF2.P;
            String str2 = (String) c7866tF2.Q;
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z4 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z4) {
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(AbstractC7183qh3.a(d.l(c2527Yh1, 40), RW1.b(12)), C8427vM.b(0.12f, j), AbstractC5416k63.a);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i4 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            if (!z4) {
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            AbstractC3760dw0.a((!z || z2) ? AbstractC3707di3.d() : AbstractC6726p03.n(), null, d.l(c2527Yh1, 20), j, c7639sQ, 432, 0);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.c));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i5 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z4) {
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            ZA2 za2N = C6536oI.N();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(str2, androidx.compose.foundation.layout.a.q(c2527Yh1, 0.0f, 2, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 48, 0, 65528);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5117j02(i, z, z2, z3);
        }
    }

    public static final C0117Bc2 i(C7639sQ c7639sQ) {
        c7639sQ.b0(-1700320966);
        C0637Gc2 c0637Gc2 = C0637Gc2.a;
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        long j = C4506gi.c().k;
        c4506gi.a();
        long j2 = C4506gi.c().k;
        c4506gi.a();
        C0117Bc2 c0117Bc2C = C0637Gc2.c(j, j2, 0L, C4506gi.c().j, 0L, c7639sQ, 1012);
        c7639sQ.r(false);
        return c0117Bc2C;
    }

    public static C7092qN j(String str, String str2) {
        C2125Ul c2125Ul = new C2125Ul(str, str2);
        C6824pN c6824pNB = C7092qN.b(C2125Ul.class);
        c6824pNB.e = 1;
        c6824pNB.f = new O2(c2125Ul, 10);
        return c6824pNB.b();
    }

    public static C7092qN k(String str, C5407k5 c5407k5) {
        C6824pN c6824pNB = C7092qN.b(C2125Ul.class);
        c6824pNB.e = 1;
        c6824pNB.a(JY.a(Context.class));
        c6824pNB.f = new C1445Nx(5, str, c5407k5);
        return c6824pNB.b();
    }
}
