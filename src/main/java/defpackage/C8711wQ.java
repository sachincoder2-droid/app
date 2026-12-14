package defpackage;

import android.content.Context;
import android.hardware.display.VirtualDisplay;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: wQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8711wQ {
    public static volatile int j;
    public static volatile int k;
    public static volatile boolean l;
    public static volatile byte[] m;
    public static volatile long n;
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public C8711wQ(Context context, C2986b21 c2986b21, C11 c11) {
        this.a = 3;
        this.b = c2986b21;
        this.c = c11;
        this.d = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.i = new NZ1(this);
    }

    public static final void a(C8711wQ c8711wQ, AbstractC2902ai1 abstractC2902ai1, AbstractC0472En1 abstractC0472En1) {
        c8711wQ.getClass();
        for (AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.S; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.S) {
            if (abstractC2902ai2 == AbstractC0056An1.a) {
                HI0 hi0S = ((HI0) c8711wQ.b).s();
                abstractC0472En1.c0 = hi0S != null ? (IA0) hi0S.k0.c : null;
                c8711wQ.d = abstractC0472En1;
                return;
            } else {
                if ((abstractC2902ai2.Q & 2) != 0) {
                    return;
                }
                abstractC2902ai2.P0(abstractC0472En1);
            }
        }
    }

    public static AbstractC2902ai1 b(InterfaceC2631Zh1 interfaceC2631Zh1, AbstractC2902ai1 abstractC2902ai1) {
        AbstractC2902ai1 abstractC2902ai1M;
        if (interfaceC2631Zh1 instanceof AbstractC4776hi1) {
            abstractC2902ai1M = ((AbstractC4776hi1) interfaceC2631Zh1).m();
            abstractC2902ai1M.Q = AbstractC0576Fn1.g(abstractC2902ai1M);
        } else {
            C1617Po c1617Po = new C1617Po();
            c1617Po.Q = AbstractC0576Fn1.e(interfaceC2631Zh1);
            c1617Po.b0 = interfaceC2631Zh1;
            c1617Po.d0 = new HashSet();
            abstractC2902ai1M = c1617Po;
        }
        if (!(!abstractC2902ai1M.a0)) {
            Cf3.d("A ModifierNodeElement cannot return an already attached node from create() ");
            throw null;
        }
        abstractC2902ai1M.W = true;
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T;
        if (abstractC2902ai2 != null) {
            abstractC2902ai2.S = abstractC2902ai1M;
            abstractC2902ai1M.T = abstractC2902ai2;
        }
        abstractC2902ai1.T = abstractC2902ai1M;
        abstractC2902ai1M.S = abstractC2902ai1;
        return abstractC2902ai1M;
    }

    public static AbstractC2902ai1 c(AbstractC2902ai1 abstractC2902ai1) {
        boolean z = abstractC2902ai1.a0;
        if (z) {
            C2431Xj1 c2431Xj1 = AbstractC0576Fn1.a;
            if (!z) {
                Cf3.d("autoInvalidateRemovedNode called on unattached node");
                throw null;
            }
            AbstractC0576Fn1.b(abstractC2902ai1, -1, 2);
            abstractC2902ai1.N0();
            abstractC2902ai1.H0();
        }
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T;
        AbstractC2902ai1 abstractC2902ai3 = abstractC2902ai1.S;
        if (abstractC2902ai2 != null) {
            abstractC2902ai2.S = abstractC2902ai3;
            abstractC2902ai1.T = null;
        }
        if (abstractC2902ai3 != null) {
            abstractC2902ai3.T = abstractC2902ai2;
            abstractC2902ai1.S = null;
        }
        return abstractC2902ai3;
    }

    public static void p(InterfaceC2631Zh1 interfaceC2631Zh1, InterfaceC2631Zh1 interfaceC2631Zh2, AbstractC2902ai1 abstractC2902ai1) {
        if ((interfaceC2631Zh1 instanceof AbstractC4776hi1) && (interfaceC2631Zh2 instanceof AbstractC4776hi1)) {
            C9618zn1 c9618zn1 = AbstractC0056An1.a;
            ((AbstractC4776hi1) interfaceC2631Zh2).n(abstractC2902ai1);
            if (abstractC2902ai1.a0) {
                AbstractC0576Fn1.d(abstractC2902ai1);
                return;
            } else {
                abstractC2902ai1.X = true;
                return;
            }
        }
        if (!(abstractC2902ai1 instanceof C1617Po)) {
            throw new IllegalStateException("Unknown Modifier.Node type".toString());
        }
        C1617Po c1617Po = (C1617Po) abstractC2902ai1;
        if (c1617Po.a0) {
            c1617Po.R0();
        }
        c1617Po.b0 = interfaceC2631Zh2;
        c1617Po.Q = AbstractC0576Fn1.e(interfaceC2631Zh2);
        if (c1617Po.a0) {
            c1617Po.Q0(false);
        }
        if (abstractC2902ai1.a0) {
            AbstractC0576Fn1.d(abstractC2902ai1);
        } else {
            abstractC2902ai1.X = true;
        }
    }

    public void d() {
        Set set = (Set) this.b;
        if (!set.isEmpty()) {
            Trace.beginSection("Compose:abandons");
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    InterfaceC7917tS1 interfaceC7917tS1 = (InterfaceC7917tS1) it.next();
                    it.remove();
                    interfaceC7917tS1.c();
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    public void e() {
        i(Integer.MIN_VALUE);
        ArrayList arrayList = (ArrayList) this.d;
        boolean z = !arrayList.isEmpty();
        Set set = (Set) this.b;
        if (z) {
            Trace.beginSection("Compose:onForgotten");
            try {
                C5319jk1 c5319jk1 = (C5319jk1) this.g;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(size);
                    if (obj instanceof InterfaceC7917tS1) {
                        set.remove(obj);
                        ((InterfaceC7917tS1) obj).d();
                    }
                    if (obj instanceof InterfaceC2820aQ) {
                        if (c5319jk1 == null || !c5319jk1.c(obj)) {
                            ((InterfaceC2820aQ) obj).e();
                        } else {
                            ((InterfaceC2820aQ) obj).d();
                        }
                    }
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.c;
        if (!arrayList2.isEmpty()) {
            Trace.beginSection("Compose:onRemembered");
            try {
                int size2 = arrayList2.size();
                for (int i = 0; i < size2; i++) {
                    InterfaceC7917tS1 interfaceC7917tS1 = (InterfaceC7917tS1) arrayList2.get(i);
                    set.remove(interfaceC7917tS1);
                    interfaceC7917tS1.b();
                }
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
    }

    public boolean f(int i) {
        return (i & ((AbstractC2902ai1) this.f).R) != 0;
    }

    public boolean g() {
        C2020Tk2 c2020Tk2 = (C2020Tk2) this.h;
        return c2020Tk2 != null && c2020Tk2.c();
    }

    public String h() {
        Object nu1;
        try {
            nu1 = ((InterfaceC0035Ai0) this.d).a();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = "";
        }
        return (String) nu1;
    }

    public void i(int i) {
        ArrayList arrayList = (ArrayList) this.f;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            ArrayList arrayListK = null;
            int i3 = 0;
            C1391Nj1 c1391Nj1 = null;
            C1391Nj1 c1391Nj2 = null;
            while (true) {
                C1391Nj1 c1391Nj3 = (C1391Nj1) this.i;
                if (i3 >= c1391Nj3.b) {
                    break;
                }
                if (i <= c1391Nj3.c(i3)) {
                    Object objRemove = arrayList.remove(i3);
                    int iD = c1391Nj3.d(i3);
                    int iD2 = ((C1391Nj1) this.h).d(i3);
                    if (arrayListK == null) {
                        arrayListK = AbstractC6820pM.k(objRemove);
                        c1391Nj2 = new C1391Nj1();
                        c1391Nj2.a(iD);
                        c1391Nj1 = new C1391Nj1();
                        c1391Nj1.a(iD2);
                    } else {
                        arrayListK.add(objRemove);
                        c1391Nj2.a(iD);
                        c1391Nj1.a(iD2);
                    }
                } else {
                    i3++;
                }
            }
            if (arrayListK != null) {
                int size = arrayListK.size() - 1;
                while (i2 < size) {
                    int i4 = i2 + 1;
                    int size2 = arrayListK.size();
                    for (int i5 = i4; i5 < size2; i5++) {
                        int iC = c1391Nj2.c(i2);
                        int iC2 = c1391Nj2.c(i5);
                        if (iC < iC2 || (iC2 == iC && c1391Nj1.c(i2) < c1391Nj1.c(i5))) {
                            Object obj = arrayListK.get(i2);
                            arrayListK.set(i2, arrayListK.get(i5));
                            arrayListK.set(i5, obj);
                            int iC3 = c1391Nj1.c(i2);
                            c1391Nj1.e(i2, c1391Nj1.c(i5));
                            c1391Nj1.e(i5, iC3);
                            int iC4 = c1391Nj2.c(i2);
                            c1391Nj2.e(i2, c1391Nj2.c(i5));
                            c1391Nj2.e(i5, iC4);
                        }
                    }
                    i2 = i4;
                }
                ((ArrayList) this.d).addAll(arrayListK);
            }
        }
    }

    public void j(Object obj, int i, int i2, int i3) {
        i(i);
        if (i3 < 0 || i3 >= i) {
            ((ArrayList) this.d).add(obj);
            return;
        }
        ((ArrayList) this.f).add(obj);
        ((C1391Nj1) this.h).a(i2);
        ((C1391Nj1) this.i).a(i3);
    }

    public void k() {
        for (AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) this.f; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.T) {
            abstractC2902ai1.M0();
            if (abstractC2902ai1.W) {
                AbstractC0576Fn1.a(abstractC2902ai1);
            }
            if (abstractC2902ai1.X) {
                AbstractC0576Fn1.d(abstractC2902ai1);
            }
            abstractC2902ai1.W = false;
            abstractC2902ai1.X = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0019  */
    public Boolean l(String str) {
        Object next;
        ME1 me1;
        Object nu1;
        String str2;
        Boolean bool;
        List listQ = q();
        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.g;
        long jLongValue = ((Number) interfaceC0035Ai0.a()).longValue();
        if (AbstractC8011tn2.o(str)) {
            me1 = null;
        } else {
            Iterator it = listQ.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC8011tn2.n(AbstractC5868ln2.s0(((ME1) next).a).toString(), AbstractC5868ln2.s0(str).toString()));
            me1 = (ME1) next;
            if (me1 != null) {
                long j2 = jLongValue - me1.c;
                if (0 > j2 || j2 >= 259200001) {
                    me1 = null;
                }
            } else {
                me1 = null;
            }
        }
        if (me1 != null) {
            return Boolean.valueOf(me1.b);
        }
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        HashSet hashSet = (HashSet) this.i;
        if (!hashSet.add(lowerCase)) {
            return null;
        }
        try {
            nu1 = ((InterfaceC0035Ai0) this.f).a();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        Y80 y80 = (Y80) nu1;
        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.h;
        if (y80 == null || (bool = y80.a) == null) {
            PU1.g("AGENTIC plan sight probe could not ask (", (y80 == null || (str2 = y80.c) == null) ? "no answer" : AbstractC5868ln2.p0(120, str2), ") - sight unchanged", interfaceC0139Bi0);
            return null;
        }
        boolean zBooleanValue = bool.booleanValue();
        String str3 = y80.b;
        if (str3 == null) {
            str3 = "";
        }
        if (!AbstractC8011tn2.o(str3)) {
            str = str3;
        }
        if (AbstractC8011tn2.o(str)) {
            str = h();
        }
        interfaceC0139Bi0.k("AGENTIC plan sight probe model=" + ((Object) (AbstractC8011tn2.o(str) ? "-" : str)) + " sees=" + zBooleanValue);
        if (!AbstractC8011tn2.o(str)) {
            try {
                InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) this.c;
                ME1 me2 = new ME1(((Number) interfaceC0035Ai0.a()).longValue(), str, zBooleanValue);
                List listSingletonList = Collections.singletonList(me2);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listQ) {
                    if (!AbstractC8011tn2.n(AbstractC5868ln2.s0(((ME1) obj).a).toString(), AbstractC5868ln2.s0(me2.a).toString())) {
                        arrayList.add(obj);
                    }
                }
                List<ME1> listL0 = AbstractC6552oM.l0(AbstractC6552oM.c0(arrayList, listSingletonList), 6);
                JSONArray jSONArray = new JSONArray();
                for (ME1 me3 : listL0) {
                    jSONArray.put(new JSONObject().put("m", me3.a).put("s", me3.b).put("t", me3.c));
                }
                interfaceC0139Bi1.k(jSONArray.toString());
            } catch (Throwable unused) {
            }
            hashSet.add(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT));
            if (!AbstractC8011tn2.o(str) && !str.equals(h())) {
                try {
                    ((InterfaceC0139Bi0) this.e).k(str);
                } catch (Throwable unused2) {
                }
            }
        }
        return bool;
    }

    public void m() {
        l = false;
        m = null;
        n = 0L;
        j = 0;
        k = 0;
        C2020Tk2 c2020Tk2 = (C2020Tk2) this.h;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.h = null;
        VirtualDisplay virtualDisplay = (VirtualDisplay) this.f;
        if (virtualDisplay != null) {
            virtualDisplay.release();
        }
        this.f = null;
        ImageReader imageReader = (ImageReader) this.g;
        if (imageReader != null) {
            imageReader.close();
        }
        this.g = null;
        MediaProjection mediaProjection = (MediaProjection) this.e;
        if (mediaProjection != null) {
            try {
                mediaProjection.unregisterCallback((NZ1) this.i);
            } catch (Exception unused) {
            }
            mediaProjection.stop();
        }
        this.e = null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v16 ??, still in use, count: 1, list:
          (r11v16 ?? I:java.lang.Object) from 0x0020: IPUT (r11v16 ?? I:java.lang.Object), (r29v0 'this' ?? I:wQ A[IMMUTABLE_TYPE, THIS]) wQ.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public void n(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v16 ??, still in use, count: 1, list:
          (r11v16 ?? I:java.lang.Object) from 0x0020: IPUT (r11v16 ?? I:java.lang.Object), (r29v0 'this' ?? I:wQ A[IMMUTABLE_TYPE, THIS]) wQ.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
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

    public void o() {
        HI0 hi0;
        DI0 di0;
        InterfaceC1339Mw1 interfaceC1339Mw1;
        AbstractC2902ai1 abstractC2902ai1 = ((C2568Yr2) this.e).S;
        AbstractC0472En1 abstractC0472En1 = (IA0) this.c;
        while (true) {
            hi0 = (HI0) this.b;
            if (abstractC2902ai1 == null) {
                break;
            }
            BI0 bi0C = S03.c(abstractC2902ai1);
            if (bi0C != null) {
                AbstractC0472En1 abstractC0472En2 = abstractC2902ai1.V;
                if (abstractC0472En2 != null) {
                    di0 = (DI0) abstractC0472En2;
                    BI0 bi0 = di0.z0;
                    di0.x1(bi0C);
                    if (bi0 != abstractC2902ai1 && (interfaceC1339Mw1 = di0.s0) != null) {
                        interfaceC1339Mw1.invalidate();
                    }
                } else {
                    di0 = new DI0(hi0, bi0C);
                    abstractC2902ai1.P0(di0);
                }
                abstractC0472En1.c0 = di0;
                di0.b0 = abstractC0472En1;
                abstractC0472En1 = di0;
            } else {
                abstractC2902ai1.P0(abstractC0472En1);
            }
            abstractC2902ai1 = abstractC2902ai1.S;
        }
        HI0 hi0S = hi0.s();
        abstractC0472En1.c0 = hi0S != null ? (IA0) hi0S.k0.c : null;
        this.d = abstractC0472En1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [Q50] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    public List q() {
        Object nu1;
        try {
            nu1 = ((InterfaceC0035Ai0) this.b).a();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = "";
        }
        String str = (String) nu1;
        ?? arrayList = Q50.O;
        if (str != null && !AbstractC8011tn2.o(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
                arrayList = new ArrayList();
                Iterator it = zb0O.iterator();
                while (((YB0) it).hasNext()) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(((TB0) it).a());
                    ME1 me1 = null;
                    if (jSONObjectOptJSONObject != null) {
                        String strJ = AbstractC0094Ax.j("m", jSONObjectOptJSONObject);
                        if (strJ.length() != 0 && jSONObjectOptJSONObject.has("s")) {
                            me1 = new ME1(jSONObjectOptJSONObject.optLong("t", 0L), strJ, jSONObjectOptJSONObject.optBoolean("s"));
                        }
                    }
                    if (me1 != null) {
                        arrayList.add(me1);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder("[");
                AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) this.f;
                C2568Yr2 c2568Yr2 = (C2568Yr2) this.e;
                if (abstractC2902ai1 == c2568Yr2) {
                    sb.append("]");
                } else {
                    while (abstractC2902ai1 != null && abstractC2902ai1 != c2568Yr2) {
                        sb.append(String.valueOf(abstractC2902ai1));
                        if (abstractC2902ai1.T == c2568Yr2) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            abstractC2902ai1 = abstractC2902ai1.T;
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C8711wQ(HI0 hi0) {
        this.a = 1;
        this.b = hi0;
        IA0 ia0 = new IA0(hi0);
        this.c = ia0;
        this.d = ia0;
        C2568Yr2 c2568Yr2 = ia0.z0;
        this.e = c2568Yr2;
        this.f = c2568Yr2;
    }

    public C8711wQ(long[] jArr, long[] jArr2, boolean[] zArr, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, List list) {
        this.a = 4;
        this.b = jArr;
        this.c = jArr2;
        this.d = zArr;
        this.e = arrayList;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = arrayList4;
        this.i = list;
    }

    public C8711wQ(Z91 z91, C2862aa1 c2862aa1, Z91 z92, C2862aa1 c2862aa2, QA0 qa0) {
        this.a = 2;
        C6724p01 c6724p01 = C6724p01.p0;
        C9201yE1 c9201yE1 = C9201yE1.W;
        this.b = z91;
        this.c = c2862aa1;
        this.d = z92;
        this.e = c2862aa2;
        this.f = qa0;
        this.g = c9201yE1;
        this.h = c6724p01;
        this.i = new HashSet();
    }

    public C8711wQ(Set set) {
        this.a = 0;
        this.b = set;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new C1391Nj1();
        this.i = new C1391Nj1();
    }
}
