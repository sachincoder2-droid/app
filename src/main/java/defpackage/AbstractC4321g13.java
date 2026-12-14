package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: renamed from: g13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4321g13 {
    public static final C7926tU2 a = new C7926tU2(0.31006f, 0.31616f);
    public static final C7926tU2 b = new C7926tU2(0.34567f, 0.3585f);
    public static final C7926tU2 c = new C7926tU2(0.32168f, 0.33767f);
    public static final C7926tU2 d = new C7926tU2(0.31271f, 0.32902f);
    public static final float[] e = {0.964212f, 1.0f, 0.825188f};

    public static final void a(VZ vz, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(294589392);
        if ((((i & 14) == 0 ? (c7639sQ.g(vz) ? 4 : 2) | i : i) & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            JX1 jx1B = AbstractC4237fh3.b(c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1B = T03.b(vz.b().e, c7639sQ);
            List list = (List) interfaceC6123mk1B.getValue();
            c7639sQ.c0(467378629);
            boolean zBooleanValue = ((Boolean) c7639sQ.l(AbstractC4099fB0.a)).booleanValue();
            c7639sQ.c0(1157296644);
            boolean zG = c7639sQ.g(list);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            Object obj2 = objQ;
            if (zG || objQ == obj) {
                C2628Zg2 c2628Zg2 = new C2628Zg2();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (zBooleanValue ? true : ((C1192Ll1) obj3).V.d.a(EnumC3344cN0.R)) {
                        arrayList.add(obj3);
                    }
                }
                c2628Zg2.addAll(arrayList);
                c7639sQ.l0(c2628Zg2);
                obj2 = c2628Zg2;
            }
            boolean z = false;
            c7639sQ.r(false);
            C2628Zg2 c2628Zg3 = (C2628Zg2) obj2;
            c7639sQ.r(false);
            c(c2628Zg3, (List) interfaceC6123mk1B.getValue(), c7639sQ, 64);
            InterfaceC6123mk1 interfaceC6123mk1B2 = T03.b(vz.b().f, c7639sQ);
            c7639sQ.c0(-492369756);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                objQ2 = AbstractC3708dj.h(c7639sQ);
            }
            c7639sQ.r(false);
            C2628Zg2 c2628Zg4 = (C2628Zg2) objQ2;
            c7639sQ.c0(875188318);
            ListIterator listIterator = c2628Zg3.listIterator();
            while (true) {
                C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                if (!c2042Tq0.hasNext()) {
                    break;
                }
                C1192Ll1 c1192Ll1 = (C1192Ll1) c2042Tq0.next();
                UZ uz = (UZ) c1192Ll1.P;
                Z93.a(new D1(25, vz, c1192Ll1), uz.X, ZF2.f(1129586364, c7639sQ, new QZ(c1192Ll1, jx1B, c2628Zg4, vz, uz, 0)), c7639sQ, 384, 0);
                jx1B = jx1B;
                z = false;
            }
            c7639sQ.r(z);
            Set set = (Set) interfaceC6123mk1B2.getValue();
            c7639sQ.c0(1618982084);
            boolean zG2 = c7639sQ.g(interfaceC6123mk1B2) | c7639sQ.g(vz) | c7639sQ.g(c2628Zg4);
            Object objQ3 = c7639sQ.Q();
            if (zG2 || objQ3 == obj) {
                objQ3 = new RZ(interfaceC6123mk1B2, vz, c2628Zg4, null);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            A03.f(set, c2628Zg4, (InterfaceC0555Fi0) objQ3, c7639sQ);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V == null) {
            return;
        }
        bo1V.d = new C7550s5(vz, i, 5);
    }

    public static final void b(C5013ic0 c5013ic0, C5911ly1 c5911ly1, InterfaceC0035Ai0 interfaceC0035Ai0, C3443cj2 c3443cj2, C7639sQ c7639sQ, int i) {
        int i2;
        String str;
        String str2;
        c7639sQ.d0(671822517);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c5013ic0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(c5911ly1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(c3443cj2) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(1518676679);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            H53 h53 = H53.Y;
            String str3 = "";
            if (objQ == c6536oI) {
                if (c5013ic0 == null || (str2 = c5013ic0.b) == null) {
                    str2 = c5911ly1 != null ? (String) c5911ly1.O : "";
                }
                objQ = T03.h(str2, h53);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(1518679338, c7639sQ, false);
            if (objI == c6536oI) {
                if (c5013ic0 != null && (str = c5013ic0.c) != null) {
                    str3 = str;
                } else if (c5911ly1 != null) {
                    str3 = (String) c5911ly1.P;
                }
                objI = T03.h(str3, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1518682185, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(1518683976, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(String.valueOf(c5013ic0 != null ? c5013ic0.d : 5), h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(1518686619, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = AbstractC1329Mu.b(c5013ic0 != null ? c5013ic0.e : true, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(1518688793, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = AbstractC1329Mu.b(c5013ic0 != null ? c5013ic0.f : true, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(1518691070, c7639sQ, false);
            if (objI6 == c6536oI) {
                objI6 = AbstractC1329Mu.b(c5013ic0 != null ? c5013ic0.g : true, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI6;
            Object objI7 = AbstractC9355yo2.i(1518693370, c7639sQ, false);
            if (objI7 == c6536oI) {
                objI7 = AbstractC1329Mu.b(c5013ic0 != null ? c5013ic0.h : true, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI7;
            c7639sQ.r(false);
            Q93.a(interfaceC0035Ai0, ZF2.m(517554941, c7639sQ, new VX0(c3443cj2, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk8)), null, ZF2.m(944109439, c7639sQ, new C5933m3(23, interfaceC0035Ai0)), null, ZF2.m(1370663937, c7639sQ, new C9009xX1(c5013ic0, 9)), ZF2.m(-563542462, c7639sQ, new VX0(interfaceC6123mk3, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk8, interfaceC6123mk6, interfaceC6123mk7)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i2 >> 6) & 14) | 1772592, 0, 16276);
            if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                c7639sQ.b0(1518843421);
                Object objQ2 = c7639sQ.Q();
                if (objQ2 == c6536oI) {
                    objQ2 = new C9176y82(interfaceC6123mk3, 20);
                    c7639sQ.l0(objQ2);
                }
                InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) objQ2;
                Object objI8 = AbstractC9355yo2.i(1518845169, c7639sQ, false);
                if (objI8 == c6536oI) {
                    objI8 = new C6201n3(interfaceC6123mk1, interfaceC6123mk2, 19);
                    c7639sQ.l0(objI8);
                }
                c7639sQ.r(false);
                AbstractC6384ni3.a(interfaceC0035Ai1, (InterfaceC0139Bi0) objI8, false, c7639sQ, 54, 4);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8((Object) c5013ic0, (Object) c5911ly1, interfaceC0035Ai0, (InterfaceC0347Di0) c3443cj2, i, 19);
        }
    }

    public static final void c(C2628Zg2 c2628Zg2, List list, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1537894851);
        boolean zBooleanValue = ((Boolean) c7639sQ.l(AbstractC4099fB0.a)).booleanValue();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1192Ll1 c1192Ll1 = (C1192Ll1) it.next();
            A03.a(c1192Ll1.V, new C1585Pg(c1192Ll1, c2628Zg2, zBooleanValue), c7639sQ);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V == null) {
            return;
        }
        bo1V.d = new C8602w1(c2628Zg2, list, i, 18);
    }

    /* JADX WARN: Failed to calculate best type for var: r30v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r30v0 ??, new type: sQ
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
    /* JADX WARN: Failed to set immutable type for var: r30v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r30v0 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r30v0 sQ, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    public static final void d(S72 s72, C7639sQ c7639sQ, int i) {
        InterfaceC6123mk1 interfaceC6123mk1;
        c7639sQ.d0(2019942676);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (objQ == obj) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(232919153);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == obj) {
            objQ2 = C6887pc0.e.F(context);
            c7639sQ.l0(objQ2);
        }
        C6887pc0 c6887pc0 = (C6887pc0) objQ2;
        Object objI = AbstractC9355yo2.i(232921416, c7639sQ, false);
        H53 h53 = H53.Y;
        if (objI == obj) {
            objI = T03.h("91", h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(232924326, c7639sQ, false);
        if (objI2 == obj) {
            objI2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(232926095, c7639sQ, false);
        if (objI3 == obj) {
            objI3 = AbstractC3708dj.h(c7639sQ);
        }
        C2628Zg2 c2628Zg2 = (C2628Zg2) objI3;
        Object objI4 = AbstractC9355yo2.i(232928112, c7639sQ, false);
        if (objI4 == obj) {
            objI4 = T03.h(null, h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI4;
        Object objI5 = AbstractC9355yo2.i(232930246, c7639sQ, false);
        if (objI5 == obj) {
            objI5 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI5);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI5;
        Object objI6 = AbstractC9355yo2.i(232932070, c7639sQ, false);
        if (objI6 == obj) {
            objI6 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI6);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI6;
        Object objI7 = AbstractC9355yo2.i(232936636, c7639sQ, false);
        if (objI7 == obj) {
            objI7 = T03.h(null, h53);
            c7639sQ.l0(objI7);
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI7;
        Object objI8 = AbstractC9355yo2.i(232942254, c7639sQ, false);
        if (objI8 == obj) {
            objI8 = T03.h(null, h53);
            c7639sQ.l0(objI8);
        }
        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI8;
        Object objI9 = AbstractC9355yo2.i(232944230, c7639sQ, false);
        if (objI9 == obj) {
            objI9 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI9);
        }
        c7639sQ.r(false);
        C3639dU c3639dU = (C3639dU) wu;
        A03.e(c7639sQ, new C2012Ti2(s72, interfaceC6123mk2, c3639dU, c2628Zg2, c6887pc0, null), UG2.a);
        AbstractC2904ai3.d(AbstractC5952m63.i(R.string.settings_safety_sos_country_code, c7639sQ), "sos.country_code", ZF2.m(-2081388426, c7639sQ, new Z6(interfaceC6123mk3, interfaceC6123mk2, c3639dU, s72, 17)), c7639sQ, 432);
        AbstractC2904ai3.d(PU1.d(C2527Yh1.b, 16, c7639sQ, R.string.settings_safety_sos_contacts_title, c7639sQ), "sos.contacts", ZF2.m(-682080467, c7639sQ, new HV0(c2628Zg2, (InterfaceC6123mk1) objI9, interfaceC6123mk4, interfaceC6123mk5, c3639dU, c6887pc0, interfaceC6123mk8, interfaceC6123mk7, interfaceC6123mk6)), c7639sQ, 432);
        c7639sQ.b0(233114819);
        if (((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
            c7639sQ.b0(233116922);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == obj) {
                objQ3 = new C9176y82(interfaceC6123mk6, 23);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            C2209Vg c2209Vg = new C2209Vg(c3639dU, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk5, context, c6887pc0, interfaceC6123mk8, c2628Zg2);
            interfaceC6123mk1 = interfaceC6123mk7;
            AbstractC6384ni3.a((InterfaceC0035Ai0) objQ3, c2209Vg, true, c7639sQ, 390, 0);
        } else {
            interfaceC6123mk1 = interfaceC6123mk7;
        }
        c7639sQ.r(r5);
        if (((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
            C5013ic0 c5013ic0 = (C5013ic0) interfaceC6123mk4.getValue();
            C5911ly1 c5911ly1 = (C5911ly1) interfaceC6123mk1.getValue();
            c7639sQ.b0(233156775);
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == obj) {
                objQ4 = new C6643oh(interfaceC6123mk5, interfaceC6123mk1, 17);
                c7639sQ.l0(objQ4);
            }
            c7639sQ.r(false);
            b(c5013ic0, c5911ly1, (InterfaceC0035Ai0) objQ4, new C3443cj2(c3639dU, c6887pc0, interfaceC6123mk5, interfaceC6123mk1, c2628Zg2), c7639sQ, 384);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3796e4(s72, i, 11);
        }
    }

    public static final void e(String str, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        int i3 = 2;
        c7639sQ.d0(459321241);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 256 : 128;
        }
        int i4 = i2;
        if ((i4 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(891378573);
            boolean z2 = ((i4 & 896) == 256) | ((i4 & 112) == 32);
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = new C7056qE(interfaceC0139Bi0, z, i3);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            JN jnM = ZF2.m(363609546, c7639sQ, new C2237Vn(str, 23));
            float f = AbstractC8231ud0.a;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long j = C4506gi.c().k;
            c4506gi.a();
            IH.d(z, (InterfaceC0035Ai0) objQ, jnM, null, false, null, null, null, AbstractC8231ud0.a(0L, 0L, j, C4506gi.c().p, c7639sQ, 3455), null, null, null, c7639sQ, ((i4 >> 3) & 14) | 384, 0, 3832);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BR(str, z, interfaceC0139Bi0, i, 9);
        }
    }

    public static final void f(C5013ic0 c5013ic0, InterfaceC0035Ai0 interfaceC0035Ai0, C1591Ph1 c1591Ph1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1767603644);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c5013ic0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c1591Ph1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            C1309Mp c1309Mp = C8289uq0.Y;
            Ki3 ki3 = AbstractC8255ui.a;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            int i4 = i2;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
            int i6 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
            Ve3.g(c7639sQ, mp, c3118bX1B2);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            String str = c5013ic0.b;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
            c7639sQ.b0(1893911918);
            if (c5013ic0.e) {
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 6));
                DA2.b("🆘", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 6, 0, 65534);
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            String strI = AbstractC5952m63.i(R.string.settings_safety_sos_channel_call, c7639sQ);
            String strI2 = AbstractC5952m63.i(R.string.settings_safety_sos_channel_sms, c7639sQ);
            String strI3 = AbstractC5952m63.i(R.string.settings_safety_sos_channel_wa, c7639sQ);
            if (!c5013ic0.h) {
                strI = null;
            }
            if (!c5013ic0.f) {
                strI2 = null;
            }
            if (!c5013ic0.g) {
                strI3 = null;
            }
            String strQ = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{strI, strI2, strI3}), "·", null, null, null, 62);
            String strJ = AbstractC5952m63.j(R.string.settings_safety_sos_priority_short, new Object[]{String.valueOf(c5013ic0.d)}, c7639sQ);
            StringBuilder sb = new StringBuilder();
            AbstractC0707Gu0.p(sb, c5013ic0.c, "  ·  ", strJ, "  ·  ");
            sb.append(strQ);
            String string = sb.toString();
            c4506gi.a();
            DA2.b(string, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            AbstractC6905pf3.c(interfaceC0035Ai0, null, false, null, null, null, null, null, null, AbstractC9243yP.c, c7639sQ, ((i4 >> 3) & 14) | 805306368, 510);
            AbstractC6905pf3.c(c1591Ph1, null, false, null, null, null, null, null, null, AbstractC9243yP.d, c7639sQ, ((i4 >> 6) & 14) | 805306368, 510);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01((Object) c5013ic0, interfaceC0035Ai0, (InterfaceC0347Di0) c1591Ph1, i, 20);
        }
    }

    public static final void g(WU wu, C2628Zg2 c2628Zg2, C6887pc0 c6887pc0) {
        AbstractC5030if3.f(wu, null, 0, new C3978ej2(c2628Zg2, c6887pc0, null), 3);
    }

    public static void h(Context context, String str, String str2, byte[] bArr) {
        if (bArr.length > 15728640) {
            return;
        }
        try {
            AbstractC3946ed0.p(new File(context.getCacheDir(), "memory_last_attach.bin"), bArr);
            C3685de1.e = new C5911ly1(str, str2);
        } catch (Throwable unused) {
        }
    }
}
