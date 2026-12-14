package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.layout.a;
import com.getmaya.android.R;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class S8 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S8(int i, Object obj, Object obj2) {
        super(2);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
    }

    private final Object c(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC8198uV2.a(d.o(c2527Yh1, AbstractC7203qm1.b, 0.0f, AbstractC4864i30.b, 10).k(c2527Yh1), (UU2) this.Q);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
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
            ((InterfaceC0659Gi0) this.R).i(NM.a, c7639sQ, 6);
            c7639sQ.r(true);
        }
        return UG2.a;
    }

    private final Object e(Object obj, Object obj2) {
        long jLongValue = ((Number) obj2).longValue();
        return new C5911ly1(UG2.a, Boolean.valueOf(((LA1) obj).b(jLongValue, (InterfaceC0139Bi0) this.R, (String) this.Q)));
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        long j;
        int i;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strE = AbstractC6756p63.e(R.string.m3c_dialog, c7639sQ);
                    InterfaceC3170bi1 interfaceC3170bi1O = d.o((InterfaceC3170bi1) this.Q, U8.a, 0.0f, U8.b, 10);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    boolean zG = c7639sQ.g(strE);
                    Object objQ = c7639sQ.Q();
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new R8(strE, 0);
                        c7639sQ.l0(objQ);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1K = interfaceC3170bi1O.k(AbstractC5673l42.b(c2527Yh1, false, (InterfaceC0139Bi0) objQ));
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, true);
                    int i2 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K);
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ, i2, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    ((InterfaceC0555Fi0) this.R).j(c7639sQ, 0);
                    c7639sQ.r(true);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(C2527Yh1.b, false, G1.t0);
                    HJ1 hj1 = (HJ1) this.Q;
                    boolean zI = c7639sQ2.i(hj1);
                    Object objQ2 = c7639sQ2.Q();
                    if (zI || objQ2 == C6300nQ.a) {
                        objQ2 = new C2870ac(hj1, 1);
                        c7639sQ2.l0(objQ2);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1A = O93.a(a.e(interfaceC3170bi1B, (InterfaceC0139Bi0) objQ2), hj1.getCanCalculatePosition() ? 1.0f : 0.0f);
                    JN jnM = ZF2.m(606497925, c7639sQ2, new C2289Wa((InterfaceC6123mk1) ((InterfaceC2232Vl2) this.R), 2));
                    C2497Ya c2497Ya = C2497Ya.c;
                    int i3 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1A);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, c2497Ya);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ2, i3, mp2);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
                    AbstractC1258Mc0.l(6, jnM, c7639sQ2, true);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C7184qi c7184qiG = AbstractC8255ui.g(10);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    MM mmA = KM.a(c7184qiG, C8289uq0.a0, c7639sQ3, 6);
                    int i4 = c7639sQ3.P;
                    AB1 ab1N3 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ3, c2527Yh2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD2);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ3, C4962iQ.e, ab1N3);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ3, i4, mp3);
                    }
                    Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C3);
                    C5286jd2 c5286jd2 = (C5286jd2) this.Q;
                    if (c5286jd2.k) {
                        c7639sQ3.b0(1797087936);
                        String strJ = AbstractC5952m63.j(R.string.toolsui_home_share_default_body, new Object[]{"admin"}, c7639sQ3);
                        C4506gi.a.a();
                        DA2.b(strJ, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ3, 0, 0, 65530);
                        c7639sQ3.r(false);
                    } else {
                        c7639sQ3.b0(1797403268);
                        String strJ2 = AbstractC5952m63.j(R.string.toolsui_home_share_body, new Object[]{AbstractC5952m63.i(R.string.toolsui_home_add_with_id, c7639sQ3)}, c7639sQ3);
                        C4506gi c4506gi = C4506gi.a;
                        c4506gi.a();
                        DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65530);
                        String strI = AbstractC5952m63.i(R.string.toolsui_home_box_id, c7639sQ3);
                        c4506gi.a();
                        DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ3, 0, 0, 65530);
                        Jh3.b(null, ZF2.m(785416961, c7639sQ3, new C1525Or(c5286jd2, 1)), c7639sQ3, 48);
                        String strI2 = AbstractC5952m63.i(R.string.toolsui_home_share_pw_note, c7639sQ3);
                        c4506gi.a();
                        DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ3, 0, 0, 65530);
                        AbstractC6905pf3.c(new C1421Nr((Context) this.R, c5286jd2), null, false, null, null, null, null, null, null, AbstractC3080bO.r, c7639sQ3, 805306368, 510);
                        c7639sQ3.r(false);
                    }
                    c7639sQ3.r(true);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    ((InterfaceC0659Gi0) this.Q).i((c) this.R, c7639sQ4, 0);
                }
                return UG2.a;
            case 4:
                InterfaceC4802ho2 interfaceC4802ho2 = (InterfaceC4802ho2) obj;
                long j2 = ((C5772lS) obj2).a;
                return ((InterfaceC2611Zc1) this.Q).f(interfaceC4802ho2, interfaceC4802ho2.f0(UG2.a, new JN(new S8(3, (JN) ((InterfaceC0659Gi0) this.R), new c(j2, interfaceC4802ho2)), true, -1945019079)), j2);
            case 5:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    AbstractC6905pf3.c(new C3213bt((BrowserActivity) this.Q, (InterfaceC6123mk1) this.R, 9), null, false, null, null, null, null, null, null, AbstractC3347cO.d, c7639sQ5, 805306368, 510);
                }
                return UG2.a;
            case 6:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1L = androidx.compose.foundation.layout.a.l(d.a(C2527Yh1.b, AbstractC0186Bu.c, AbstractC0186Bu.d), (InterfaceC1967Sx1) this.Q);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.e, C8289uq0.Y, c7639sQ6, 54);
                    int i5 = c7639sQ6.P;
                    AB1 ab1N4 = c7639sQ6.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ6, interfaceC3170bi1L);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD3 = C4962iQ.b;
                    if (!(c7639sQ6.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ6.f0();
                    if (c7639sQ6.O) {
                        c7639sQ6.m(c4643hD3);
                    } else {
                        c7639sQ6.o0();
                    }
                    Ve3.g(c7639sQ6, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ6, C4962iQ.e, ab1N4);
                    MP mp4 = C4962iQ.g;
                    if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ6, i5, mp4);
                    }
                    Ve3.g(c7639sQ6, C4962iQ.d, interfaceC3170bi1C4);
                    ((InterfaceC0659Gi0) this.R).i(C3653dX1.a, c7639sQ6, 6);
                    c7639sQ6.r(true);
                }
                return UG2.a;
            case 7:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ((InterfaceC6123mk1) this.R).setValue(Boolean.FALSE);
                AbstractC5030if3.f((WU) this.Q, null, 0, new C7048qC((EnumC4366gB) obj, zBooleanValue, null), 3);
                return UG2.a;
            case 8:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    ((InterfaceC0659Gi0) this.Q).i((InterfaceC3385cX1) this.R, c7639sQ7, 0);
                }
                return UG2.a;
            case 9:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    ((UZ) this.Q).Y.i((C1192Ll1) this.R, c7639sQ8, 8);
                }
                return UG2.a;
            case 10:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    C2527Yh1 c2527Yh3 = C2527Yh1.b;
                    MM mmA2 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ9, 0);
                    int i6 = c7639sQ9.P;
                    AB1 ab1N5 = c7639sQ9.n();
                    InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ9, c2527Yh3);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD4 = C4962iQ.b;
                    if (!(c7639sQ9.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ9.f0();
                    if (c7639sQ9.O) {
                        c7639sQ9.m(c4643hD4);
                    } else {
                        c7639sQ9.o0();
                    }
                    Ve3.g(c7639sQ9, C4962iQ.f, mmA2);
                    Ve3.g(c7639sQ9, C4962iQ.e, ab1N5);
                    MP mp5 = C4962iQ.g;
                    if (c7639sQ9.O || !AbstractC2894ag3.b(c7639sQ9.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ9, i6, mp5);
                    }
                    Ve3.g(c7639sQ9, C4962iQ.d, interfaceC3170bi1C5);
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q;
                    String str = (String) interfaceC6123mk1.getValue();
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ9);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh3, 1.0f);
                    c7639sQ9.b0(-2132096748);
                    boolean zG2 = c7639sQ9.g(interfaceC6123mk1);
                    Object objQ3 = c7639sQ9.Q();
                    if (zG2 || objQ3 == C6300nQ.a) {
                        objQ3 = new C7540s3(interfaceC6123mk1, 25);
                        c7639sQ9.l0(objQ3);
                    }
                    c7639sQ9.r(false);
                    IH.i(str, (InterfaceC0139Bi0) objQ3, interfaceC3170bi1D, false, false, null, null, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ9, 384, 12582912, 0, 1966072);
                    AbstractC4857i13.a(c7639sQ9, d.f(c2527Yh3, 8));
                    String strJ3 = AbstractC5952m63.j(R.string.settings_safety_docs_rename_ext_note, new Object[]{AbstractC3946ed0.i((File) this.R)}, c7639sQ9);
                    C4506gi.a.a();
                    DA2.b(strJ3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ9, 0, 0, 65530);
                    c7639sQ9.r(true);
                }
                return UG2.a;
            case 11:
                long j3 = ((C1935Sp1) obj2).a;
                AbstractC4763hf3.a((N7) this.Q, (C9489zJ1) obj);
                InterfaceC8659wD interfaceC8659wD = ((H20) this.R).h0;
                if (interfaceC8659wD != null) {
                    interfaceC8659wD.s(new C5393k20(j3));
                }
                return UG2.a;
            case 12:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) this.R;
                    C6986pz0 c6986pz0Q0 = AbstractC4738ha3.c(interfaceC2232Vl2) ? AbstractC6726p03.q0() : AbstractC6726p03.p0();
                    if (((Boolean) interfaceC2232Vl2.getValue()).booleanValue()) {
                        C4506gi.a.a();
                        j = C4506gi.c().p;
                    } else {
                        C4506gi.a.a();
                        j = C4506gi.c().q;
                    }
                    AbstractC3760dw0.a(c6986pz0Q0, (String) this.Q, null, j, c7639sQ10, 0, 4);
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    Boolean bool = (Boolean) ((PI0) this.Q).f.getValue();
                    boolean zBooleanValue2 = bool.booleanValue();
                    c7639sQ11.e0(bool);
                    boolean zH = c7639sQ11.h(zBooleanValue2);
                    c7639sQ11.b0(-869707859);
                    if (zBooleanValue2) {
                        ((InterfaceC0555Fi0) this.R).j(c7639sQ11, 0);
                    } else {
                        c7639sQ11.o(zH);
                    }
                    c7639sQ11.r(false);
                    c7639sQ11.w();
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    RJ0 rj0 = (RJ0) this.Q;
                    SJ0 sj0 = (SJ0) rj0.b.a();
                    QJ0 qj0 = (QJ0) this.R;
                    int iB = qj0.c;
                    int iA = sj0.a();
                    Object obj3 = qj0.a;
                    if ((iB >= iA || !sj0.getKey(iB).equals(obj3)) && (iB = sj0.b(obj3)) != -1) {
                        qj0.c = iB;
                    }
                    boolean z = iB != -1;
                    c7639sQ12.e0(Boolean.valueOf(z));
                    boolean zH2 = c7639sQ12.h(z);
                    c7639sQ12.b0(-869707859);
                    if (z) {
                        c7639sQ12.b0(-2120139493);
                        AbstractC5307jh3.w(sj0, rj0.a, iB, qj0.a, c7639sQ12, 0);
                        c7639sQ12.r(false);
                    } else {
                        c7639sQ12.o(zH2);
                    }
                    c7639sQ12.r(false);
                    c7639sQ12.w();
                    boolean zI2 = c7639sQ12.i(qj0);
                    Object objQ4 = c7639sQ12.Q();
                    if (zI2 || objQ4 == C6300nQ.a) {
                        objQ4 = new C2650Zm0(qj0, 14);
                        c7639sQ12.l0(objQ4);
                    }
                    A03.a(obj3, (InterfaceC0139Bi0) objQ4, c7639sQ12);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                return (InterfaceC2877ad1) ((InterfaceC0555Fi0) this.R).j(new UJ0((RJ0) this.Q, (InterfaceC4802ho2) obj), new C5772lS(((C5772lS) obj2).a));
            case 16:
                C7639sQ c7639sQ13 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    JX1 jx1B = AbstractC4237fh3.b(c7639sQ13);
                    BK0 bk0 = (BK0) this.Q;
                    bk0.b.setValue(jx1B);
                    ((InterfaceC0659Gi0) this.R).i(bk0, c7639sQ13, 0);
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    List list = (List) this.Q;
                    AbstractC6905pf3.c(new C1458Oa0(12, (Q2) ((InterfaceC0139Bi0) this.R), list), null, !AbstractC8011tn2.o((CharSequence) ((InterfaceC6123mk1) list.get(0)).getValue()), null, null, null, null, null, null, IO.a, c7639sQ14, 805306368, 506);
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ15 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    C2527Yh1 c2527Yh4 = C2527Yh1.b;
                    MM mmA3 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ15, 0);
                    int i7 = c7639sQ15.P;
                    AB1 ab1N6 = c7639sQ15.n();
                    InterfaceC3170bi1 interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ15, c2527Yh4);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD5 = C4962iQ.b;
                    if (!(c7639sQ15.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ15.f0();
                    if (c7639sQ15.O) {
                        c7639sQ15.m(c4643hD5);
                    } else {
                        c7639sQ15.o0();
                    }
                    Ve3.g(c7639sQ15, C4962iQ.f, mmA3);
                    Ve3.g(c7639sQ15, C4962iQ.e, ab1N6);
                    MP mp6 = C4962iQ.g;
                    if (c7639sQ15.O || !AbstractC2894ag3.b(c7639sQ15.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ15, i7, mp6);
                    }
                    Ve3.g(c7639sQ15, C4962iQ.d, interfaceC3170bi1C6);
                    JK0 jk0 = (JK0) this.Q;
                    DA2.b(jk0.c, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, C6536oI.N(), c7639sQ15, 0, 3120, 55294);
                    String strI3 = AbstractC5952m63.i(FL0.f(jk0.k), c7639sQ15);
                    c7639sQ15.b0(-1772621909);
                    MK0 mk0 = (MK0) this.R;
                    int iC = AbstractC0094Ax.C(mk0.b);
                    if (iC == 0) {
                        i = R.string.toolsui_leads_band_high;
                    } else if (iC == 1) {
                        i = R.string.toolsui_leads_band_medium;
                    } else {
                        if (iC != 2) {
                            throw new C6288nN();
                        }
                        i = R.string.toolsui_leads_band_low;
                    }
                    String str2 = AbstractC5952m63.j(R.string.toolsui_leads_score, new Object[]{AbstractC5952m63.i(i, c7639sQ15), String.valueOf(mk0.a)}, c7639sQ15) + (mk0.c.isEmpty() ? AbstractC1329Mu.h(" - ", AbstractC5952m63.i(R.string.toolsui_leads_no_signal, c7639sQ15)) : ": ".concat(AbstractC6552oM.Q(mk0.c, ", ", null, null, null, 62)));
                    c7639sQ15.r(false);
                    String strG = NK.g(strI3, " · ", str2);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strG, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ15, 0, 0, 65530);
                    c7639sQ15.r(true);
                }
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ16 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    NK0 nk0 = (NK0) this.Q;
                    String strI4 = AbstractC5952m63.i(FL0.f(nk0), c7639sQ16);
                    List list2 = (List) this.R;
                    int i8 = 0;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            if (((JK0) it.next()).k == nk0 && (i8 = i8 + 1) < 0) {
                                AbstractC6820pM.p();
                                throw null;
                            }
                        }
                    }
                    DA2.b(AbstractC6494o8.k(strI4, i8, " "), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ16, 0, 0, 131070);
                }
                return UG2.a;
            case 20:
                AbstractC0762Hi.g(1, (C8322uy1) this.R);
                AbstractC5030if3.f((WU) this.Q, null, 0, new C9260yT0(((Number) obj).intValue(), (ZR0) obj2, null), 3);
                return UG2.a;
            case 21:
                C7639sQ c7639sQ17 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    DA2.a(((C7334rG2) this.Q).j, (InterfaceC0555Fi0) this.R, c7639sQ17, 0);
                }
                return UG2.a;
            case 22:
                C7639sQ c7639sQ18 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    c7639sQ18.b0(595063440);
                    String str3 = (String) this.Q;
                    String strI5 = AbstractC2894ag3.b(str3, "home") ? AbstractC4743hb3.d((EnumC4104fC1) this.R).e : AbstractC5952m63.i(AbstractC8331v01.l(str3), c7639sQ18);
                    c7639sQ18.r(false);
                    ZA2 za2S = C6536oI.S();
                    C4506gi.a.a();
                    DA2.b(strI5, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2S, c7639sQ18, 0, 0, 65530);
                }
                return UG2.a;
            case 23:
                String str4 = (String) obj;
                long jLongValue = ((Number) obj2).longValue();
                long jC0 = ((C3937eb1) this.Q).g0.c0();
                boolean z2 = false;
                if (jLongValue > 0 && jC0 > 0 && jLongValue <= jC0 + 800 && ((H7) this.R).w0(0L, str4, false)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new C2907aj1((String) this.Q, (String) obj, (C0764Hi1) obj2, ((C3816e8) ((C1563Pa1) this.R).P).b("actor"));
            case 25:
                C7639sQ c7639sQ19 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ19.F()) {
                    c7639sQ19.V();
                } else {
                    C1192Ll1 c1192Ll1 = (C1192Ll1) this.Q;
                    ((YP) c1192Ll1.P).X.q((C4749hd) this.R, c1192Ll1, c7639sQ19, 72);
                }
                return UG2.a;
            case 26:
                return c(obj, obj2);
            case 27:
                LA1 la1 = (LA1) obj;
                long jLongValue2 = ((Number) obj2).longValue();
                ConcurrentHashMap.KeySetView keySetView = ((C5434kA1) this.Q).m;
                String str5 = (String) this.R;
                keySetView.remove(str5);
                KA1 ka1 = (KA1) la1.a.get(str5);
                if (ka1 == null) {
                    return new C5911ly1(null, Boolean.FALSE);
                }
                if (AbstractC7055qD2.b(ka1.h) || ka1.t) {
                    return new C5911ly1(new C0312Cz1(ka1, false), Boolean.FALSE);
                }
                la1.b(jLongValue2, C2683Zu1.e0, str5);
                return new C5911ly1(new C0312Cz1((KA1) la1.a.get(str5), true), Boolean.TRUE);
            case 28:
                return e(obj, obj2);
            default:
                return new C5911ly1(C5434kA1.a((C5434kA1) this.Q, (LA1) obj, ((C0843Ic0) this.R).a, ((Number) obj2).longValue()), Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S8(InterfaceC0659Gi0 interfaceC0659Gi0) {
        super(2);
        this.P = 8;
        C3653dX1 c3653dX1 = C3653dX1.a;
        this.Q = interfaceC0659Gi0;
        this.R = c3653dX1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S8(boolean z, UU2 uu2, JN jn) {
        super(2);
        this.P = 26;
        this.Q = uu2;
        this.R = jn;
    }
}
