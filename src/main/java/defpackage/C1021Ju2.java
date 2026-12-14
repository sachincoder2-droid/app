package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: Ju2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1021Ju2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ AbstractC6168mv2 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ List S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ InterfaceC0139Bi0 W;
    public final /* synthetic */ InterfaceC0035Ai0 X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;
    public final /* synthetic */ C8590vy1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1021Ju2(AbstractC6168mv2 abstractC6168mv2, int i, List list, List list2, boolean z, C0085Au2 c0085Au2, C0085Au2 c0085Au3, C2316Wg2 c2316Wg2, C0085Au2 c0085Au4, C0085Au2 c0085Au5, C8590vy1 c8590vy1) {
        super(3);
        this.P = abstractC6168mv2;
        this.Q = i;
        this.R = list;
        this.S = list2;
        this.T = z;
        this.U = c0085Au2;
        this.V = c0085Au3;
        this.W = c2316Wg2;
        this.X = c0085Au4;
        this.Y = c0085Au5;
        this.Z = c8590vy1;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i = 0;
        int i2 = 1;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC9647zu2.b(AbstractC5952m63.i(R.string.system_tapsend_title, c7639sQ), AbstractC5952m63.i(R.string.system_tapsend_send_subtitle, c7639sQ), c7639sQ, 0);
            C4830hv2 c4830hv2 = C4830hv2.a;
            AbstractC6168mv2 abstractC6168mv2 = this.P;
            boolean zB = AbstractC2894ag3.b(abstractC6168mv2, c4830hv2);
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.U;
            if (zB) {
                c7639sQ.b0(-2080294229);
                AbstractC9647zu2.e(AbstractC6726p03.o0(), AbstractC5952m63.i(R.string.system_tapsend_nothing_to_send, c7639sQ), null, null, 0L, null, c7639sQ, 0, 60);
                AbstractC9647zu2.a(ZF2.m(-242979114, c7639sQ, new C9416z3(19, (C0085Au2) interfaceC0035Ai0)), c7639sQ, 6);
                c7639sQ.r(false);
            } else {
                boolean z = abstractC6168mv2 instanceof C5096iv2;
                InterfaceC0035Ai0 interfaceC0035Ai1 = this.Y;
                if (z) {
                    c7639sQ.b0(-2080033550);
                    AbstractC9647zu2.e(AbstractC6726p03.o0(), AbstractC5952m63.i(R.string.system_tapsend_preparing, c7639sQ), null, Float.valueOf(-1.0f), 0L, ZF2.m(-1943310333, c7639sQ, new C0709Gu2(this.R, this.S, i2)), c7639sQ, 199680, 20);
                    AbstractC9647zu2.a(ZF2.m(-7228147, c7639sQ, new C9416z3(20, (C0085Au2) interfaceC0035Ai1)), c7639sQ, 6);
                    c7639sQ.r(false);
                } else {
                    boolean z2 = abstractC6168mv2 instanceof C5900lv2;
                    InterfaceC0035Ai0 interfaceC0035Ai2 = this.X;
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    C8590vy1 c8590vy1 = this.Z;
                    if (z2) {
                        c7639sQ.b0(-2079622583);
                        C5900lv2 c5900lv2 = (C5900lv2) abstractC6168mv2;
                        AbstractC4088f83.f(c5900lv2.a, this.Q, this.R, this.S, c7639sQ, 4616);
                        float f = AbstractC7156qc1.c;
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                        AbstractC9647zu2.e(AbstractC6726p03.e0(), AbstractC5952m63.i(R.string.system_tapsend_waiting_tap, c7639sQ), AbstractC5952m63.i(R.string.system_tapsend_send_instruction, c7639sQ), Float.valueOf(-1.0f), 0L, ZF2.m(203256132, c7639sQ, new C0917Iu2(abstractC6168mv2, i)), c7639sQ, 199680, 16);
                        boolean z3 = c8590vy1.h() - c5900lv2.b >= 15000;
                        c7639sQ.b0(487124106);
                        if (z3) {
                            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                            C6986pz0 c6986pz0A = AbstractC9058xh3.a();
                            String strI = AbstractC5952m63.i(R.string.system_tapsend_no_tap_title, c7639sQ);
                            String strI2 = AbstractC5952m63.i(R.string.system_tapsend_no_tap_hint, c7639sQ);
                            C4506gi.a.a();
                            AbstractC9647zu2.e(c6986pz0A, strI, strI2, null, C4506gi.c().q, null, c7639sQ, 0, 40);
                        }
                        c7639sQ.r(false);
                        AbstractC9647zu2.a(ZF2.m(2139338318, c7639sQ, new C5456kG(z3, this.T, (C0085Au2) interfaceC0035Ai2, (C0085Au2) interfaceC0035Ai1, 2)), c7639sQ, 6);
                        c7639sQ.r(false);
                    } else if (abstractC6168mv2 instanceof C5632kv2) {
                        c7639sQ.b0(-2078294853);
                        C5632kv2 c5632kv2 = (C5632kv2) abstractC6168mv2;
                        AbstractC4088f83.f(c5632kv2.a, this.Q, this.R, this.S, c7639sQ, 4616);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
                        AbstractC9647zu2.e(AbstractC6726p03.e0(), AbstractC5952m63.i(R.string.system_tapsend_waiting_accept, c7639sQ), AbstractC5952m63.j(R.string.system_tapsend_accept_left, new Object[]{String.valueOf(AbstractC9316yf3.c(c5632kv2.b - c8590vy1.h(), 0L) / ((long) 1000))}, c7639sQ), Float.valueOf(-1.0f), 0L, ZF2.m(-1945144699, c7639sQ, new C0917Iu2(abstractC6168mv2, 1)), c7639sQ, 199680, 16);
                        AbstractC9647zu2.a(ZF2.m(-9062513, c7639sQ, new C9416z3(21, (C0085Au2) interfaceC0035Ai1)), c7639sQ, 6);
                        c7639sQ.r(false);
                    } else if (abstractC6168mv2 instanceof C4026ev2) {
                        c7639sQ.b0(-2077525402);
                        AbstractC4088f83.f(((C4026ev2) abstractC6168mv2).a, this.Q, this.R, this.S, c7639sQ, 4616);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
                        AbstractC9647zu2.e(AbstractC6726p03.Z(), AbstractC5952m63.i(R.string.system_tapsend_connecting, c7639sQ), null, Float.valueOf(-1.0f), 0L, null, c7639sQ, 3072, 52);
                        AbstractC9647zu2.a(ZF2.m(2137503952, c7639sQ, new C9416z3(22, (C0085Au2) interfaceC0035Ai1)), c7639sQ, 6);
                        c7639sQ.r(false);
                    } else if (abstractC6168mv2 instanceof C5364jv2) {
                        c7639sQ.b0(-2077126525);
                        C5364jv2 c5364jv2 = (C5364jv2) abstractC6168mv2;
                        long j = c5364jv2.d;
                        long j2 = c5364jv2.c;
                        float f2 = j <= 0 ? 1.0f : j2 / j;
                        C6986pz0 c6986pz0M0 = AbstractC6726p03.m0();
                        String strI3 = AbstractC5952m63.i(R.string.system_tapsend_sending, c7639sQ);
                        int i3 = c5364jv2.a + 1;
                        int i4 = c5364jv2.b;
                        if (i3 > i4) {
                            i3 = i4;
                        }
                        String strValueOf = String.valueOf(i3);
                        String strValueOf2 = String.valueOf(i4);
                        LQ1 lq1 = AbstractC0817Hv2.a;
                        AbstractC9647zu2.e(c6986pz0M0, strI3, AbstractC5952m63.j(R.string.system_tapsend_progress, new Object[]{strValueOf, strValueOf2, AbstractC0817Hv2.f(j2), AbstractC0817Hv2.f(c5364jv2.d)}, c7639sQ), Float.valueOf(f2), 0L, null, c7639sQ, 0, 48);
                        AbstractC9647zu2.a(ZF2.m(-10896879, c7639sQ, new C9416z3(23, (C0085Au2) interfaceC0035Ai1)), c7639sQ, 6);
                        c7639sQ.r(false);
                    } else if (abstractC6168mv2 instanceof C4294fv2) {
                        c7639sQ.b0(-2076366808);
                        C6986pz0 c6986pz0N = AbstractC6726p03.n();
                        C4294fv2 c4294fv2 = (C4294fv2) abstractC6168mv2;
                        int i5 = c4294fv2.a;
                        String strH = AbstractC5952m63.h(R.plurals.system_tapsend_sent_title, i5, new Object[]{String.valueOf(i5)}, c7639sQ);
                        LQ1 lq2 = AbstractC0817Hv2.a;
                        String strJ = AbstractC5952m63.j(R.string.system_tapsend_sent_checked, new Object[]{AbstractC0817Hv2.f(c4294fv2.b)}, c7639sQ);
                        C4506gi.a.a();
                        AbstractC9647zu2.e(c6986pz0N, strH, strJ, null, C4506gi.c().n, null, c7639sQ, 0, 40);
                        AbstractC9647zu2.a(ZF2.m(2135669586, c7639sQ, new C9416z3(18, (C0085Au2) interfaceC0035Ai0)), c7639sQ, 6);
                        c7639sQ.r(false);
                    } else if (abstractC6168mv2 instanceof C4562gv2) {
                        c7639sQ.b0(487225832);
                        AbstractC4088f83.e((C4562gv2) abstractC6168mv2, this.T, (C0085Au2) interfaceC0035Ai0, (C0085Au2) this.V, (C2316Wg2) this.W, (C0085Au2) interfaceC0035Ai2, c7639sQ, 0);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-2075787356);
                        c7639sQ.r(false);
                    }
                }
            }
        }
        return UG2.a;
    }
}
