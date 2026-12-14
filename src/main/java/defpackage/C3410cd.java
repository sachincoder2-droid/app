package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: renamed from: cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3410cd extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3410cd(Object obj, int i) {
        super(3);
        this.P = i;
        this.Q = obj;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strC = ((C5286jd2) this.Q).k ? PU1.c(c7639sQ, -468290810, R.string.toolsui_home_set_pw, c7639sQ, false) : PU1.c(c7639sQ, -468288311, R.string.toolsui_home_change_pw, c7639sQ, false);
            C4506gi.a.a();
            DA2.b(strC, null, C4506gi.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ, 0, 3456, 118778);
        }
        return UG2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        return Boolean.valueOf(((H7) this.Q).w0(jLongValue, (String) obj, zBooleanValue));
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        String str;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(a.e(d.d(c2527Yh1, 1.0f), 1.0f), RW1.b(14));
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, C4506gi.c().i, AbstractC5416k63.a);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(-1614678466);
            Context applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            C8386vB2 c8386vB2 = C8386vB2.a;
            AbstractC6978px0 abstractC6978px0 = (AbstractC6978px0) this.Q;
            AbstractC9458zB2 abstractC9458zB2 = (AbstractC9458zB2) T03.m(c8386vB2, abstractC6978px0.b(), 384, new C2227Vk1(null, abstractC6978px0, applicationContext), c7639sQ, 4486).getValue();
            c7639sQ.r(false);
            AbstractC2331Wk1.g(abstractC9458zB2, true, c7639sQ, 48);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.b));
            String strC = abstractC6978px0.c();
            if (AbstractC8011tn2.o(strC)) {
                strC = " ";
            }
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(strC, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, za2B0, c7639sQ, 0, 3120, 55290);
            long jA = abstractC6978px0.a();
            if (jA <= 0) {
                str = "";
            } else {
                str = AbstractC2331Wk1.a.format(Instant.ofEpochMilli(jA).atZone(ZoneId.systemDefault()));
            }
            ZA2 za2R = C6536oI.R();
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65530);
        }
        return UG2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(1687758366);
            String strI = ((C8282uo1) this.Q).h;
            if (AbstractC8011tn2.o(strI)) {
                strI = AbstractC5952m63.i(R.string.shell_common_open, c7639sQ);
            }
            c7639sQ.r(false);
            ZA2 za2P = C6536oI.P();
            C4506gi.a.a();
            DA2.b(strI, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
        }
        return UG2.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        String strC;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            FW1 fw1 = (FW1) this.Q;
            AbstractC7956tb3.h(AbstractC6622oc3.h(fw1.b, c7639sQ), null, false, true, AbstractC0143Bj0.t, null, c7639sQ, 27648, 38);
            c7639sQ.b0(1870296795);
            for (C8201uW1 c8201uW1 : fw1.c) {
                String str = c8201uW1.b;
                AbstractC7956tb3.h(AbstractC8011tn2.o(str) ? c8201uW1.a : str, null, false, true, null, null, c7639sQ, 3072, 54);
            }
            c7639sQ.r(false);
            int iOrdinal = fw1.h.ordinal();
            if (iOrdinal == 0) {
                strC = PU1.c(c7639sQ, 1870303371, R.string.toolsui_proom_unknown_game, c7639sQ, false);
            } else if (iOrdinal == 1) {
                strC = PU1.c(c7639sQ, 1870306535, R.string.toolsui_play_room_over, c7639sQ, false);
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw AbstractC3708dj.f(1870034552, c7639sQ, false);
                }
                strC = PU1.c(c7639sQ, 1870303371, R.string.toolsui_proom_unknown_game, c7639sQ, false);
            } else {
                strC = PU1.c(c7639sQ, 1870309674, R.string.toolsui_play_room_aborted, c7639sQ, false);
            }
            AbstractC7956tb3.h(strC, null, false, false, null, null, c7639sQ, 0, 62);
        }
        return UG2.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        ((Number) obj3).intValue();
        c7639sQ.b0(-1914520728);
        GY gy = (GY) c7639sQ.l(CQ.f);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = T03.h(new C3568dC0(0L), H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        C7811t32 c7811t32 = (C7811t32) this.Q;
        boolean zI = c7639sQ.i(c7811t32);
        Object objQ2 = c7639sQ.Q();
        if (zI || objQ2 == c6536oI) {
            objQ2 = new C5806la1(27, c7811t32, interfaceC6123mk1);
            c7639sQ.l0(objQ2);
        }
        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ2;
        boolean zG = c7639sQ.g(gy);
        Object objQ3 = c7639sQ.Q();
        if (zG || objQ3 == c6536oI) {
            objQ3 = new C8615w32(gy, interfaceC6123mk1, 1);
            c7639sQ.l0(objQ3);
        }
        C0118Bd c0118Bd = AbstractC6472o32.a;
        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC3172bi3.a(interfaceC3170bi1, new C4064f4(interfaceC0035Ai0, (InterfaceC0139Bi0) objQ3, 19));
        c7639sQ.r(false);
        return interfaceC3170bi1A;
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            DA2.b(AbstractC2894ag3.b(((C6352nc1) this.Q).a, "expired") ? PU1.c(c7639sQ, -171631758, R.string.toolsui_sites_renew, c7639sQ, false) : PU1.c(c7639sQ, -171629520, R.string.toolsui_sites_get, c7639sQ, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
        }
        return UG2.a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            DA2.b(((C3064bK) this.Q).j.length() > 0 ? PU1.c(c7639sQ, -535693552, R.string.toolsui_sites_update, c7639sQ, false) : PU1.c(c7639sQ, -535691023, R.string.toolsui_sites_publish, c7639sQ, false), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
        }
        return UG2.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC7956tb3.q(AbstractC5952m63.i(R.string.toolsui_snakes_play_again, c7639sQ), new C4956iO1((C4499gg2) this.Q, 15), null, AbstractC6726p03.k0(), false, c7639sQ, 0, 20);
        }
        return UG2.a;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            DA2.b(AbstractC5952m63.i(((C0265Cn2) this.Q) != null ? R.string.settings_voice_common_save : R.string.settings_voice_common_add, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
        }
        return UG2.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        ((Number) obj3).intValue();
        c7639sQ.b0(-1541271084);
        C0489Er2 c0489Er2 = (C0489Er2) this.Q;
        float f = c0489Er2.b;
        RF2 rf2 = AbstractC1632Pr2.c;
        InterfaceC2232Vl2 interfaceC2232Vl2A = AbstractC3143bd.a(f, rf2, null, c7639sQ, 0, 12);
        InterfaceC2232Vl2 interfaceC2232Vl2A2 = AbstractC3143bd.a(c0489Er2.a, rf2, null, c7639sQ, 0, 12);
        InterfaceC3170bi1 interfaceC3170bi1S = d.s(d.d((InterfaceC3170bi1) obj, 1.0f), C8289uq0.U);
        boolean zG = c7639sQ.g(interfaceC2232Vl2A2);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            objQ = new C8731wV(interfaceC2232Vl2A2, 6);
            c7639sQ.l0(objQ);
        }
        InterfaceC3170bi1 interfaceC3170bi1P = d.p(a.i(interfaceC3170bi1S, (InterfaceC0139Bi0) objQ), ((K10) interfaceC2232Vl2A.getValue()).O);
        c7639sQ.r(false);
        return interfaceC3170bi1P;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        ((Number) obj3).intValue();
        c7639sQ.b0(1980580247);
        GY gy = (GY) c7639sQ.l(CQ.f);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = T03.h(new C3568dC0(0L), H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        C4901iA2 c4901iA2 = (C4901iA2) this.Q;
        boolean zI = c7639sQ.i(c4901iA2);
        Object objQ2 = c7639sQ.Q();
        if (zI || objQ2 == c6536oI) {
            objQ2 = new C7038q92(9, c4901iA2, interfaceC6123mk1);
            c7639sQ.l0(objQ2);
        }
        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ2;
        boolean zG = c7639sQ.g(gy);
        Object objQ3 = c7639sQ.Q();
        if (zG || objQ3 == c6536oI) {
            objQ3 = new C8615w32(gy, interfaceC6123mk1, 3);
            c7639sQ.l0(objQ3);
        }
        C0118Bd c0118Bd = AbstractC6472o32.a;
        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC3172bi3.a(interfaceC3170bi1, new C4064f4(interfaceC0035Ai0, (InterfaceC0139Bi0) objQ3, 19));
        c7639sQ.r(false);
        return interfaceC3170bi1A;
    }

    /* JADX WARN: Code duplicated, block: B:250:0x093f  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        String strI;
        Integer numValueOf;
        String str;
        String strJ;
        R50 r50 = R50.O;
        int i2 = 12;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        UG2 ug2 = UG2.a;
        Object obj4 = this.Q;
        switch (this.P) {
            case 0:
                AbstractC4380gE1 abstractC4380gE1B = ((InterfaceC2299Wc1) obj2).b(((C5772lS) obj3).a);
                return ((InterfaceC3145bd1) obj).q(abstractC4380gE1B.O, abstractC4380gE1B.P, r50, new C1(i2, abstractC4380gE1B, (GT) obj4));
            case 1:
                return new A1(obj3, (C2053Tt) obj4, (I22) obj, 8);
            case 2:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    W83.b((C5) obj4, c7639sQ, 0);
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    KE ke = (KE) ((AbstractC3702dh3) obj4);
                    String strValueOf = String.valueOf(ke.a);
                    int i3 = ke.b;
                    AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_chess_analysing, new Object[]{strValueOf, String.valueOf(i3)}, c7639sQ2), null, false, true, AbstractC0143Bj0.a0, null, c7639sQ2, 27648, 38);
                    AbstractC7956tb3.k(i3 == 0 ? 0.0f : ke.a / i3, 0, 6, 0L, c7639sQ2, null);
                    AbstractC7956tb3.r(AbstractC5952m63.i(R.string.toolsui_chess_stop, c7639sQ2), C2921an.h0, null, AbstractC6726p03.r0(), AbstractC4532go0.s, false, c7639sQ2, 24624, 36);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                LI li = (LI) obj4;
                boolean zB = AbstractC2894ag3.b(li, KI.a);
                if (zB) {
                    strI = PU1.c(c7639sQ3, -1705642997, R.string.toolsui_chess_right, c7639sQ3, false);
                } else {
                    c7639sQ3.b0(-1705641369);
                    Map map = AbstractC5481kM0.a;
                    JI ji = li instanceof JI ? (JI) li : null;
                    int i4 = ji != null ? ji.a : 0;
                    switch (i4 == 0 ? -1 : AbstractC5213jM0.a[AbstractC0094Ax.C(i4)]) {
                        case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                        case 1:
                            i = R.string.toolsui_chess_wrong_illegal;
                            break;
                        case 0:
                        default:
                            throw new C6288nN();
                        case 2:
                            i = R.string.toolsui_chess_wrong_piece;
                            break;
                        case 3:
                            i = R.string.toolsui_chess_wrong_move;
                            break;
                        case 4:
                            i = R.string.toolsui_chess_wrong_check;
                            break;
                        case 5:
                            i = R.string.toolsui_chess_wrong_mate;
                            break;
                        case 6:
                            i = R.string.toolsui_chess_wrong_stalemate;
                            break;
                        case 7:
                            i = R.string.toolsui_chess_wrong_attacked;
                            break;
                        case 8:
                            i = R.string.toolsui_chess_wrong_square;
                            break;
                        case 9:
                            i = R.string.toolsui_chess_wrong_kind;
                            break;
                    }
                    strI = AbstractC5952m63.i(i, c7639sQ3);
                    c7639sQ3.r(false);
                }
                QW1 qw1B = RW1.b(AbstractC0039Aj0.t1);
                InterfaceC3170bi1 interfaceC3170bi1M = a.m(C4401gJ2.b(AbstractC0039Aj0.u1, zB ? C0247Cj0.A : C0247Cj0.y, androidx.compose.foundation.a.b(AbstractC7183qh3.a(d.d(c2527Yh1, 1.0f), qw1B), C0247Cj0.b, AbstractC5416k63.a), qw1B), 12);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ3, 48);
                int i5 = c7639sQ3.P;
                AB1 ab1N = c7639sQ3.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1M);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD0 = C4962iQ.b;
                if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ3.f0();
                if (c7639sQ3.O) {
                    c7639sQ3.m(c4643hD0);
                } else {
                    c7639sQ3.o0();
                }
                Ve3.g(c7639sQ3, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ3, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i5))) {
                    AbstractC6494o8.n(i5, c7639sQ3, i5, mp);
                }
                Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C);
                AbstractC3760dw0.a(zB ? AbstractC6726p03.n() : AbstractC9058xh3.a(), null, null, zB ? C0247Cj0.A : C0247Cj0.z, c7639sQ3, 48, 4);
                AbstractC4857i13.a(c7639sQ3, d.p(c2527Yh1, 10));
                DA2.b(strI, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ3, 0, 1572864, 65530);
                c7639sQ3.r(true);
                return ug2;
            case 5:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    Bb3.b(AbstractC5952m63.j(R.string.toolsui_chess_level_auto, new Object[]{String.valueOf(((C9471zF) obj4).a)}, c7639sQ4), (ZA2) c7639sQ4.l(DA2.a), ((C8427vM) c7639sQ4.l(RS.a)).a, null, 0, 0L, c7639sQ4, 0, 56);
                }
                return ug2;
            case 6:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    int i6 = 0;
                    for (Object obj5 : MI.a) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        CI ci = (CI) obj5;
                        boolean zContains = ((PE) obj4).p.g.contains(ci.a);
                        c7639sQ5.b0(-306732205);
                        boolean zG = c7639sQ5.g(ci);
                        Object objQ = c7639sQ5.Q();
                        if (zG || objQ == C6300nQ.a) {
                            objQ = new C8864x(ci, 13);
                            c7639sQ5.l0(objQ);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ;
                        c7639sQ5.r(false);
                        Bb3.e(interfaceC0035Ai0, zContains ? C4264fo0.a(AbstractC4532go0.v, C0247Cj0.q, C0247Cj0.s, C0247Cj0.r, null, 120) : AbstractC4532go0.t, d.l(c2527Yh1, AbstractC0039Aj0.A1), false, false, null, null, null, ZF2.m(1450304528, c7639sQ5, new CG(zContains, i6)), c7639sQ5, 100663680, 248);
                        i6 = i7;
                    }
                }
                return ug2;
            case 7:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1M2 = a.m(c2527Yh2, 16);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ6, 0);
                    int i8 = c7639sQ6.P;
                    AB1 ab1N2 = c7639sQ6.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ6, interfaceC3170bi1M2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    boolean z = c7639sQ6.a instanceof InterfaceC5041ii;
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ6.f0();
                    if (c7639sQ6.O) {
                        c7639sQ6.m(c4643hD1);
                    } else {
                        c7639sQ6.o0();
                    }
                    MP mp2 = C4962iQ.f;
                    Ve3.g(c7639sQ6, mp2, mmA);
                    MP mp3 = C4962iQ.e;
                    Ve3.g(c7639sQ6, mp3, ab1N2);
                    MP mp4 = C4962iQ.g;
                    if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i8))) {
                        AbstractC6494o8.n(i8, c7639sQ6, i8, mp4);
                    }
                    MP mp5 = C4962iQ.d;
                    Ve3.g(c7639sQ6, mp5, interfaceC3170bi1C2);
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ6, 48);
                    int i9 = c7639sQ6.P;
                    AB1 ab1N3 = c7639sQ6.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ6, c2527Yh2);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ6.f0();
                    if (c7639sQ6.O) {
                        c7639sQ6.m(c4643hD1);
                    } else {
                        c7639sQ6.o0();
                    }
                    Ve3.g(c7639sQ6, mp2, c3118bX1B2);
                    Ve3.g(c7639sQ6, mp3, ab1N3);
                    if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i9))) {
                        AbstractC6494o8.n(i9, c7639sQ6, i9, mp4);
                    }
                    Ve3.g(c7639sQ6, mp5, interfaceC3170bi1C3);
                    C3004b6 c3004b6 = (C3004b6) obj4;
                    AbstractC3760dw0.a(Ze3.b(), null, d.l(c2527Yh2, 18), Fh3.f(c3004b6.c), c7639sQ6, 432, 0);
                    AbstractC4857i13.a(c7639sQ6, d.l(c2527Yh2, 8));
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(c3004b6.a, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ6, 0, 0, 65530);
                    c7639sQ6.r(true);
                    c7639sQ6.b0(-1923366304);
                    if (!AbstractC8011tn2.o(c3004b6.d)) {
                        AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh2, 6));
                        c4506gi.a();
                        DA2.b(c3004b6.d, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ6, 0, 0, 65530);
                    }
                    c7639sQ6.r(false);
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh2, 4));
                    int i10 = c3004b6.c;
                    int iC = AbstractC0094Ax.C(i10);
                    if (iC == 0) {
                        numValueOf = Integer.valueOf(R.string.toolsui_code_st_planning);
                    } else if (iC == 1) {
                        numValueOf = Integer.valueOf(R.string.toolsui_code_st_running);
                    } else if (iC == 3) {
                        numValueOf = Integer.valueOf(R.string.toolsui_code_st_finished);
                    } else if (iC != 4) {
                        numValueOf = iC != 5 ? null : Integer.valueOf(R.string.toolsui_code_st_cancelled);
                    } else {
                        numValueOf = Integer.valueOf(R.string.toolsui_code_st_failed);
                    }
                    c7639sQ6.b0(-1923353229);
                    String strI2 = numValueOf == null ? null : AbstractC5952m63.i(numValueOf.intValue(), c7639sQ6);
                    c7639sQ6.r(false);
                    if (strI2 == null) {
                        switch (i10) {
                            case 1:
                                strI2 = "PLANNING";
                                break;
                            case 2:
                                strI2 = "RUNNING";
                                break;
                            case 3:
                                strI2 = "WAITING_CONFIRM";
                                break;
                            case 4:
                                strI2 = "DONE";
                                break;
                            case 5:
                                strI2 = "FAILED";
                                break;
                            case 6:
                                strI2 = "CANCELLED";
                                break;
                            default:
                                throw null;
                        }
                    }
                    DA2.b(strI2, null, Fh3.f(i10), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ6, 0, 0, 65530);
                    c7639sQ6.b0(-1923342835);
                    List list = c3004b6.b;
                    if (!list.isEmpty()) {
                        AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh2, 10));
                        for (E5 e5 : AbstractC6552oM.l0(list, 8)) {
                            String strG = AbstractC2868ab2.g(e5.c);
                            int iHashCode = strG.hashCode();
                            if (iHashCode != -2026200673) {
                                if (iHashCode != 2104194) {
                                    if (iHashCode == 2066319421 && strG.equals("FAILED")) {
                                        str = "[!]";
                                    } else {
                                        str = "[ ]";
                                    }
                                } else if (strG.equals("DONE")) {
                                    str = "[x]";
                                } else {
                                    str = "[ ]";
                                }
                            } else if (strG.equals("RUNNING")) {
                                str = "[>]";
                            } else {
                                str = "[ ]";
                            }
                            StringBuilder sbI = AbstractC6079mb1.i(str, "  ");
                            sbI.append(e5.b);
                            String string = sbI.toString();
                            C4506gi.a.a();
                            DA2.b(string, a.q(c2527Yh2, 0.0f, 0.0f, 0.0f, 2, 7), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ6, 48, 0, 65528);
                        }
                    }
                    c7639sQ6.r(false);
                    c7639sQ6.r(true);
                }
                return ug2;
            case 8:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    String str2 = ((C4698hR) obj4).b;
                    ZA2 za2Q = C6536oI.Q();
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    DA2.b(str2, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2Q, c7639sQ7, 0, 0, 65530);
                    String strH = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.a, c7639sQ7, R.string.shell_conn_code_copied, c7639sQ7);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi2.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ7, 0, 0, 65530);
                }
                return ug2;
            case 9:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    C5042ii0 c5042ii0 = (C5042ii0) obj4;
                    String str3 = c5042ii0.a;
                    String str4 = c5042ii0.b;
                    if (AbstractC8011tn2.o(str4)) {
                        str4 = c5042ii0.a;
                    }
                    V93.g(str3, str4, AbstractC5952m63.i(R.string.toolsui_play_request_out, c7639sQ8), C0247Cj0.h, 0L, c7639sQ8, 0);
                }
                return ug2;
            case 10:
                InterfaceC2253Vr interfaceC2253Vr = (InterfaceC2253Vr) obj;
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ9.g(interfaceC2253Vr) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    AbstractC5174jC1.a((EnumC6382ni1) obj4, interfaceC2253Vr.a(), c7639sQ9, 0);
                }
                return ug2;
            case 11:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    DA2.b(AbstractC5952m63.i(((C0615Fx0) obj4) != null ? R.string.settings_voice_common_save : R.string.settings_voice_common_add, c7639sQ10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ10, 0, 0, 131070);
                }
                return ug2;
            case 12:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.toolsui_leads_next_stage, new Object[]{AbstractC5952m63.i(FL0.f((NK0) obj4), c7639sQ11)}, c7639sQ11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ11, 0, 0, 131070);
                }
                return ug2;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    AbstractC7956tb3.g(AbstractC5952m63.i(R.string.toolsui_plobby_kicker, c7639sQ12), null, 0L, c7639sQ12, 0);
                    HP0 hp0 = (HP0) obj4;
                    AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_plobby_count, new Object[]{String.valueOf(hp0.e), String.valueOf(hp0.c)}, c7639sQ12), null, false, true, AbstractC0143Bj0.t, null, c7639sQ12, 27648, 38);
                    if (hp0.f) {
                        strJ = PU1.c(c7639sQ12, 503928361, R.string.toolsui_plobby_host_note, c7639sQ12, false);
                    } else {
                        c7639sQ12.b0(503930533);
                        String str5 = hp0.g;
                        if (AbstractC8011tn2.o(str5)) {
                            str5 = "?";
                        }
                        strJ = AbstractC5952m63.j(R.string.toolsui_plobby_wait_host, new Object[]{str5}, c7639sQ12);
                        c7639sQ12.r(false);
                    }
                    AbstractC7956tb3.h(strJ, null, false, false, null, null, c7639sQ12, 0, 62);
                }
                return ug2;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ13 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    String strJ2 = AbstractC5952m63.j(R.string.toolsui_mkt_delete_named, new Object[]{((C5625ku) obj4).b}, c7639sQ13);
                    ZA2 za2L = C6536oI.L();
                    C4506gi.a.a();
                    DA2.b(strJ2, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2L, c7639sQ13, 0, 0, 65530);
                }
                return ug2;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ14 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ14, 48);
                    int i11 = c7639sQ14.P;
                    AB1 ab1N4 = c7639sQ14.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ14, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    if (!(c7639sQ14.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ14.f0();
                    if (c7639sQ14.O) {
                        c7639sQ14.m(c4643hD2);
                    } else {
                        c7639sQ14.o0();
                    }
                    Ve3.g(c7639sQ14, C4962iQ.f, c3118bX1B3);
                    Ve3.g(c7639sQ14, C4962iQ.e, ab1N4);
                    MP mp6 = C4962iQ.g;
                    if (c7639sQ14.O || !AbstractC2894ag3.b(c7639sQ14.Q(), Integer.valueOf(i11))) {
                        AbstractC6494o8.n(i11, c7639sQ14, i11, mp6);
                    }
                    Ve3.g(c7639sQ14, C4962iQ.d, interfaceC3170bi1C4);
                    C5943m5 c5943m5 = (C5943m5) ((AbstractC6479o5) obj4);
                    String str6 = AbstractC5257jX0.c.format(new Date(c5943m5.a.o));
                    XS xs = c5943m5.a;
                    String strQ = AbstractC5257jX0.q(xs.d, c7639sQ14);
                    String lowerCase = AbstractC5952m63.i(AbstractC5257jX0.o(xs.c), c7639sQ14).toLowerCase(Locale.ROOT);
                    String str7 = xs.m;
                    String strH2 = AbstractC8011tn2.o(str7) ? "" : AbstractC1329Mu.h(" · ", str7);
                    StringBuilder sbC = AbstractC2868ab2.c(str6, " · ", strQ, " ", lowerCase);
                    sbC.append(strH2);
                    String string2 = sbC.toString();
                    ZA2 za2P = C6536oI.P();
                    C4506gi c4506gi3 = C4506gi.a;
                    c4506gi3.a();
                    long j = C4506gi.c().q;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b(string2, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2P, c7639sQ14, 0, 3120, 55288);
                    AbstractC5257jX0.n(xs.n, c7639sQ14, 0);
                    c7639sQ14.r(true);
                    AbstractC4857i13.a(c7639sQ14, d.f(c2527Yh1, AbstractC7156qc1.a));
                    String strB = xs.b();
                    ZA2 za2B1 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    c4506gi3.a();
                    DA2.b(strB, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, za2B1, c7639sQ14, 0, 3120, 55290);
                    if (!xs.c()) {
                        String strI3 = AbstractC5952m63.i(R.string.toolsui_mkt_idea_only, c7639sQ14);
                        ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        c4506gi3.a();
                        DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ14, 0, 0, 65530);
                    }
                }
                return ug2;
            case 16:
                C7639sQ c7639sQ15 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    C3118bX1 c3118bX1B4 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ15, 48);
                    int i12 = c7639sQ15.P;
                    AB1 ab1N5 = c7639sQ15.n();
                    InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ15, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD3 = C4962iQ.b;
                    if (!(c7639sQ15.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ15.f0();
                    if (c7639sQ15.O) {
                        c7639sQ15.m(c4643hD3);
                    } else {
                        c7639sQ15.o0();
                    }
                    Ve3.g(c7639sQ15, C4962iQ.f, c3118bX1B4);
                    Ve3.g(c7639sQ15, C4962iQ.e, ab1N5);
                    MP mp7 = C4962iQ.g;
                    if (c7639sQ15.O || !AbstractC2894ag3.b(c7639sQ15.Q(), Integer.valueOf(i12))) {
                        AbstractC6494o8.n(i12, c7639sQ15, i12, mp7);
                    }
                    Ve3.g(c7639sQ15, C4962iQ.d, interfaceC3170bi1C5);
                    XS xs2 = (XS) obj4;
                    String strG2 = NK.g(AbstractC5257jX0.q(xs2.d, c7639sQ15), " · ", AbstractC5952m63.i(AbstractC5257jX0.o(xs2.c), c7639sQ15));
                    ZA2 za2P2 = C6536oI.P();
                    C4506gi c4506gi4 = C4506gi.a;
                    c4506gi4.a();
                    long j2 = C4506gi.c().q;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b(strG2, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P2, c7639sQ15, 0, 0, 65528);
                    AbstractC5257jX0.n(xs2.n, c7639sQ15, 0);
                    c7639sQ15.r(true);
                    AbstractC4857i13.a(c7639sQ15, d.f(c2527Yh1, AbstractC7156qc1.a));
                    String strB2 = xs2.b();
                    ZA2 za2B3 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    c4506gi4.a();
                    DA2.b(strB2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, za2B3, c7639sQ15, 0, 3120, 55290);
                    long j3 = xs2.o;
                    if (j3 > 0) {
                        String strE = NK.e(j3, AbstractC5257jX0.d);
                        ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        c4506gi4.a();
                        DA2.b(strE, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ15, 0, 0, 65530);
                    }
                }
                return ug2;
            case TYPE_SINT32_VALUE:
                return c(obj, obj2, obj3);
            case TYPE_SINT64_VALUE:
                return e(obj, obj2, obj3);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return f(obj, obj2, obj3);
            case 20:
                return h(obj, obj2, obj3);
            case 21:
                return l(obj, obj2, obj3);
            case 22:
                return m(obj, obj2, obj3);
            case 23:
                return n(obj, obj2, obj3);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return o(obj, obj2, obj3);
            case 25:
                return p(obj, obj2, obj3);
            case 26:
                return r(obj, obj2, obj3);
            case 27:
                return s(obj, obj2, obj3);
            case 28:
                return t(obj, obj2, obj3);
            default:
                long j4 = ((C5772lS) obj3).a;
                long j5 = ((C6239nA2) obj4).f;
                AbstractC4380gE1 abstractC4380gE1B2 = ((InterfaceC2299Wc1) obj2).b(C5772lS.b(j4, AbstractC9316yf3.i((int) (j5 >> 32), C5772lS.k(j4), C5772lS.i(j4)), 0, AbstractC9316yf3.i((int) (j5 & 4294967295L), C5772lS.j(j4), C5772lS.h(j4)), 0, 10));
                return ((InterfaceC3145bd1) obj).q(abstractC4380gE1B2.O, abstractC4380gE1B2.P, r50, new C3940ec(abstractC4380gE1B2, i2));
        }
    }
}
