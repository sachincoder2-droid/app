package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: m92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5966m92 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ EnumC9642zt1 U;
    public final /* synthetic */ InterfaceC2232Vl2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5966m92(boolean z, Context context, EnumC9642zt1 enumC9642zt1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = z;
        this.T = context;
        this.U = enumC9642zt1;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5966m92 c5966m92 = (C5966m92) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5966m92.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5966m92(this.S, this.T, this.U, (InterfaceC6123mk1) this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        if (this.S) {
            C2544Yl2 c2544Yl2 = C9106xt1.a;
            C8731wV c8731wV = new C8731wV((InterfaceC6123mk1) this.V, 5);
            C9106xt1.a(this.T, this.U, 0, c8731wV, 4);
        }
        return UG2.a;
    }
}
