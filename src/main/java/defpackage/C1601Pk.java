package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: Pk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1601Pk extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ C2641Zk P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ C2017Tk T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1601Pk(C2641Zk c2641Zk, String str, int i, InterfaceC6123mk1 interfaceC6123mk1, C2017Tk c2017Tk, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5) {
        super(3);
        this.P = c2641Zk;
        this.Q = str;
        this.R = i;
        this.S = interfaceC6123mk1;
        this.T = c2017Tk;
        this.U = interfaceC6123mk2;
        this.V = context;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
        this.Y = interfaceC6123mk5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32, types: [sQ] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r39v6, types: [sQ] */
    /* JADX WARN: Type inference failed for: r39v7, types: [sQ] */
    /* JADX WARN: Type inference failed for: r3v23, types: [sQ] */
    /* JADX WARN: Type inference failed for: r3v26, types: [sQ] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v31, types: [sQ] */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v9, types: [sQ] */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) throws Throwable {
        String strJ;
        String strQ;
        ?? r1;
        boolean z;
        ?? r2;
        String strJ2;
        ?? r3;
        String strG;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_safety_autoreply_support_callout, c7639sQ), null, EnumC4567gx.P, c7639sQ, 384, 2);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = AbstractC7156qc1.c;
            String strH = AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.settings_safety_autoreply_support_toggle, c7639sQ);
            String strI = AbstractC5952m63.i(R.string.settings_safety_autoreply_off_by_default, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1 = this.S;
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            InterfaceC6123mk1 interfaceC6123mk2 = this.U;
            Context context = this.V;
            C2017Tk c2017Tk = this.T;
            AbstractC2904ai3.k(strH, zBooleanValue, new C5670l4(c2017Tk, interfaceC6123mk1, interfaceC6123mk2, context, 3), strI, null, false, "autoreply.support", c7639sQ, 1572864, 48);
            AbstractC2904ai3.f(null, c7639sQ, 0);
            String strI2 = AbstractC5952m63.i(R.string.settings_safety_autoreply_strangers_toggle, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk3 = this.W;
            AbstractC2904ai3.k(strI2, ((Boolean) interfaceC6123mk3.getValue()).booleanValue(), new C1186Lk(c2017Tk, interfaceC6123mk3, 6), ((Boolean) interfaceC6123mk3.getValue()).booleanValue() ? AbstractC7896tN0.g(c7639sQ, 740088504, R.string.settings_safety_autoreply_strangers_on, c7639sQ, false) : AbstractC7896tN0.g(c7639sQ, 740188727, R.string.settings_safety_autoreply_strangers_off, c7639sQ, false), null, false, "autoreply.strangers", c7639sQ, 1572864, 48);
            AbstractC2904ai3.f(null, c7639sQ, 0);
            C2641Zk c2641Zk = this.P;
            int iOrdinal = c2641Zk.a.ordinal();
            if (iOrdinal == 0) {
                c7639sQ.b0(-668844958);
                strJ = AbstractC5952m63.j(R.string.settings_safety_autoreply_support_writer_agentic, new Object[]{c2641Zk.b}, c7639sQ);
                c7639sQ.r(false);
            } else {
                if (iOrdinal != 1) {
                    throw AbstractC3708dj.f(-669456981, c7639sQ, false);
                }
                strJ = AbstractC7896tN0.g(c7639sQ, -668840077, R.string.settings_safety_autoreply_support_writer_helper, c7639sQ, false);
            }
            C6536oI c6536oI = C6536oI.Z;
            ZA2 za2K = c6536oI.K();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strJ, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2K, c7639sQ, 0, 0, 65530);
            String strJ3 = AbstractC5952m63.j(R.string.settings_safety_autoreply_eyes_line, new Object[]{this.Q}, c7639sQ);
            ZA2 za2K2 = c6536oI.K();
            c4506gi.a();
            long j = C4506gi.c().p;
            float f2 = AbstractC7156qc1.b;
            DA2.b(strJ3, a.q(c2527Yh1, 0.0f, f2, 0.0f, 0.0f, 13), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2K2, c7639sQ, 48, 0, 65528);
            String strJ4 = AbstractC5952m63.j(R.string.settings_safety_autoreply_support_limits, new Object[]{"40", "400"}, c7639sQ);
            ZA2 za2M = c6536oI.M();
            c4506gi.a();
            DA2.b(strJ4, a.q(c2527Yh1, 0.0f, f2, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2M, c7639sQ, 48, 0, 65528);
            AbstractC2904ai3.f(null, c7639sQ, 0);
            AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.j(R.string.settings_safety_autoreply_last_hours, new Object[]{"24"}, c7639sQ));
            C2244Vo2 c2244Vo2 = (C2244Vo2) this.X.getValue();
            if (c2244Vo2 == null) {
                c7639sQ.b0(741827263);
                String strI3 = AbstractC5952m63.i(R.string.settings_safety_autoreply_reading_log, c7639sQ);
                ZA2 za2M2 = c6536oI.M();
                c4506gi.a();
                DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2M2, c7639sQ, 0, 0, 65530);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(742089647);
                int i = c2244Vo2.i;
                int i2 = c2244Vo2.h;
                int i3 = c2244Vo2.g;
                int i4 = c2244Vo2.c;
                boolean z2 = i4 == 0 && i3 == 0 && i2 == 0 && i == 0;
                List list = c2244Vo2.e;
                if (z2) {
                    strQ = AbstractC7896tN0.g(c7639sQ, 742031057, R.string.settings_safety_autoreply_nothing_yet, c7639sQ, false);
                } else {
                    c7639sQ.b0(742165101);
                    String strValueOf = String.valueOf(i4);
                    int i5 = c2244Vo2.b;
                    String strH2 = AbstractC5952m63.h(R.plurals.settings_safety_autoreply_summary_replies, i5, new Object[]{strValueOf, String.valueOf(i5)}, c7639sQ);
                    String strJ5 = AbstractC5952m63.j(R.string.settings_safety_autoreply_summary_need_you, new Object[]{String.valueOf(list.size())}, c7639sQ);
                    c7639sQ.b0(-668780543);
                    String strJ6 = i > 0 ? AbstractC5952m63.j(R.string.settings_safety_autoreply_summary_not_sent, new Object[]{String.valueOf(i)}, c7639sQ) : null;
                    c7639sQ.r(false);
                    c7639sQ.b0(-668775938);
                    String strJ7 = i2 > 0 ? AbstractC5952m63.j(R.string.settings_safety_autoreply_summary_no_pack, new Object[]{String.valueOf(i2)}, c7639sQ) : null;
                    c7639sQ.r(false);
                    strQ = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{strH2, strJ5, strJ6, strJ7, i3 > 0 ? AbstractC5952m63.j(R.string.settings_safety_autoreply_summary_personal, new Object[]{String.valueOf(i3)}, c7639sQ) : null}), " · ", null, null, null, 62);
                    c7639sQ.r(false);
                }
                String str = strQ;
                ZA2 za2K3 = c6536oI.K();
                c4506gi.a();
                DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2K3, c7639sQ, 0, 0, 65530);
                String strJ8 = AbstractC5952m63.j(R.string.settings_safety_autoreply_today_used, new Object[]{String.valueOf(this.R), "400"}, c7639sQ);
                ZA2 za2M3 = c6536oI.M();
                c4506gi.a();
                DA2.b(strJ8, a.q(c2527Yh1, 0.0f, f2, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2M3, c7639sQ, 48, 0, 65528);
                if (!list.isEmpty()) {
                    C2527Yh1 c2527Yh2 = c2527Yh1;
                    C7639sQ c7639sQ2 = c7639sQ;
                    String strH3 = AbstractC7896tN0.h(c2527Yh2, f, c7639sQ2, R.string.settings_safety_autoreply_need_you_label, c7639sQ2);
                    ?? r13 = 0;
                    Throwable th = null;
                    AbstractC2904ai3.b(0, 2, c7639sQ2, null, strH3);
                    c7639sQ2.b0(-668740757);
                    List list2 = list;
                    ?? r4 = c7639sQ2;
                    for (C2140Uo2 c2140Uo2 : AbstractC6552oM.l0(list2, 12)) {
                        InterfaceC3170bi1 interfaceC3170bi1Q = a.q(d.d(c2527Yh2, 1.0f), 0.0f, 0.0f, 0.0f, AbstractC7156qc1.c, 7);
                        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, r4, r13);
                        int i6 = r4.P;
                        AB1 ab1N = r4.n();
                        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(r4, interfaceC3170bi1Q);
                        InterfaceC5228jQ.g.getClass();
                        C4643hD0 c4643hD0 = C4962iQ.b;
                        if (!(r4.a instanceof InterfaceC5041ii)) {
                            Throwable th2 = th;
                            AbstractC2904ai3.m();
                            throw th2;
                        }
                        r4.f0();
                        if (r4.O) {
                            r4.m(c4643hD0);
                        } else {
                            r4.o0();
                        }
                        Ve3.g(r4, C4962iQ.f, mmA);
                        Ve3.g(r4, C4962iQ.e, ab1N);
                        MP mp = C4962iQ.g;
                        if (r4.O || !AbstractC2894ag3.b(r4.Q(), Integer.valueOf(i6))) {
                            AbstractC6494o8.n(i6, r4, i6, mp);
                        }
                        Ve3.g(r4, C4962iQ.d, interfaceC3170bi1C);
                        String str2 = c2140Uo2.a;
                        long jLongValue = ((Number) this.Y.getValue()).longValue() - c2140Uo2.c;
                        r4.b0(-1047822133);
                        long jC = AbstractC9316yf3.c(jLongValue / 60000, 0L);
                        if (jC < 1) {
                            strJ2 = PU1.c(r4, 1309483459, R.string.settings_safety_autoreply_age_now, r4, r13);
                        } else if (jC < 60) {
                            r4.b0(1309486003);
                            strJ2 = AbstractC5952m63.j(R.string.settings_safety_autoreply_age_min, new Object[]{String.valueOf(jC)}, r4);
                            r4.r(r13);
                        } else if (jC < 2880) {
                            r4.b0(1309489212);
                            strJ2 = AbstractC5952m63.j(R.string.settings_safety_autoreply_age_hours, new Object[]{String.valueOf(jC / ((long) 60))}, r4);
                            r4.r(r13);
                        } else {
                            r4.b0(1309492418);
                            strJ2 = AbstractC5952m63.j(R.string.settings_safety_autoreply_age_days, new Object[]{String.valueOf(jC / ((long) 1440))}, r4);
                            r4.r(r13);
                        }
                        r4.r(r13);
                        ZA2 za2M4 = c6536oI.M();
                        C4506gi c4506gi2 = C4506gi.a;
                        c4506gi2.a();
                        List list3 = list2;
                        C2527Yh1 c2527Yh3 = c2527Yh2;
                        Throwable th3 = th;
                        ?? r39 = r4;
                        DA2.b(str2 + "  ·  " + strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2M4, r39, 0, 0, 65530);
                        if (c2140Uo2.a().length() > 0) {
                            r3 = r39;
                            r3.b0(651074071);
                            strG = AbstractC5952m63.j(R.string.settings_safety_autoreply_hold_only, new Object[]{AbstractC5016ic3.d(c2140Uo2.a(), r3)}, r3);
                            r3.r(false);
                        } else {
                            r3 = r39;
                            boolean zB = AbstractC2894ag3.b(c2140Uo2.e, "not_sent:no_notification");
                            String strI4 = c2140Uo2.b;
                            if (zB) {
                                r3.b0(651079452);
                                if (AbstractC8011tn2.o(strI4)) {
                                    strG = AbstractC7896tN0.g(r3, 651080015, R.string.settings_safety_autoreply_written_undelivered, r3, false);
                                } else {
                                    r3.b0(651083606);
                                    strG = strI4 + " " + AbstractC5952m63.i(R.string.settings_safety_autoreply_undelivered, r3);
                                    r3.r(false);
                                }
                                r3.r(false);
                            } else {
                                r3.b0(-1291120599);
                                if (AbstractC8011tn2.o(strI4)) {
                                    strI4 = AbstractC5952m63.i(R.string.settings_safety_autoreply_replied_needs_you, r3);
                                }
                                r3.r(false);
                                strG = strI4;
                            }
                        }
                        ZA2 za2K4 = c6536oI.K();
                        c4506gi2.a();
                        ?? r310 = r3;
                        DA2.b(strG, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2K4, r310, 0, 0, 65530);
                        r310.r(true);
                        r4 = r310;
                        list2 = list3;
                        c2527Yh2 = c2527Yh3;
                        th = th3;
                        r13 = 0;
                    }
                    ?? r5 = r4;
                    List list4 = list2;
                    ?? r6 = r13;
                    r5.r(r6);
                    if (list4.size() > 12) {
                        String strJ9 = AbstractC5952m63.j(R.string.settings_safety_autoreply_and_more, new Object[]{String.valueOf(list4.size() - 12)}, r5);
                        ZA2 za2M5 = c6536oI.M();
                        C4506gi.a.a();
                        DA2.b(strJ9, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2M5, r5, 0, 0, 65530);
                        r1 = r5;
                    } else {
                        r2 = r5;
                        z = r6 == true ? 1 : 0;
                    }
                    r2.r(z);
                } else {
                    r1 = c7639sQ;
                }
                z = false;
                r2 = r1;
                r2.r(z);
            }
        }
        return UG2.a;
    }
}
