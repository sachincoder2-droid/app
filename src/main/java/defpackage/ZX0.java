package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ZX0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZX0(int i, InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ZX0 zx0 = (ZX0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        zx0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new ZX0(this.U, interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Context context = this.S;
        String str = this.T;
        try {
            context.getApplicationContext().getSharedPreferences("maya_play", 0).edit().putInt("match_size_".concat(str), this.U).apply();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
