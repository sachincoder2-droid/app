package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: iZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4999iZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4999iZ0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4999iZ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4999iZ0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3639dU c3639dU = AbstractC7065qG0.a;
        AbstractC9204yF0 abstractC9204yF0E = AbstractC7065qG0.e(this.S);
        C8668wF0 c8668wF0 = abstractC9204yF0E instanceof C8668wF0 ? (C8668wF0) abstractC9204yF0E : null;
        return Boolean.valueOf((c8668wF0 != null ? c8668wF0.a : null) != null);
    }
}
