package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Mk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1289Mk extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ C2017Tk R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1289Mk(InterfaceC6123mk1 interfaceC6123mk1, C2017Tk c2017Tk, InterfaceC6123mk1 interfaceC6123mk2, int i) {
        super(3);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = c2017Tk;
        this.S = interfaceC6123mk2;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:153:0x04b9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v9, types: [sQ] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [int] */
    /* JADX WARN: Type inference failed for: r2v43 */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        long j;
        String str;
        int i;
        String strI;
        float f;
        boolean z2;
        Integer numValueOf;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_safety_autoreply_allow_label, c7639sQ));
                    InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                    String str2 = (String) interfaceC6123mk1.getValue();
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    C2017Tk c2017Tk = this.R;
                    IH.i(str2, new C1186Lk(c2017Tk, interfaceC6123mk1, 4), interfaceC3170bi1D, false, false, null, null, VN.c, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ, 12583296, 12582912, 0, 1965944);
                    AbstractC2904ai3.f(null, c7639sQ, 0);
                    AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_safety_autoreply_block_label, c7639sQ));
                    InterfaceC6123mk1 interfaceC6123mk2 = this.S;
                    IH.i((String) interfaceC6123mk2.getValue(), new C1186Lk(c2017Tk, interfaceC6123mk2, 5), d.d(c2527Yh1, 1.0f), false, false, null, null, VN.d, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ), c7639sQ, 12583296, 12582912, 0, 1965944);
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_autoreply_match_note, c7639sQ);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strI2, a.q(c2527Yh1, 0.0f, AbstractC7156qc1.b, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 48, 0, 65528);
                }
                return UG2.a;
            default:
                ?? r1 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && r1.F()) {
                    r1.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
                    float f2 = 0.0f;
                    if (((List) interfaceC6123mk3.getValue()).isEmpty()) {
                        r1.b0(-1725665829);
                        String strI3 = AbstractC5952m63.i(R.string.settings_safety_autoreply_nothing_yet, r1);
                        ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, r1, 0, 0, 65530);
                        r1.r(false);
                    } else {
                        ?? r2 = 0;
                        Object objG = AbstractC6494o8.g(-1725400624, -1441132238, r1);
                        if (objG == C6300nQ.a) {
                            objG = new SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault());
                            r1.l0(objG);
                        }
                        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) objG;
                        Iterator it = ((List) AbstractC6494o8.h(r1, false, -1441128398, interfaceC6123mk3)).iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            C2527Yh1 c2527Yh2 = C2527Yh1.b;
                            if (zHasNext) {
                                C1705Qk c1705Qk = (C1705Qk) it.next();
                                InterfaceC3170bi1 interfaceC3170bi1Q = a.q(d.d(c2527Yh2, 1.0f), 0.0f, 0.0f, 0.0f, AbstractC7156qc1.c, 7);
                                MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, r1, r2);
                                int i2 = r1.P;
                                AB1 ab1N = r1.n();
                                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(r1, interfaceC3170bi1Q);
                                InterfaceC5228jQ.g.getClass();
                                C4643hD0 c4643hD0 = C4962iQ.b;
                                if (!(r1.a instanceof InterfaceC5041ii)) {
                                    AbstractC2904ai3.m();
                                    throw null;
                                }
                                r1.f0();
                                if (r1.O) {
                                    r1.m(c4643hD0);
                                } else {
                                    r1.o0();
                                }
                                Ve3.g(r1, C4962iQ.f, mmA);
                                Ve3.g(r1, C4962iQ.e, ab1N);
                                MP mp = C4962iQ.g;
                                if (r1.O || !AbstractC2894ag3.b(r1.Q(), Integer.valueOf(i2))) {
                                    AbstractC6494o8.n(i2, r1, i2, mp);
                                }
                                Ve3.g(r1, C4962iQ.d, interfaceC3170bi1C);
                                StringBuilder sbI = AbstractC6079mb1.i(simpleDateFormat.format(new Date(c1705Qk.a)), "  ·  ");
                                sbI.append(c1705Qk.b);
                                String string = sbI.toString();
                                ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, f2);
                                C4506gi c4506gi = C4506gi.a;
                                c4506gi.a();
                                SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
                                InterfaceC6123mk1 interfaceC6123mk4 = interfaceC6123mk3;
                                DA2.b(string, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, r1, 0, 0, 65530);
                                String strH = NK.h(new StringBuilder("“"), c1705Qk.c, "”");
                                ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                                c4506gi.a();
                                DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, r1, 0, 0, 65530);
                                r1.b0(1563339055);
                                String strJ = c1705Qk.d;
                                String str3 = c1705Qk.e;
                                if (str3 == null || !AbstractC8011tn2.o(strJ)) {
                                    z = false;
                                } else {
                                    r1.b0(576326322);
                                    switch (str3) {
                                        case "CHAT_CAP":
                                            numValueOf = Integer.valueOf(R.string.settings_safety_autoreply_skip_chat_cap);
                                            break;
                                        case "NO_PACK":
                                            numValueOf = Integer.valueOf(R.string.settings_safety_autoreply_skip_no_pack);
                                            break;
                                        case "SENSITIVE":
                                            numValueOf = Integer.valueOf(R.string.settings_safety_autoreply_skip_sensitive);
                                            break;
                                        case "NOT_LICENSED":
                                            numValueOf = Integer.valueOf(R.string.settings_safety_autoreply_skip_not_licensed);
                                            break;
                                        case "FROM_BOT":
                                            numValueOf = Integer.valueOf(R.string.settings_safety_autoreply_skip_from_bot);
                                            break;
                                        case "NOT_ALLOWED":
                                            numValueOf = Integer.valueOf(R.string.settings_safety_autoreply_skip_not_allowed);
                                            break;
                                        case "GROUP":
                                            numValueOf = Integer.valueOf(R.string.settings_safety_autoreply_skip_group);
                                            break;
                                        case "BLOCKED":
                                            numValueOf = Integer.valueOf(R.string.settings_safety_autoreply_skip_blocked);
                                            break;
                                        case "NO_NOTIFICATION":
                                            numValueOf = Integer.valueOf(R.string.settings_safety_autoreply_skip_no_notification);
                                            break;
                                        case "DAILY_CAP":
                                            numValueOf = Integer.valueOf(R.string.settings_safety_autoreply_skip_daily_cap);
                                            break;
                                        case "SAVED_CONTACT":
                                            numValueOf = Integer.valueOf(R.string.settings_safety_autoreply_skip_saved_contact);
                                            break;
                                        default:
                                            numValueOf = null;
                                            break;
                                    }
                                    String strI4 = numValueOf != null ? AbstractC5952m63.i(numValueOf.intValue(), r1) : str3.toLowerCase(Locale.ROOT).replace('_', ' ');
                                    z = false;
                                    r1.r(false);
                                    strJ = AbstractC5952m63.j(R.string.settings_safety_autoreply_did_not_reply, new Object[]{strI4}, r1);
                                }
                                r1.r(z);
                                ZA2 za2B4 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                                if (str3 != null) {
                                    c4506gi.a();
                                    j = C4506gi.c().q;
                                } else {
                                    c4506gi.a();
                                    j = C4506gi.c().p;
                                }
                                DA2.b(strJ, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, r1, 0, 0, 65530);
                                r1.b0(522342016);
                                r1.b0(1067661611);
                                String strI5 = AbstractC2894ag3.b(str3, "NO_NOTIFICATION") ? AbstractC5952m63.i(R.string.settings_safety_autoreply_via_not_sent, r1) : "";
                                r1.r(false);
                                String str4 = c1705Qk.f;
                                if (AbstractC2894ag3.b(str4, "agentic")) {
                                    strI = PU1.c(r1, 1067667232, R.string.settings_safety_autoreply_via_agentic, r1, false);
                                } else if (AbstractC2894ag3.b(str4, "helper")) {
                                    strI = PU1.c(r1, 1067670783, R.string.settings_safety_autoreply_via_helper, r1, false);
                                } else if (AbstractC8011tn2.u(str4, "support:", false)) {
                                    r1.b0(-1261808375);
                                    String strX = AbstractC5868ln2.X("support:", str4);
                                    if (strX.equals("agentic")) {
                                        strI = PU1.c(r1, 1067679208, R.string.settings_safety_autoreply_via_support_agentic, r1, false);
                                    } else if (strX.equals("helper")) {
                                        strI = PU1.c(r1, 1067683303, R.string.settings_safety_autoreply_via_support_helper, r1, false);
                                    } else if (AbstractC8011tn2.u(strX, "hold:", false)) {
                                        r1.b0(1067688225);
                                        strI = AbstractC5952m63.j(R.string.settings_safety_autoreply_via_support_hold, new Object[]{AbstractC5016ic3.d(AbstractC5868ln2.X("hold:", strX), r1)}, r1);
                                        r1.r(false);
                                    } else {
                                        strI = PU1.c(r1, 1067695008, R.string.settings_safety_autoreply_via_support, r1, false);
                                    }
                                    r1.r(false);
                                } else {
                                    if (AbstractC8011tn2.u(str4, "default:", false)) {
                                        r1.b0(1067699876);
                                        String strX2 = AbstractC5868ln2.X("default:", str4);
                                        if (strX2.equals("offline")) {
                                            i = R.string.settings_safety_autoreply_via_default_offline;
                                        } else if (strX2.equals("timeout")) {
                                            i = R.string.settings_safety_autoreply_via_default_timeout;
                                        } else if (strX2.equals("no_model")) {
                                            i = R.string.settings_safety_autoreply_via_default_no_model;
                                        } else if (strX2.equals("failed")) {
                                            i = R.string.settings_safety_autoreply_via_default_failed;
                                        } else if (strX2.equals("empty")) {
                                            i = R.string.settings_safety_autoreply_via_default_empty;
                                        } else if (strX2.equals("refused")) {
                                            i = R.string.settings_safety_autoreply_via_default_refused;
                                        } else {
                                            i = strX2.equals("unsafe") ? R.string.settings_safety_autoreply_via_default_unsafe : R.string.settings_safety_autoreply_via_default_other;
                                        }
                                        strI = AbstractC5952m63.i(i, r1);
                                        r1.r(false);
                                    } else {
                                        r1.b0(-1260130345);
                                        String str5 = strI5.length() > 0 ? strI5 : null;
                                        r1.r(false);
                                        r1.r(false);
                                        str = str5;
                                    }
                                    r1.b0(1563353231);
                                    if (str == null) {
                                        z2 = false;
                                        f = 0.0f;
                                    } else {
                                        ZA2 za2B5 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                                        c4506gi.a();
                                        f = 0.0f;
                                        DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B5, r1, 0, 0, 65530);
                                        z2 = false;
                                    }
                                    r1.r(z2);
                                    r1.r(true);
                                    r2 = z2;
                                    f2 = f;
                                    simpleDateFormat = simpleDateFormat2;
                                    interfaceC6123mk3 = interfaceC6123mk4;
                                }
                                if (strI5.length() != 0) {
                                    strI = NK.g(strI, " ", strI5);
                                }
                                r1.r(false);
                                str = strI;
                                r1.b0(1563353231);
                                if (str == null) {
                                    z2 = false;
                                    f = 0.0f;
                                } else {
                                    ZA2 za2B6 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                                    c4506gi.a();
                                    f = 0.0f;
                                    DA2.b(str, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B6, r1, 0, 0, 65530);
                                    z2 = false;
                                }
                                r1.r(z2);
                                r1.r(true);
                                r2 = z2;
                                f2 = f;
                                simpleDateFormat = simpleDateFormat2;
                                interfaceC6123mk3 = interfaceC6123mk4;
                            } else {
                                ?? r12 = r2;
                                r1.r(r12);
                                AbstractC3248c11.c(PU1.d(c2527Yh2, AbstractC7156qc1.b, r1, R.string.settings_safety_autoreply_clear_log, r1), new C4595h3(this.R, interfaceC6123mk3, this.S, 4), d.d(c2527Yh2, 1.0f), null, false, 0L, r1, 384, 56);
                                r1.r(r12);
                            }
                        }
                    }
                }
                return UG2.a;
        }
    }
}
