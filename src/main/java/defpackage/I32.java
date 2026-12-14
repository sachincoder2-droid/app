package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class I32 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I32(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        I32 i32 = (I32) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        i32.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new I32(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3669db0 c3669db0 = AbstractC6078mb0.a;
        Context context = this.S;
        if (!AbstractC6078mb0.f(context)) {
            AbstractC6078mb0.d(context);
        }
        return UG2.a;
    }
}
