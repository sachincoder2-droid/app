package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: renamed from: t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7808t3 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7808t3(InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(2);
        this.P = i;
        this.Q = interfaceC6123mk1;
    }

    private final Object c(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C7184qi c7184qiG = AbstractC8255ui.g(8);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            MM mmA = KM.a(c7184qiG, C8289uq0.a0, c7639sQ, 6);
            int i = c7639sQ.P;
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            String strI = AbstractC5952m63.i(R.string.toolsui_home_label_note, c7639sQ);
            C4506gi.a.a();
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
            String str = (String) interfaceC6123mk1.getValue();
            c7639sQ.b0(-131969067);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = new C4187fX0(interfaceC6123mk1, 3);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            IH.i(str, (InterfaceC0139Bi0) objQ, null, false, false, null, RO.r, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ), c7639sQ, 1572912, 12582912, 0, 1966012);
            c7639sQ.r(true);
        }
        return UG2.a;
    }

    private final Object e(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
            if (((C1980Ta2) interfaceC6123mk1.getValue()) != null) {
                c7639sQ.b0(1367006551);
                Object objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = new C9176y82(interfaceC6123mk1, 6);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                IH.g((InterfaceC0035Ai0) objQ, null, false, null, null, null, null, null, null, AbstractC8171uP.v, c7639sQ, 805306374, 510);
            }
        }
        return UG2.a;
    }

    private final Object f(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1980Ta2 c1980Ta2 = (C1980Ta2) this.Q.getValue();
            String strI = c1980Ta2 != null ? c1980Ta2.a : null;
            c7639sQ.b0(1366779272);
            if (strI == null) {
                strI = AbstractC5952m63.i(R.string.toolsui_sites_entries_btn, c7639sQ);
            }
            c7639sQ.r(false);
            DA2.b(strI, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
        }
        return UG2.a;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        String strI;
        long j;
        int i;
        int i2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    int i3 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                    Ve3.g(c7639sQ, mp, mmA);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    String strI2 = AbstractC5952m63.i(R.string.settings_core_adult_last_check, c7639sQ);
                    ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 14));
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    int i4 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                    boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                    c7639sQ.b0(1468595433);
                    Object objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = new C7540s3(interfaceC6123mk1, 0);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    c4506gi.a();
                    AbstractC7591sE.a(zBooleanValue, (InterfaceC0139Bi0) objQ, null, false, AbstractC2899ah3.b(C4506gi.c().k, c7639sQ), null, c7639sQ, 48);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 6));
                    String strJ = AbstractC5952m63.j(R.string.settings_core_adult_tick, new Object[]{"18"}, c7639sQ);
                    ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strJ, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                }
                return UG2.a;
            case 1:
                this.Q.setValue(new BE2(AbstractC5831lf1.c((C2765aC0) obj, (C2765aC0) obj2)));
                return UG2.a;
            case 2:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    c7639sQ2.b0(-668667647);
                    Object objQ2 = c7639sQ2.Q();
                    if (objQ2 == C6300nQ.a) {
                        objQ2 = new r(this.Q, 19);
                        c7639sQ2.l0(objQ2);
                    }
                    c7639sQ2.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ2, null, false, null, null, null, null, null, null, VN.f, c7639sQ2, 805306374, 510);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C3735dq c3735dq = (C3735dq) this.Q.getValue();
                    c7639sQ3.b0(1932711423);
                    if (c3735dq == null) {
                        strI = null;
                    } else {
                        c7639sQ3.b0(1932711855);
                        strI = c3735dq.b;
                        if (AbstractC8011tn2.o(strI)) {
                            strI = AbstractC5952m63.i(R.string.toolsui_home_maya_device, c7639sQ3);
                        }
                        c7639sQ3.r(false);
                    }
                    c7639sQ3.r(false);
                    c7639sQ3.b0(1932711245);
                    if (strI == null) {
                        strI = AbstractC5952m63.i(R.string.toolsui_home_bt_title, c7639sQ3);
                    }
                    c7639sQ3.r(false);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131066);
                }
                return UG2.a;
            case 4:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    c7639sQ4.b0(-1817241550);
                    Object objQ3 = c7639sQ4.Q();
                    if (objQ3 == C6300nQ.a) {
                        objQ3 = new r(this.Q, 26);
                        c7639sQ4.l0(objQ3);
                    }
                    c7639sQ4.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ3, null, false, null, null, null, null, null, null, AbstractC3347cO.b, c7639sQ4, 805306374, 510);
                }
                return UG2.a;
            case 5:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    c7639sQ5.b0(-1817217772);
                    Object objQ4 = c7639sQ5.Q();
                    if (objQ4 == C6300nQ.a) {
                        objQ4 = new r(this.Q, 28);
                        c7639sQ5.l0(objQ4);
                    }
                    c7639sQ5.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ4, null, false, null, null, null, null, null, null, AbstractC3347cO.e, c7639sQ5, 805306374, 510);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    c7639sQ6.b0(-1524174401);
                    Object objQ5 = c7639sQ6.Q();
                    if (objQ5 == C6300nQ.a) {
                        objQ5 = new MB(this.Q, 13);
                        c7639sQ6.l0(objQ5);
                    }
                    c7639sQ6.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ5, null, false, null, null, null, null, null, null, AbstractC4150fO.c, c7639sQ6, 805306374, 510);
                }
                return UG2.a;
            case 7:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_code_tab_live, c7639sQ7);
                    InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
                    String strJ2 = AbstractC3708dj.j(strI3, ((Boolean) interfaceC6123mk2.getValue()).booleanValue() ? "  ●" : "");
                    ZA2 za2L = C6536oI.L();
                    if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                        C4506gi.a.a();
                        j = C4506gi.c().k;
                    } else {
                        C4506gi.a.a();
                        j = C4506gi.c().p;
                    }
                    DA2.b(strJ2, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2L, c7639sQ7, 0, 0, 65530);
                }
                return UG2.a;
            case 8:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    c7639sQ8.b0(1577124211);
                    Object objQ6 = c7639sQ8.Q();
                    if (objQ6 == C6300nQ.a) {
                        objQ6 = new C7879tJ(this.Q, 2);
                        c7639sQ8.l0(objQ6);
                    }
                    c7639sQ8.r(false);
                    IH.g((InterfaceC0035Ai0) objQ6, null, false, null, null, null, null, null, null, AbstractC5220jO.h, c7639sQ8, 805306374, 510);
                }
                return UG2.a;
            case 9:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    MM mmA2 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ9, 0);
                    int i5 = c7639sQ9.P;
                    AB1 ab1N3 = c7639sQ9.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ9, c2527Yh2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!(c7639sQ9.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ9.f0();
                    if (c7639sQ9.O) {
                        c7639sQ9.m(c4643hD1);
                    } else {
                        c7639sQ9.o0();
                    }
                    Ve3.g(c7639sQ9, C4962iQ.f, mmA2);
                    Ve3.g(c7639sQ9, C4962iQ.e, ab1N3);
                    MP mp5 = C4962iQ.g;
                    if (c7639sQ9.O || !AbstractC2894ag3.b(c7639sQ9.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ9, i5, mp5);
                    }
                    Ve3.g(c7639sQ9, C4962iQ.d, interfaceC3170bi1C3);
                    InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
                    String str = (String) interfaceC6123mk3.getValue();
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ9);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
                    c7639sQ9.b0(1814760652);
                    boolean zG = c7639sQ9.g(interfaceC6123mk3);
                    Object objQ7 = c7639sQ9.Q();
                    if (zG || objQ7 == C6300nQ.a) {
                        objQ7 = new C7540s3(interfaceC6123mk3, 20);
                        c7639sQ9.l0(objQ7);
                    }
                    c7639sQ9.r(false);
                    IH.i(str, (InterfaceC0139Bi0) objQ7, interfaceC3170bi1D, false, false, null, null, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ9, 384, 12582912, 0, 1966072);
                    String strH = AbstractC7896tN0.h(c2527Yh2, 8, c7639sQ9, R.string.toolsui_code_rename_note, c7639sQ9);
                    C4506gi.a.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ9, 0, 0, 65530);
                    c7639sQ9.r(true);
                }
                return UG2.a;
            case 10:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    c7639sQ10.b0(1577153048);
                    Object objQ8 = c7639sQ10.Q();
                    if (objQ8 == C6300nQ.a) {
                        objQ8 = new C7879tJ(this.Q, 4);
                        c7639sQ10.l0(objQ8);
                    }
                    c7639sQ10.r(false);
                    IH.g((InterfaceC0035Ai0) objQ8, null, false, null, null, null, null, null, null, AbstractC5220jO.k, c7639sQ10, 805306374, 510);
                }
                return UG2.a;
            case 11:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    c7639sQ11.b0(-1907053669);
                    Object objQ9 = c7639sQ11.Q();
                    if (objQ9 == C6300nQ.a) {
                        objQ9 = new C7879tJ(this.Q, 9);
                        c7639sQ11.l0(objQ9);
                    }
                    c7639sQ11.r(false);
                    IH.g((InterfaceC0035Ai0) objQ9, null, false, null, null, null, null, null, null, AbstractC7363rO.e, c7639sQ11, 805306374, 510);
                }
                return UG2.a;
            case 12:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    c7639sQ12.b0(-1907021664);
                    Object objQ10 = c7639sQ12.Q();
                    if (objQ10 == C6300nQ.a) {
                        objQ10 = new C7879tJ(this.Q, 11);
                        c7639sQ12.l0(objQ10);
                    }
                    c7639sQ12.r(false);
                    IH.g((InterfaceC0035Ai0) objQ10, null, false, null, null, null, null, null, null, AbstractC7363rO.h, c7639sQ12, 805306374, 510);
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                this.Q.setValue(new BE2(AbstractC5831lf1.c((C2765aC0) obj, (C2765aC0) obj2)));
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ13 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    c7639sQ13.b0(1585582255);
                    Object objQ11 = c7639sQ13.Q();
                    if (objQ11 == C6300nQ.a) {
                        objQ11 = new C7879tJ(this.Q, 15);
                        c7639sQ13.l0(objQ11);
                    }
                    c7639sQ13.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ11, null, false, null, null, null, null, null, null, AbstractC7899tO.c, c7639sQ13, 805306374, 510);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    c7639sQ14.b0(-1114050438);
                    Object objQ12 = c7639sQ14.Q();
                    if (objQ12 == C6300nQ.a) {
                        objQ12 = new C7879tJ(this.Q, 17);
                        c7639sQ14.l0(objQ12);
                    }
                    c7639sQ14.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ12, null, false, null, null, null, null, null, null, AbstractC7899tO.e, c7639sQ14, 805306374, 510);
                }
                return UG2.a;
            case 16:
                C7639sQ c7639sQ15 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    c7639sQ15.b0(-664679013);
                    Object objQ13 = c7639sQ15.Q();
                    if (objQ13 == C6300nQ.a) {
                        objQ13 = new C7879tJ(this.Q, 28);
                        c7639sQ15.l0(objQ13);
                    }
                    c7639sQ15.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ13, null, false, null, null, null, null, null, null, AO.l, c7639sQ15, 805306374, 510);
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ16 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    c7639sQ16.b0(225520571);
                    Object objQ14 = c7639sQ16.Q();
                    if (objQ14 == C6300nQ.a) {
                        objQ14 = new C1151Lb0(this.Q, 1);
                        c7639sQ16.l0(objQ14);
                    }
                    c7639sQ16.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ14, null, false, null, null, null, null, null, null, AO.n, c7639sQ16, 805306374, 510);
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ17 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    c7639sQ17.b0(-664719428);
                    Object objQ15 = c7639sQ17.Q();
                    if (objQ15 == C6300nQ.a) {
                        objQ15 = new C1151Lb0(this.Q, 5);
                        c7639sQ17.l0(objQ15);
                    }
                    c7639sQ17.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ15, null, false, null, null, null, null, null, null, AO.h, c7639sQ17, 805306374, 510);
                }
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ18 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    C7184qi c7184qiG = AbstractC8255ui.g(8);
                    C2527Yh1 c2527Yh3 = C2527Yh1.b;
                    MM mmA3 = KM.a(c7184qiG, C8289uq0.a0, c7639sQ18, 6);
                    int i6 = c7639sQ18.P;
                    AB1 ab1N4 = c7639sQ18.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ18, c2527Yh3);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    if (!(c7639sQ18.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ18.f0();
                    if (c7639sQ18.O) {
                        c7639sQ18.m(c4643hD2);
                    } else {
                        c7639sQ18.o0();
                    }
                    Ve3.g(c7639sQ18, C4962iQ.f, mmA3);
                    Ve3.g(c7639sQ18, C4962iQ.e, ab1N4);
                    MP mp6 = C4962iQ.g;
                    if (c7639sQ18.O || !AbstractC2894ag3.b(c7639sQ18.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ18, i6, mp6);
                    }
                    Ve3.g(c7639sQ18, C4962iQ.d, interfaceC3170bi1C4);
                    InterfaceC6123mk1 interfaceC6123mk4 = this.Q;
                    String str2 = (String) interfaceC6123mk4.getValue();
                    c7639sQ18.b0(-1236196682);
                    Object objQ16 = c7639sQ18.Q();
                    if (objQ16 == C6300nQ.a) {
                        objQ16 = new C1770Ra0(interfaceC6123mk4, 5);
                        c7639sQ18.l0(objQ16);
                    }
                    c7639sQ18.r(false);
                    AbstractC9564zb3.c(str2, (InterfaceC0139Bi0) objQ16, AbstractC5952m63.i(R.string.toolsui_play_my_name, c7639sQ18), d.d(c2527Yh3, 1.0f), null, 0, null, c7639sQ18, 3120, 112);
                    AbstractC9564zb3.d(AbstractC5952m63.i(R.string.toolsui_play_name_rule, c7639sQ18), null, false, c7639sQ18, 0, 6);
                    c7639sQ18.r(true);
                }
                return UG2.a;
            case 20:
                C7639sQ c7639sQ19 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    String str3 = (String) this.Q.getValue();
                    if (AbstractC2894ag3.b(str3, "gemini")) {
                        i = R.string.settings_voice_images_key_gemini_hint;
                    } else {
                        i = AbstractC2894ag3.b(str3, "nvidia") ? R.string.settings_voice_images_key_nvidia_hint : R.string.settings_voice_common_api_key_hint;
                    }
                    DA2.b(AbstractC5952m63.i(i, c7639sQ19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ19, 0, 0, 131070);
                }
                return UG2.a;
            case 21:
                C7639sQ c7639sQ20 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ20.F()) {
                    c7639sQ20.V();
                } else {
                    String str4 = (String) this.Q.getValue();
                    if (AbstractC2894ag3.b(str4, "gemini")) {
                        i2 = R.string.settings_voice_images_model_gemini_hint;
                    } else {
                        i2 = AbstractC2894ag3.b(str4, "nvidia") ? R.string.settings_voice_images_model_nvidia_hint : R.string.settings_voice_images_model_openai_hint;
                    }
                    DA2.b(AbstractC5952m63.i(i2, c7639sQ20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ20, 0, 0, 131070);
                }
                return UG2.a;
            case 22:
                C7639sQ c7639sQ21 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ21.F()) {
                    c7639sQ21.V();
                } else {
                    c7639sQ21.b0(-1315236751);
                    Object objQ17 = c7639sQ21.Q();
                    if (objQ17 == C6300nQ.a) {
                        objQ17 = new YS0(this.Q, 9);
                        c7639sQ21.l0(objQ17);
                    }
                    c7639sQ21.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ17, null, false, null, null, null, null, null, null, OO.e, c7639sQ21, 805306374, 510);
                }
                return UG2.a;
            case 23:
                C7639sQ c7639sQ22 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ22.F()) {
                    c7639sQ22.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk5 = this.Q;
                    String str5 = (String) interfaceC6123mk5.getValue();
                    C1041Jz2 c1041Jz2N2 = AbstractC2904ai3.n(c7639sQ22);
                    c7639sQ22.b0(-1489368061);
                    Object objQ18 = c7639sQ22.Q();
                    if (objQ18 == C6300nQ.a) {
                        objQ18 = new C4187fX0(interfaceC6123mk5, 0);
                        c7639sQ22.l0(objQ18);
                    }
                    c7639sQ22.r(false);
                    IH.i(str5, (InterfaceC0139Bi0) objQ18, null, false, false, null, OO.j, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N2, c7639sQ22, 1572912, 12582912, 0, 1966012);
                }
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return c(obj, obj2);
            case 25:
                C7639sQ c7639sQ23 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ23.F()) {
                    c7639sQ23.V();
                } else {
                    c7639sQ23.b0(-1100146321);
                    Object objQ19 = c7639sQ23.Q();
                    if (objQ19 == C6300nQ.a) {
                        objQ19 = new O91(this.Q, 0);
                        c7639sQ23.l0(objQ19);
                    }
                    c7639sQ23.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ19, null, false, null, null, null, null, null, null, TO.f, c7639sQ23, 805306374, 510);
                }
                return UG2.a;
            case 26:
                C7639sQ c7639sQ24 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ24.F()) {
                    c7639sQ24.V();
                } else {
                    E80.a.a(0, c7639sQ24, null, ((Boolean) this.Q.getValue()).booleanValue());
                }
                return UG2.a;
            case 27:
                return e(obj, obj2);
            case 28:
                return f(obj, obj2);
            default:
                C7639sQ c7639sQ25 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ25.F()) {
                    c7639sQ25.V();
                } else {
                    c7639sQ25.b0(-1997889830);
                    Object objQ20 = c7639sQ25.Q();
                    if (objQ20 == C6300nQ.a) {
                        objQ20 = new C9176y82(this.Q, 9);
                        c7639sQ25.l0(objQ20);
                    }
                    c7639sQ25.r(false);
                    IH.g((InterfaceC0035Ai0) objQ20, null, false, null, null, null, null, null, null, AbstractC8171uP.k, c7639sQ25, 805306374, 510);
                }
                return UG2.a;
        }
    }
}
