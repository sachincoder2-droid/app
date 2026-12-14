package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: b51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3001b51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3001b51(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3001b51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3001b51 c3001b51 = new C3001b51(interfaceC4174fU, this.T, this.U);
        c3001b51.S = obj;
        return c3001b51;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        MayaForegroundService mayaForegroundService = this.T;
        String str = this.U;
        GD0 gd0 = MayaForegroundService.T5;
        mayaForegroundService.getClass();
        try {
            nu1 = mayaForegroundService.getPackageManager().getApplicationLabel(mayaForegroundService.getPackageManager().getApplicationInfo(str, 0)).toString();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str2 = (String) nu1;
        boolean zB = AbstractC2894ag3.b(this.U, (String) this.T.D5.getValue());
        C5503kR2 c5503kR2 = (C5503kR2) this.T.A5.getValue();
        String str3 = this.U;
        c5503kR2.getClass();
        c5503kR2.f = str2 == null ? str3 : str2;
        AbstractC5030if3.f(c5503kR2.b, AbstractC5651l00.b, 0, new C4433gR2(c5503kR2, str3, str2, zB, null), 2);
        MayaForegroundService mayaForegroundService2 = this.T;
        C3937eb1 c3937eb1 = mayaForegroundService2.P;
        UG2 ug2 = UG2.a;
        if (c3937eb1 != null && !mayaForegroundService2.e0 && !this.T.Y0) {
            C0582Fp c0582Fp = (C0582Fp) Ke3.c(this.T.getApplicationContext()).c;
            if (c0582Fp.a && !c0582Fp.c) {
                return ug2;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!AbstractC2894ag3.b(this.U, this.T.C5) && jCurrentTimeMillis - this.T.B5 >= 8000) {
                this.T.B5 = jCurrentTimeMillis;
                this.T.C5 = this.U;
                if (zB) {
                    str2 = "Home screen";
                } else if (str2 == null) {
                    str2 = this.U;
                }
                MayaForegroundService mayaForegroundService3 = this.T;
                try {
                    C5911ly1[] c5911ly1Arr = {new C5911ly1("name", str2)};
                    mayaForegroundService3.getClass();
                    String strI2 = MayaForegroundService.I2("serviceScreenContext", c5911ly1Arr);
                    if (strI2 != null) {
                        c3937eb1.A0(strI2);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return ug2;
    }
}
