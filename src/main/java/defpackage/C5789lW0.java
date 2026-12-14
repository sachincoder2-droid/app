package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import com.getmaya.android.marketing.MarketingAlarmReceiver;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: lW0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5789lW0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5625ku S;
    public S72 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5789lW0(Context context, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = context;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5789lW0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5789lW0 c5789lW0 = new C5789lW0(this.W, this.X, interfaceC4174fU);
        c5789lW0.V = obj;
        return c5789lW0;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:52:0x0113  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        Object objT;
        Object nu1;
        Object objD;
        C5625ku c5625ku;
        S72 s72;
        WU wu2;
        Object objQ;
        C5911ly1 c5911ly1;
        C4447gV0 c4447gV0;
        List list;
        XU xu = XU.O;
        int i = this.U;
        UG2 ug2 = UG2.a;
        Context context = this.W;
        if (i != 0) {
            if (i == 1) {
                wu = (WU) this.V;
                try {
                    Gg3.i(obj);
                    objT = obj;
                } catch (Throwable th) {
                    th = th;
                    nu1 = new NU1(th);
                }
            } else {
                if (i == 2) {
                    s72 = this.T;
                    C5625ku c5625ku2 = this.S;
                    WU wu3 = (WU) this.V;
                    Gg3.i(obj);
                    wu2 = wu3;
                    c5625ku = c5625ku2;
                    objD = obj;
                    C4205fb1 c4205fb1 = (C4205fb1) objD;
                    C2240Vn2 c2240Vn2 = new C2240Vn2(s72.f(), s72.d());
                    HashMap map = S12.b;
                    C5521kW0 c5521kW0 = new C5521kW0(new C8732wV0(c2240Vn2, C0715Gw0.d(c4205fb1.D, c4205fb1.E, c4205fb1.F, c4205fb1.G), C3640dU0.S), c5625ku, null);
                    this.V = wu2;
                    this.S = c5625ku;
                    this.T = null;
                    this.U = 3;
                    objQ = AbstractC6885pb3.q(120000L, c5521kW0, this);
                    if (objQ == xu) {
                        return xu;
                    }
                    c5911ly1 = (C5911ly1) objQ;
                    if (c5911ly1 == null) {
                        AbstractC3806e6.c("MARKETING trends timed out");
                        return ug2;
                    }
                    c4447gV0 = (C4447gV0) c5911ly1.O;
                    list = (List) c5911ly1.P;
                    if (c4447gV0.a) {
                    }
                    File file = AbstractC3806e6.a;
                    AbstractC0094Ax.v("MARKETING trends: nothing today (", AbstractC5868ln2.p0(80, c4447gV0.c), ")");
                    return ug2;
                }
                if (i == 3) {
                    C5625ku c5625ku3 = this.S;
                    Gg3.i(obj);
                    c5625ku = c5625ku3;
                    objQ = obj;
                    c5911ly1 = (C5911ly1) objQ;
                    if (c5911ly1 == null) {
                        AbstractC3806e6.c("MARKETING trends timed out");
                        return ug2;
                    }
                    c4447gV0 = (C4447gV0) c5911ly1.O;
                    list = (List) c5911ly1.P;
                    if (c4447gV0.a || list.isEmpty()) {
                        File file2 = AbstractC3806e6.a;
                        AbstractC0094Ax.v("MARKETING trends: nothing today (", AbstractC5868ln2.p0(80, c4447gV0.c), ")");
                        return ug2;
                    }
                    C5991mF2 c5991mF2Y = C5991mF2.g.y(context);
                    long j = c5625ku.a;
                    this.V = list;
                    this.S = null;
                    this.U = 4;
                    if (AbstractC5030if3.h(AbstractC5651l00.b, new C4653hF2(list, c5991mF2Y, j, null), this) == xu) {
                        return xu;
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) this.V;
                    Gg3.i(obj);
                }
            }
            AbstractC0094Ax.d(0, context, "maya_marketing").putInt("trends_last_day", this.X).apply();
            int i2 = MarketingAlarmReceiver.a;
            AbstractC9532zU0.c(90212, context, AbstractC8765wc3.g(context, R.plurals.system_mkt_ideas_title, list.size(), String.valueOf(list.size())), AbstractC8765wc3.h(context, R.string.system_mkt_ideas_body, AbstractC6552oM.Q(AbstractC6552oM.l0(list, 3), " • ", null, null, C3640dU0.d0, 30)));
            return ug2;
        }
        Gg3.i(obj);
        WU wu4 = (WU) this.V;
        try {
            WM0 wm0V = WM0.w.v(context);
            this.V = wu4;
            this.U = 1;
            objT = wm0V.t(this);
            if (objT == xu) {
                return xu;
            }
            wu = wu4;
        } catch (Throwable th2) {
            th = th2;
            wu = wu4;
            nu1 = new NU1(th);
        }
        nu1 = (Boolean) objT;
        nu1.getClass();
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        if (!((Boolean) nu1).booleanValue()) {
            AbstractC3806e6.c("MARKETING trends alarm ignored: not licensed");
            return ug2;
        }
        C5625ku c5625kuB = C9644zu.i.n(context).b();
        if (c5625kuB == null) {
            AbstractC3806e6.c("MARKETING trends: no active business");
            return ug2;
        }
        S72 s72D = S72.g.d(context);
        this.V = wu;
        this.S = c5625kuB;
        this.T = s72D;
        this.U = 2;
        objD = AbstractC7301r83.d(s72D.f, this);
        if (objD == xu) {
            return xu;
        }
        WU wu5 = wu;
        c5625ku = c5625kuB;
        s72 = s72D;
        wu2 = wu5;
        C4205fb1 c4205fb2 = (C4205fb1) objD;
        C2240Vn2 c2240Vn3 = new C2240Vn2(s72.f(), s72.d());
        HashMap map2 = S12.b;
        C5521kW0 c5521kW1 = new C5521kW0(new C8732wV0(c2240Vn3, C0715Gw0.d(c4205fb2.D, c4205fb2.E, c4205fb2.F, c4205fb2.G), C3640dU0.S), c5625ku, null);
        this.V = wu2;
        this.S = c5625ku;
        this.T = null;
        this.U = 3;
        objQ = AbstractC6885pb3.q(120000L, c5521kW1, this);
        if (objQ == xu) {
            return xu;
        }
        c5911ly1 = (C5911ly1) objQ;
        if (c5911ly1 == null) {
            AbstractC3806e6.c("MARKETING trends timed out");
            return ug2;
        }
        c4447gV0 = (C4447gV0) c5911ly1.O;
        list = (List) c5911ly1.P;
        if (c4447gV0.a) {
        }
        File file3 = AbstractC3806e6.a;
        AbstractC0094Ax.v("MARKETING trends: nothing today (", AbstractC5868ln2.p0(80, c4447gV0.c), ")");
        return ug2;
    }
}
