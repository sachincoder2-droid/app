package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import java.time.Instant;
import java.time.ZoneId;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: yP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9244yP0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9244yP0(C8440vP0 c8440vP0, C1799Rh1 c1799Rh1, StringBuilder sb, C5766lQ1 c5766lQ1, String str, C5230jQ1 c5230jQ1, C5766lQ1 c5766lQ2, C5766lQ1 c5766lQ3, C5230jQ1 c5230jQ2, C5766lQ1 c5766lQ4) {
        super(2);
        this.P = 0;
        this.Q = c8440vP0;
        this.R = c1799Rh1;
        this.S = sb;
        this.T = c5766lQ1;
        this.X = str;
        this.Y = c5230jQ1;
        this.U = c5766lQ2;
        this.V = c5766lQ3;
        this.Z = c5230jQ2;
        this.W = c5766lQ4;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x049a  */
    /* JADX WARN: Code duplicated, block: B:125:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:128:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:130:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:133:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:134:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:137:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:140:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:142:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:145:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:146:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:149:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:151:0x0503  */
    /* JADX WARN: Code duplicated, block: B:153:0x0509  */
    /* JADX WARN: Code duplicated, block: B:154:0x050c  */
    /* JADX WARN: Code duplicated, block: B:157:0x051a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0524  */
    /* JADX WARN: Code duplicated, block: B:161:0x0530  */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        Object nu1;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString;
        JSONObject jSONObjectOptJSONObject3;
        JSONArray jSONArrayOptJSONArray2;
        int length;
        int i;
        JSONObject jSONObjectOptJSONObject4;
        String strOptString2;
        int i2;
        int iOptInt;
        Integer numValueOf;
        String strOptString3;
        String strH;
        C7639sQ c7639sQ;
        C8585vx0 c8585vx0;
        int i3;
        switch (this.P) {
            case 0:
                String str = (String) obj2;
                C8440vP0 c8440vP0 = (C8440vP0) this.Q;
                if (c8440vP0 != null) {
                    c8440vP0.c = true;
                }
                AP0 ap0 = AP0.a;
                try {
                    nu1 = new JSONObject(str);
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                JSONObject jSONObject = (JSONObject) nu1;
                if (jSONObject != null) {
                    JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject5 != null) {
                        C5766lQ1 c5766lQ1 = (C5766lQ1) this.T;
                        String str2 = (String) this.X;
                        C5230jQ1 c5230jQ1 = (C5230jQ1) this.Y;
                        C5766lQ1 c5766lQ2 = (C5766lQ1) this.U;
                        c5766lQ1.O = NK.g(str2, ": ", AbstractC5868ln2.p0(160, jSONObjectOptJSONObject5.optString("message")));
                        c5230jQ1.O = jSONObjectOptJSONObject5.optInt("code", 0);
                        c5766lQ2.O = str;
                    } else {
                        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("promptFeedback");
                        if (jSONObjectOptJSONObject6 == null || (strOptString3 = jSONObjectOptJSONObject6.optString("blockReason")) == null) {
                            jSONObjectOptJSONObject = jSONObject.optJSONObject("usageMetadata");
                            if (jSONObjectOptJSONObject != null) {
                                iOptInt = jSONObjectOptJSONObject.optInt("promptTokenCount", 0);
                                numValueOf = Integer.valueOf(iOptInt);
                                if (iOptInt <= 0) {
                                    numValueOf = null;
                                }
                                if (numValueOf != null) {
                                    ((C5230jQ1) this.Z).O = numValueOf.intValue();
                                }
                            }
                            jSONArrayOptJSONArray = jSONObject.optJSONArray("candidates");
                            if (jSONArrayOptJSONArray != null) {
                                jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0);
                            } else {
                                jSONObjectOptJSONObject2 = null;
                            }
                            if (jSONObjectOptJSONObject2 != null) {
                                strOptString = jSONObjectOptJSONObject2.optString("finishReason");
                                if (!(!AbstractC8011tn2.o(strOptString))) {
                                    strOptString = null;
                                }
                                if (strOptString != null) {
                                    ((C5766lQ1) this.W).O = strOptString;
                                }
                                jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("content");
                                if (jSONObjectOptJSONObject3 != null) {
                                    jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("parts");
                                } else {
                                    jSONArrayOptJSONArray2 = null;
                                }
                                if (jSONArrayOptJSONArray2 != null) {
                                    length = jSONArrayOptJSONArray2.length();
                                    i = 0;
                                    while (i < length) {
                                        jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i);
                                        if (jSONObjectOptJSONObject4 == null) {
                                            i2 = 1;
                                        } else {
                                            strOptString2 = jSONObjectOptJSONObject4.optString("text");
                                            if (strOptString2.length() == 0) {
                                                i2 = 1;
                                            } else {
                                                if (jSONObjectOptJSONObject4.optBoolean("thought", false)) {
                                                    ((C1799Rh1) this.R).getClass();
                                                    C1799Rh1.D(strOptString2);
                                                } else {
                                                    ((StringBuilder) this.S).append(strOptString2);
                                                    ((C1799Rh1) this.R).getClass();
                                                    C1799Rh1.C(strOptString2);
                                                }
                                                i2 = 1;
                                            }
                                        }
                                        i += i2;
                                    }
                                }
                            }
                        } else {
                            if (!(!AbstractC8011tn2.o(strOptString3))) {
                                strOptString3 = null;
                            }
                            if (strOptString3 != null) {
                                ((C5766lQ1) this.V).O = strOptString3;
                            } else {
                                jSONObjectOptJSONObject = jSONObject.optJSONObject("usageMetadata");
                                if (jSONObjectOptJSONObject != null) {
                                    iOptInt = jSONObjectOptJSONObject.optInt("promptTokenCount", 0);
                                    numValueOf = Integer.valueOf(iOptInt);
                                    if (iOptInt <= 0) {
                                        numValueOf = null;
                                    }
                                    if (numValueOf != null) {
                                        ((C5230jQ1) this.Z).O = numValueOf.intValue();
                                    }
                                }
                                jSONArrayOptJSONArray = jSONObject.optJSONArray("candidates");
                                if (jSONArrayOptJSONArray != null) {
                                    jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0);
                                } else {
                                    jSONObjectOptJSONObject2 = null;
                                }
                                if (jSONObjectOptJSONObject2 != null) {
                                    strOptString = jSONObjectOptJSONObject2.optString("finishReason");
                                    if (!(!AbstractC8011tn2.o(strOptString))) {
                                        strOptString = null;
                                    }
                                    if (strOptString != null) {
                                        ((C5766lQ1) this.W).O = strOptString;
                                    }
                                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("content");
                                    if (jSONObjectOptJSONObject3 != null) {
                                        jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("parts");
                                    } else {
                                        jSONArrayOptJSONArray2 = null;
                                    }
                                    if (jSONArrayOptJSONArray2 != null) {
                                        length = jSONArrayOptJSONArray2.length();
                                        i = 0;
                                        while (i < length) {
                                            jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i);
                                            if (jSONObjectOptJSONObject4 == null) {
                                                i2 = 1;
                                            } else {
                                                strOptString2 = jSONObjectOptJSONObject4.optString("text");
                                                if (strOptString2.length() == 0) {
                                                    i2 = 1;
                                                } else {
                                                    if (jSONObjectOptJSONObject4.optBoolean("thought", false)) {
                                                        ((C1799Rh1) this.R).getClass();
                                                        C1799Rh1.D(strOptString2);
                                                    } else {
                                                        ((StringBuilder) this.S).append(strOptString2);
                                                        ((C1799Rh1) this.R).getClass();
                                                        C1799Rh1.C(strOptString2);
                                                    }
                                                    i2 = 1;
                                                }
                                            }
                                            i += i2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1M = a.m(androidx.compose.foundation.a.a(d.c, AbstractC5386k03.e(), null, 6), AbstractC7156qc1.d);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i4 = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1M);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ2, mp, mmA);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ2, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ2, i4, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(AbstractC7183qh3.a(d.d(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), 1.0f), RW1.b(18)), AbstractC5386k03.f().i, AbstractC5416k63.a);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i5 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1B);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ2, mp2, ab1N2);
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ2, i5, mp3);
                    }
                    Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
                    InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) this.R;
                    AbstractC2331Wk1.g((AbstractC9458zB2) interfaceC2232Vl2.getValue(), false, c7639sQ2, 48);
                    c7639sQ2.r(true);
                    float f = AbstractC7156qc1.c;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                    AbstractC6978px0 abstractC6978px0 = (AbstractC6978px0) this.Q;
                    DA2.b(abstractC6978px0.c(), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 4, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ2, 0, 3120, 55290);
                    C6442nx0 c6442nx0 = abstractC6978px0 instanceof C6442nx0 ? (C6442nx0) abstractC6978px0 : null;
                    if (c6442nx0 == null || (c8585vx0 = c6442nx0.a) == null) {
                        strH = null;
                    } else {
                        int i6 = c8585vx0.e;
                        strH = (i6 <= 0 || (i3 = c8585vx0.f) <= 0) ? "" : AbstractC1258Mc0.h(i6, i3, "  ", "x");
                    }
                    if (strH == null) {
                        strH = "";
                    }
                    long jA = abstractC6978px0.a();
                    DA2.b((jA > 0 ? AbstractC2331Wk1.a.format(Instant.ofEpochMilli(jA).atZone(ZoneId.systemDefault())) : "").concat(strH), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ2, 0, 0, 65530);
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.S;
                    Integer num = (Integer) interfaceC6123mk1.getValue();
                    c7639sQ2.b0(-1856460168);
                    if (num == null) {
                        c7639sQ = c7639sQ2;
                    } else {
                        DA2.b(AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.b, c7639sQ2, num.intValue(), c7639sQ2), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                        c7639sQ = c7639sQ2;
                    }
                    c7639sQ.r(false);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                    C7184qi c7184qiG = AbstractC8255ui.g(AbstractC7156qc1.b);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(c7184qiG, C8289uq0.X, c7639sQ, 6);
                    int i7 = c7639sQ.P;
                    AB1 ab1N3 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
                    Ve3.g(c7639sQ, mp, c3118bX1B);
                    Ve3.g(c7639sQ, mp2, ab1N3);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                    C3653dX1 c3653dX1 = C3653dX1.a;
                    C3639dU c3639dU = (C3639dU) ((WU) this.U);
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.V;
                    Context context = (Context) this.W;
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.X;
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.Y;
                    IH.c(new FR(c3639dU, interfaceC6123mk2, context, abstractC6978px0, interfaceC0035Ai0, interfaceC6123mk1, interfaceC6123mk3), c3653dX1.a(true), false, null, null, null, null, null, null, YO.d, c7639sQ, 805306368, 508);
                    IH.g(new C1509On(c3639dU, interfaceC6123mk2, context, abstractC6978px0, interfaceC0035Ai0, interfaceC6123mk3, (InterfaceC6123mk1) interfaceC2232Vl2, interfaceC6123mk1, (Context) this.Z), c3653dX1.a(true), false, null, null, null, null, null, null, YO.e, c7639sQ, 805306368, 508);
                    IH.g((InterfaceC0035Ai0) this.T, c3653dX1.a(true), false, null, null, null, null, null, null, YO.f, c7639sQ, 805306368, 508);
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C8322uy1 c8322uy1 = (C8322uy1) this.Z;
                    C3639dU c3639dU2 = (C3639dU) ((WU) this.Q);
                    InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) this.R;
                    C2133Un c2133Un = new C2133Un(c3639dU2, interfaceC6123mk4, (Context) this.S, (C7955tb2) this.T, (C3671db2) this.U, (C1980Ta2) this.V, (InterfaceC0035Ai0) this.W, (InterfaceC6123mk1) this.X, (InterfaceC6123mk1) this.Y, c8322uy1);
                    boolean z2 = !((Boolean) interfaceC6123mk4.getValue()).booleanValue();
                    C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                    C4506gi.a.a();
                    IH.c(c2133Un, null, z2, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ3, 14), null, null, null, null, ZF2.m(306100742, c7639sQ3, new C3698dh((InterfaceC6123mk1) this.R, 20)), c7639sQ3, 805306368, 490);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9244yP0(Object obj, InterfaceC6123mk1 interfaceC6123mk1, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, InterfaceC6123mk1 interfaceC6123mk2, Object obj8, int i) {
        super(2);
        this.P = i;
        this.Q = obj;
        this.R = interfaceC6123mk1;
        this.S = obj2;
        this.T = obj3;
        this.U = obj4;
        this.V = obj5;
        this.W = obj6;
        this.X = obj7;
        this.Y = interfaceC6123mk2;
        this.Z = obj8;
    }
}
