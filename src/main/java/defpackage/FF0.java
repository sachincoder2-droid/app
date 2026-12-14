package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class FF0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FF0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((FF0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new FF0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3639dU c3639dU = AbstractC7065qG0.a;
        AbstractC9204yF0 abstractC9204yF0E = AbstractC7065qG0.e(this.S);
        C8668wF0 c8668wF0 = abstractC9204yF0E instanceof C8668wF0 ? (C8668wF0) abstractC9204yF0E : null;
        if (c8668wF0 != null) {
            return c8668wF0.a;
        }
        return null;
    }
}
