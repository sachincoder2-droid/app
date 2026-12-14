package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: e90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3822e90 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ C8124uD0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3822e90(Context context, C8124uD0 c8124uD0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = c8124uD0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3822e90) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3822e90(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(AbstractC4857i13.e(this.T.a, this.S));
    }
}
