package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Xx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2488Xx2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2488Xx2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2488Xx2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2488Xx2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            this.S.getPackageManager().getPackageInfo("com.termux", 0);
            nu1 = Boolean.TRUE;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        return Boolean.valueOf(((Boolean) nu1).booleanValue());
    }
}
