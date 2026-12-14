package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class DL0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DL0(int i, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
        this.Q = j;
        this.U = obj4;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                ((InterfaceC6123mk1) this.S).setValue(null);
                AbstractC5030if3.f((WU) this.R, null, 0, new CL0((C2801aL0) this.T, this.Q, (Context) this.U, null), 3);
                break;
            default:
                C5730lH1 c5730lH1 = (C5730lH1) this.R;
                c5730lH1.M(AbstractC3409cc3.f((C5998mH1) c5730lH1.d.getValue(), new E00((String) this.S, true, (String) this.T, this.Q, ((QF1) ((SF1) this.U)).a.optLong("seq", 0L))), false);
                break;
        }
        return UG2.a;
    }
}
