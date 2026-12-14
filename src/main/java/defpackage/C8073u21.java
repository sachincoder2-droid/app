package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: u21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8073u21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ YG0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8073u21(Context context, YG0 yg0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = yg0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8073u21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8073u21(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return Boolean.valueOf(Ki3.M(this.S, this.T));
    }
}
