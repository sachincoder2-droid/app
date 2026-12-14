package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Cx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0305Cx2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0305Cx2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0305Cx2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0305Cx2(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Context context = this.S;
        Gg3.i(obj);
        boolean z = false;
        try {
            context.getPackageManager().getPackageInfo("com.termux", 0);
            nu1 = Boolean.TRUE;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        if (((Boolean) nu1).booleanValue()) {
            if (context.checkSelfPermission("com.termux.permission.RUN_COMMAND") == 0) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
