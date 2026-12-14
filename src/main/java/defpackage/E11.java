package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class E11 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E11(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((E11) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        E11 e11 = new E11(this.T, interfaceC4174fU);
        e11.S = obj;
        return e11;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        boolean z;
        Gg3.i(obj);
        MayaForegroundService mayaForegroundService = this.T;
        try {
            if (C0673Gl2.a.g(mayaForegroundService.getApplicationContext())) {
                Object obj2 = BG2.a;
                EnumC8942xG2 enumC8942xG2C = BG2.c(mayaForegroundService.getApplicationContext());
                if (enumC8942xG2C == EnumC8942xG2.HINGLISH || enumC8942xG2C == EnumC8942xG2.HINDI || enumC8942xG2C == EnumC8942xG2.ENGLISH) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? Boolean.FALSE : nu1;
    }
}
