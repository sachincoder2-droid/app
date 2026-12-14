package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Eo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0477Eo2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C2231Vl1 V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0477Eo2(Context context, String str, String str2, C2231Vl1 c2231Vl1, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
        this.U = str2;
        this.V = c2231Vl1;
        this.W = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C0477Eo2 c0477Eo2 = (C0477Eo2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c0477Eo2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0477Eo2(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            C0789Ho2 c0789Ho2 = C0789Ho2.a;
            C0789Ho2.a(this.S, this.T, this.U, this.V, this.W);
        } catch (Throwable unused) {
            AbstractC3806e6.c("SUPPORT image unreadable why=decode");
        }
        return UG2.a;
    }
}
