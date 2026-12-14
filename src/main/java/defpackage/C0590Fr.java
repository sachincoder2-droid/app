package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import org.json.JSONObject;

/* JADX INFO: renamed from: Fr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0590Fr extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0590Fr(InterfaceC0139Bi0 interfaceC0139Bi0, boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(2);
        this.R = interfaceC0139Bi0;
        this.Q = z;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x023e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0247  */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        long j;
        KA1 ka1;
        KA1 ka1A;
        long j2;
        C2527Yh1 c2527Yh1;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    c7639sQ.b0(-2131453284);
                    InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.R;
                    boolean zG = c7639sQ.g(interfaceC0139Bi0);
                    Object objQ = c7639sQ.Q();
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.S;
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new C0486Er(interfaceC0139Bi0, interfaceC6123mk1, (InterfaceC6123mk1) this.T);
                        c7639sQ.l0(objQ);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ;
                    boolean z = false;
                    c7639sQ.r(false);
                    if (!this.Q && ((String) interfaceC6123mk1.getValue()).length() > 0) {
                        z = true;
                    }
                    AbstractC6905pf3.c(interfaceC0035Ai0, null, z, null, null, null, null, null, null, AbstractC3080bO.a, c7639sQ, 805306368, 506);
                }
                return UG2.a;
            case 1:
                LA1 la1 = (LA1) obj;
                long jLongValue = ((Number) obj2).longValue();
                JSONObject jSONObject = (JSONObject) this.R;
                String strJ = jSONObject.isNull("where") ? "" : AbstractC0094Ax.j("where", jSONObject);
                String strOptString = jSONObject.optString("saved_as");
                String strOptString2 = jSONObject.optString("error");
                KA1 ka1A2 = la1.a((String) this.S);
                KA1 ka2 = null;
                if (ka1A2 == null) {
                    j = jLongValue;
                    ka2 = null;
                } else {
                    KA1 ka3 = ka1A2.b == 1 ? ka1A2 : null;
                    if (ka3 == null) {
                        j = jLongValue;
                        ka2 = null;
                    } else {
                        int i = ka3.h;
                        if (i == 5) {
                            j = jLongValue;
                        } else {
                            EnumC0323Dc0 enumC0323Dc0 = EnumC0323Dc0.i0;
                            boolean z2 = this.Q;
                            EnumC0323Dc0 enumC0323Dc1 = ka3.j;
                            if ((!z2 && i == 9 && enumC0323Dc1 == enumC0323Dc0) || (!z2 && i == 9 && enumC0323Dc1 == EnumC0323Dc0.g0)) {
                                j = jLongValue;
                            } else {
                                if (z2) {
                                    ka1 = ka3;
                                    j = jLongValue;
                                    ka1A = KA1.a(ka1, 0L, null, null, 5, ka3.d, null, "", strOptString, AbstractC5868ln2.p0(500, strJ), null, null, j, false, false, false, false, 5496959);
                                } else {
                                    j = jLongValue;
                                    ka1 = ka3;
                                    ka1A = KA1.a(ka1, 0L, null, null, 9, 0L, enumC0323Dc0, AbstractC5868ln2.p0(300, strOptString2), null, null, null, null, j, false, false, false, false, 5503359);
                                }
                                ka2 = ka1A;
                                la1.a.put(ka1.a, ka2);
                            }
                        }
                    }
                }
                return ka2 == null ? new C5911ly1(null, Boolean.FALSE) : new C5911ly1(C5434kA1.a((C5434kA1) this.T, la1, ka2.a, j), Boolean.TRUE);
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.S;
                    String str = (String) interfaceC6123mk2.getValue();
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ2);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
                    c7639sQ2.b0(135499314);
                    boolean zG2 = c7639sQ2.g(interfaceC6123mk2);
                    Object objQ2 = c7639sQ2.Q();
                    if (zG2 || objQ2 == C6300nQ.a) {
                        objQ2 = new C3819e82(interfaceC6123mk2, 2);
                        c7639sQ2.l0(objQ2);
                    }
                    c7639sQ2.r(false);
                    IH.i(str, (InterfaceC0139Bi0) objQ2, interfaceC3170bi1D, false, false, null, AbstractC8171uP.l, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ2, 1573248, 12582912, 0, 1966008);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 8));
                    c7639sQ2.b0(135511605);
                    String str2 = (String) this.R;
                    String strJ2 = str2 == null ? AbstractC5952m63.j(R.string.toolsui_sites_public_at, new Object[]{(String) this.T, "getmaya.cloud"}, c7639sQ2) : str2;
                    c7639sQ2.r(false);
                    if (str2 != null) {
                        C4506gi.a.a();
                        j2 = C4506gi.c().k;
                    } else {
                        C4506gi.a.a();
                        j2 = C4506gi.c().q;
                    }
                    DA2.b(strJ2, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ2, 0, 0, 65530);
                    c7639sQ2.b0(135520464);
                    if (this.Q) {
                        String strH = AbstractC7896tN0.h(c2527Yh2, 6, c7639sQ2, R.string.toolsui_sites_replaces, c7639sQ2);
                        C4506gi.a.a();
                        c2527Yh1 = c2527Yh2;
                        DA2.b(strH, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ2, 0, 0, 65530);
                    } else {
                        c2527Yh1 = c2527Yh2;
                    }
                    c7639sQ2.r(false);
                    String strH2 = AbstractC7896tN0.h(c2527Yh1, 6, c7639sQ2, R.string.toolsui_sites_checked_note, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strH2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ2, 0, 0, 65530);
                    c7639sQ2.r(true);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0590Fr(InterfaceC6123mk1 interfaceC6123mk1, String str, String str2, boolean z) {
        super(2);
        this.S = interfaceC6123mk1;
        this.R = str;
        this.T = str2;
        this.Q = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0590Fr(JSONObject jSONObject, String str, boolean z, C5434kA1 c5434kA1) {
        super(2);
        this.R = jSONObject;
        this.S = str;
        this.Q = z;
        this.T = c5434kA1;
    }
}
