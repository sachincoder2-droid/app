package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.R;
import java.util.Iterator;

/* JADX INFO: renamed from: ba0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3129ba0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0835Ia0 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ C8322uy1 S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3129ba0(int i, C0835Ia0 c0835Ia0, boolean z, C8322uy1 c8322uy1, Context context) {
        super(3);
        this.P = i;
        this.Q = c0835Ia0;
        this.R = z;
        this.S = c8322uy1;
        this.T = context;
    }

    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: android.content.SharedPreferences
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: android.content.SharedPreferences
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
    /* JADX WARN: Failed to calculate best type for var: r15v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v1 ??, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v1 ??, new type: sQ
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
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v1 sQ, new type: sQ
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object next;
        NM nm = (NM) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(nm) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(R.string.settings_safety_ffeat_hello_on, c7639sQ);
            int i = this.P;
            C0835Ia0 c0835Ia0 = this.Q;
            boolean z = i >= 0 && c0835Ia0.a.getBoolean("hello_on", false);
            String strI2 = AbstractC5952m63.i(R.string.settings_safety_ffeat_hello_on_sub, c7639sQ);
            C8322uy1 c8322uy1 = this.S;
            AbstractC2904ai3.k(strI, z, new C2861aa0(c0835Ia0, c8322uy1, 1), strI2, null, false, "face_lock.morning_hello", c7639sQ, 1572864, 48);
            AbstractC2904ai3.f(null, c7639sQ, 0);
            AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_safety_ffeat_greet_on, c7639sQ), i >= 0 && c0835Ia0.a.getBoolean("open_greet_on", false), new C2861aa0(c0835Ia0, c8322uy1, 2), AbstractC5952m63.i(R.string.settings_safety_ffeat_greet_on_sub, c7639sQ), null, false, "face_lock.greet", c7639sQ, 1572864, 48);
            c7639sQ.b0(775006858);
            boolean z2 = c0835Ia0.a.getBoolean("hello_on", false);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            SharedPreferences sharedPreferences = c0835Ia0.a;
            if ((z2 || sharedPreferences.getBoolean("open_greet_on", false)) && !this.R) {
                AbstractC2904ai3.a(PU1.d(c2527Yh1, 8, c7639sQ, R.string.settings_safety_ffeat_hello_overlay, c7639sQ), null, EnumC4567gx.P, c7639sQ, 384, 2);
                AbstractC6905pf3.c(new E0(nm, this.T, 19), null, false, null, null, null, null, null, null, AbstractC8703wO.a, c7639sQ, 805306368, 510);
            }
            c7639sQ.r(r12);
            if (sharedPreferences.getBoolean("hello_on", r12)) {
                AbstractC2904ai3.f(null, c7639sQ, r12);
                C7057qE0 c7057qE0 = EnumC7453ri1.Q;
                int i2 = sharedPreferences.getInt("hello_from", 5);
                int i3 = sharedPreferences.getInt("hello_to", 12);
                c7057qE0.getClass();
                Iterator it = EnumC7453ri1.V.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    EnumC7453ri1 enumC7453ri1 = (EnumC7453ri1) next;
                    if (enumC7453ri1.O == i2 && enumC7453ri1.P == i3) {
                        break;
                    }
                }
                EnumC7453ri1 enumC7453ri2 = (EnumC7453ri1) next;
                if (enumC7453ri2 == null) {
                    enumC7453ri2 = EnumC7453ri1.R;
                }
                EnumC7453ri1 enumC7453ri3 = enumC7453ri2;
                MM mmA = KM.a(AbstractC8255ui.g(8), C8289uq0.a0, c7639sQ, 6);
                int i4 = c7639sQ.P;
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
                Ve3.g(c7639sQ, C4962iQ.f, mmA);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                AbstractC2904ai3.e(AbstractC5952m63.i(R.string.settings_safety_ffeat_hello_morning, c7639sQ), AbstractC5952m63.i(R.string.settings_safety_ffeat_hello_morning_sub, c7639sQ), enumC7453ri3 == EnumC7453ri1.R, new X90(c0835Ia0, c8322uy1, 2), null, false, null, null, false, null, "face_lock.morning_hello", c7639sQ, 0, 6, 1008);
                AbstractC2904ai3.e(AbstractC5952m63.i(R.string.settings_safety_ffeat_hello_early, c7639sQ), AbstractC5952m63.i(R.string.settings_safety_ffeat_hello_early_sub, c7639sQ), enumC7453ri3 == EnumC7453ri1.S, new X90(c0835Ia0, c8322uy1, 3), null, false, null, null, false, null, "face_lock.morning_hello", c7639sQ, 0, 6, 1008);
                AbstractC2904ai3.e(AbstractC5952m63.i(R.string.settings_safety_ffeat_hello_any, c7639sQ), AbstractC5952m63.i(R.string.settings_safety_ffeat_hello_any_sub, c7639sQ), enumC7453ri3 == EnumC7453ri1.T, new X90(c0835Ia0, c8322uy1, 4), null, false, null, null, false, null, "face_lock.morning_hello", c7639sQ, 0, 6, 1008);
                c7639sQ.r(true);
                boolean z3 = false;
                AbstractC2904ai3.f(null, c7639sQ, 0);
                String strI3 = AbstractC5952m63.i(R.string.settings_safety_ffeat_hello_talk, c7639sQ);
                if (i >= 0 && sharedPreferences.getBoolean("hello_talk", true)) {
                    z3 = true;
                }
                AbstractC2904ai3.k(strI3, z3, new C2861aa0(c0835Ia0, c8322uy1, 3), AbstractC5952m63.i(R.string.settings_safety_ffeat_hello_talk_sub, c7639sQ), null, false, "face_lock.hello_talk", c7639sQ, 1572864, 48);
            }
        }
        return UG2.a;
    }
}
