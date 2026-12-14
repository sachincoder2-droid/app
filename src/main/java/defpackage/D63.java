package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class D63 {
    public static final int[] a = {150, 72, 26};
    public static final int[] b = {80, 40, 14};
    public static final float[] c = {0.18f, 0.42f, 0.85f};
    public static final float[] d = {1.2f, 2.6f, 5.0f};
    public static final float[] e = {0.9f, 1.4f, 2.1f};
    public static final float[] f = {0.42f, 0.62f, 0.85f};
    public static final float[] g = {0.18f, 0.86f, 0.3f, 0.78f};
    public static final float[] h = {0.2f, 0.36f, 0.64f, 0.82f};
    public static final float[] i = {0.34f, 0.3f, 0.36f, 0.28f};
    public static final float[] j = {47.0f, 61.0f, 53.0f, 71.0f};

    public static final void a(S72 s72, C7639sQ c7639sQ, int i2) {
        c7639sQ.d0(-1208912964);
        c7639sQ.b0(2133380707);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        H53 h53 = H53.Y;
        if (objQ == c6536oI) {
            objQ = T03.h(s72.n(), h53);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        Object objI = AbstractC9355yo2.i(2133383048, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(Boolean.valueOf(s72.p()), h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(2133385445, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(s72.o(), h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(2133387762, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(2133389655, c7639sQ, false);
        if (objI4 == c6536oI) {
            objI4 = T03.h(null, h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
        Object objI5 = AbstractC9355yo2.i(2133397146, c7639sQ, false);
        if (objI5 == c6536oI) {
            objI5 = T03.h(null, h53);
            c7639sQ.l0(objI5);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
        Object objI6 = AbstractC9355yo2.i(2133399291, c7639sQ, false);
        if (objI6 == c6536oI) {
            objI6 = T03.h(R50.O, h53);
            c7639sQ.l0(objI6);
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI6;
        Object objI7 = AbstractC9355yo2.i(2133406687, c7639sQ, false);
        if (objI7 == c6536oI) {
            objI7 = T03.h(null, h53);
            c7639sQ.l0(objI7);
        }
        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI7;
        c7639sQ.r(false);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ2).O;
        CG2 cg2H = AbstractC5813lb3.h(c7639sQ);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(2133439861);
        Object objQ3 = c7639sQ.Q();
        if (objQ3 == c6536oI) {
            objQ3 = Boolean.valueOf(AbstractC8646w93.d(context));
            c7639sQ.l0(objQ3);
        }
        boolean zBooleanValue = ((Boolean) objQ3).booleanValue();
        c7639sQ.r(false);
        AbstractC2904ai3.d(AbstractC5952m63.i(R.string.settings_voice_subagents_title, c7639sQ), "subagents.brain", ZF2.m(-1020584930, c7639sQ, new C2656Zn2(zBooleanValue, s72, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk1, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk4, interfaceC6123mk8, (C3639dU) wu, cg2H)), c7639sQ, 432);
        C0265Cn2 c0265Cn2 = (C0265Cn2) interfaceC6123mk8.getValue();
        if (c0265Cn2 != null) {
            c7639sQ.b0(186114663);
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == c6536oI) {
                objQ4 = new C9176y82(interfaceC6123mk8, 28);
                c7639sQ.l0(objQ4);
            }
            c7639sQ.r(false);
            Q93.a((InterfaceC0035Ai0) objQ4, ZF2.m(519500233, c7639sQ, new C3945ed(c0265Cn2, interfaceC6123mk5, interfaceC6123mk1, s72, interfaceC6123mk7, interfaceC6123mk8, 9)), null, ZF2.m(-828633337, c7639sQ, new C2116Ui2(interfaceC6123mk8, 3)), null, AbstractC9511zP.d, ZF2.m(1444133604, c7639sQ, new C9009xX1(c0265Cn2, 12)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3796e4(s72, i2, 12);
        }
    }

    public static final void b(int i2, C7639sQ c7639sQ) {
        c7639sQ.d0(543172821);
        if (i2 == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C8933xE1.c, c7639sQ);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C4506gi.a.a();
            IH.f(d.d(C2527Yh1.b, 1.0f), RW1.b(12), AbstractC6642og3.b(C8427vM.b(0.5f, C4506gi.c().h), c7639sQ), null, null, ZF2.m(-29619895, c7639sQ, new K91(jCurrentTimeMillis, interfaceC6123mk1B, 1)), c7639sQ, 196614, 24);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i2, 16);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v90 ??, still in use, count: 1, list:
          (r0v90 ?? I:java.lang.Object) from 0x0719: INVOKE (r13v16 ?? I:sQ), (r0v90 ?? I:java.lang.Object) VIRTUAL call: sQ.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void c(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v90 ??, still in use, count: 1, list:
          (r0v90 ?? I:java.lang.Object) from 0x0719: INVOKE (r13v16 ?? I:sQ), (r0v90 ?? I:java.lang.Object) VIRTUAL call: sQ.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r70v0 ??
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

    public static final C0265Cn2 d(C0265Cn2 c0265Cn2, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        String string;
        if (c0265Cn2 == null || (string = c0265Cn2.a) == null) {
            string = UUID.randomUUID().toString();
        }
        return new C0265Cn2(string, str, A63.k((String) interfaceC6123mk1.getValue()), A63.j((String) interfaceC6123mk2.getValue()), AbstractC5868ln2.s0((String) interfaceC6123mk3.getValue()).toString(), (String) interfaceC6123mk4.getValue(), c0265Cn2 != null ? c0265Cn2.g : true);
    }

    public static final void e(C0265Cn2 c0265Cn2, int i2, boolean z, boolean z2, boolean z3, C5911ly1 c5911ly1, C0927Ix0 c0927Ix0, C1031Jx0 c1031Jx0, C1031Jx0 c1031Jx1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C6727p1 c6727p1, C7639sQ c7639sQ, int i3, int i4) {
        int i5;
        int i6;
        c7639sQ.d0(1965763543);
        if ((i3 & 14) == 0) {
            i5 = (c7639sQ.g(c0265Cn2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 112) == 0) {
            i5 |= c7639sQ.e(i2) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i5 |= c7639sQ.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i3 & 7168) == 0) {
            i5 |= c7639sQ.h(z2) ? 2048 : 1024;
        }
        if ((57344 & i3) == 0) {
            i5 |= c7639sQ.h(z3) ? 16384 : 8192;
        }
        if ((458752 & i3) == 0) {
            i5 |= c7639sQ.g(c5911ly1) ? 131072 : 65536;
        }
        if ((3670016 & i3) == 0) {
            i5 |= c7639sQ.i(c0927Ix0) ? 1048576 : 524288;
        }
        if ((29360128 & i3) == 0) {
            i5 |= c7639sQ.i(c1031Jx0) ? 8388608 : 4194304;
        }
        if ((234881024 & i3) == 0) {
            i5 |= c7639sQ.i(c1031Jx1) ? 67108864 : 33554432;
        }
        if ((i3 & 1879048192) == 0) {
            i5 |= c7639sQ.i(interfaceC0035Ai0) ? 536870912 : 268435456;
        }
        if ((i4 & 14) == 0) {
            i6 = i4 | (c7639sQ.i(interfaceC0035Ai1) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 112) == 0) {
            i6 |= c7639sQ.i(c6727p1) ? 32 : 16;
        }
        if ((i5 & 1533916891) == 306783378 && (i6 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C4506gi.a.a();
            IH.f(d.d(C2527Yh1.b, 1.0f), RW1.b(12), AbstractC6642og3.b(C8427vM.b(0.5f, C4506gi.c().h), c7639sQ), null, null, ZF2.m(-1416228637, c7639sQ, new C2448Xn2(i2, c0265Cn2, z, c1031Jx0, z2, c1031Jx1, interfaceC0035Ai0, interfaceC0035Ai1, c0927Ix0, c6727p1, z3, c5911ly1)), c7639sQ, 196614, 24);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new Q52(c0265Cn2, i2, z, z2, z3, c5911ly1, c0927Ix0, c1031Jx0, c1031Jx1, interfaceC0035Ai0, interfaceC0035Ai1, c6727p1, i3, i4);
        }
    }

    public static final void f(S72 s72, InterfaceC6123mk1 interfaceC6123mk1, ArrayList arrayList) throws JSONException {
        interfaceC6123mk1.setValue(arrayList);
        SharedPreferences.Editor editorEdit = s72.l().edit();
        Set set = C0265Cn2.h;
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0265Cn2 c0265Cn2 = (C0265Cn2) it.next();
            c0265Cn2.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", c0265Cn2.a);
            jSONObject.put("tag", c0265Cn2.b);
            jSONObject.put("baseUrl", c0265Cn2.c);
            jSONObject.put("apiKey", c0265Cn2.d);
            jSONObject.put("model", c0265Cn2.e);
            jSONObject.put("kind", c0265Cn2.f);
            jSONObject.put("enabled", c0265Cn2.g);
            jSONArray.put(jSONObject);
        }
        editorEdit.putString("subagent_keys_json", jSONArray.toString()).apply();
    }

    public static final void g(String str, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i2) {
        int i3;
        long jB;
        c7639sQ.d0(496056947);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (z) {
                C4506gi.a.a();
                jB = C4506gi.c().p;
            } else {
                C4506gi.a.a();
                jB = C8427vM.b(0.3f, C4506gi.c().q);
            }
            long j2 = jB;
            ZA2 za2N = C6536oI.N();
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(C2527Yh1.b, 6, 0.0f, 2);
            c7639sQ.b0(-102080772);
            boolean z2 = (i4 & 896) == 256;
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = new K4(19, interfaceC0035Ai0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            DA2.b(str, androidx.compose.foundation.a.e(interfaceC3170bi1O, z, null, null, (InterfaceC0035Ai0) objQ, 6), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, i4 & 14, 0, 65528);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new AR(str, z, interfaceC0035Ai0, i2, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0008 A[PHI: r1
  0x0008: PHI (r1v3 float) = (r1v0 float), (r1v1 float) binds: [B:3:0x0006, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    public static int h(float f2, int i2) {
        float f3 = i2 >>> 24;
        float f4 = 0.0f;
        if (f2 < 0.0f) {
            f2 = f4;
        } else {
            f4 = 1.0f;
            if (f2 > 1.0f) {
                f2 = f4;
            }
        }
        return (AbstractC9316yf3.i((int) ((f2 * f3) + 0.5f), 0, 255) << 24) | (i2 & 16777215);
    }

    public static int i(int i2) {
        int i3 = (i2 * (-1640531527)) + 1013904242;
        int i4 = (i3 ^ (i3 >>> 16)) * 2146121005;
        int i5 = (i4 ^ (i4 >>> 15)) * (-2069712789);
        return i5 ^ (i5 >>> 16);
    }

    public static final ArrayList j(Map map, InterfaceC0139Bi0 interfaceC0139Bi0) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            AbstractC9355yo2.m(((Map.Entry) it.next()).getValue());
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (((Boolean) interfaceC0139Bi0.k((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static float k(int i2) {
        return (i2 >>> 8) / 1.6777216E7f;
    }
}
