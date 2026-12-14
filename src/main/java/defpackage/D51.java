package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class D51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ short[] T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D51(MayaForegroundService mayaForegroundService, short[] sArr, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = sArr;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((D51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new D51(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        if (this.S.C0 || this.S.e0) {
            C3626dQ2.a.h(this.S.getApplicationContext(), false, QL2.b0);
            C3626dQ2.b.i(null);
        }
        boolean z = this.S.C0;
        UG2 ug2 = UG2.a;
        if (z) {
            this.S.X3();
            return ug2;
        }
        if (!this.S.e0) {
            C7176qg1.a.c();
            return ug2;
        }
        MayaForegroundService mayaForegroundService = this.S;
        mayaForegroundService.getClass();
        Object obj2 = EnumC3895eR0.O;
        Object obj3 = EnumC3895eR0.P;
        C0442Eg c0442Eg = C0442Eg.a;
        try {
            Set set = AbstractC4163fR0.a;
            nu1 = (C0442Eg.b.d() && C0442Eg.b.j() && C0442Eg.b.a() == EnumC0338Dg.WAKE_OFF) ? obj3 : obj2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (!(nu1 instanceof NU1)) {
            obj2 = nu1;
        }
        if (((EnumC3895eR0) obj2) == obj3) {
            AbstractC3806e6.c("APPLOCK wake ignored (locked, wake word off) - listening for SOS words only");
            C2020Tk2 c2020Tk2 = mayaForegroundService.i0;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            DQ2 dq2 = mayaForegroundService.g0;
            if (dq2 != null) {
                dq2.d();
            }
            mayaForegroundService.g0 = null;
            C7176qg1.a.c();
            C2020Tk2 c2020Tk3 = mayaForegroundService.D4;
            if (c2020Tk3 != null) {
                c2020Tk3.g(null);
            }
            mayaForegroundService.C4 = true;
            mayaForegroundService.D4 = AbstractC5030if3.f(mayaForegroundService.O, null, 0, new C8887x41(mayaForegroundService, null), 3);
            return ug2;
        }
        C0675Gm0.e0.P();
        C2020Tk2 c2020Tk4 = this.S.i0;
        if (c2020Tk4 != null) {
            c2020Tk4.g(null);
        }
        this.S.j0 = 0;
        DQ2 dq3 = this.S.g0;
        if (dq3 != null) {
            dq3.d();
        }
        MayaForegroundService mayaForegroundService2 = this.S;
        mayaForegroundService2.g0 = null;
        mayaForegroundService2.e0 = false;
        C2544Yl2 c2544Yl2 = MayaForegroundService.X6;
        Boolean bool = Boolean.FALSE;
        c2544Yl2.getClass();
        c2544Yl2.j(null, bool);
        this.S.o0 = false;
        this.S.p0 = false;
        this.S.f0 = true;
        this.S.H4 = System.currentTimeMillis();
        this.S.R5 = 3;
        MayaForegroundService.G3(this.S, false, false, 3);
        MayaForegroundService mayaForegroundService3 = this.S;
        short[] sArr = this.T;
        mayaForegroundService3.getClass();
        if (sArr != null && sArr.length != 0) {
            C9238yN2 c9238yN2 = C9238yN2.a;
            String strJ = C9238yN2.J();
            if (!AbstractC2894ag3.b(strJ, "everyone") && C9238yN2.F() && C9238yN2.y()) {
                AbstractC5030if3.f(mayaForegroundService3.O, AbstractC5651l00.a, 0, new S81(sArr, strJ, mayaForegroundService3, mayaForegroundService3.H4, null), 2);
            }
        }
        this.S.g4(0);
        MayaForegroundService mayaForegroundService4 = this.S;
        long j = mayaForegroundService4.H4;
        if (j != 0) {
            mayaForegroundService4.V0 = j;
            boolean z2 = AbstractC8446vQ2.b;
            AbstractC8446vQ2.b = false;
            AbstractC8446vQ2.a = j;
            C2020Tk2 c2020Tk5 = mayaForegroundService4.W0;
            if (c2020Tk5 != null) {
                c2020Tk5.g(null);
            }
            mayaForegroundService4.W0 = AbstractC5030if3.f(mayaForegroundService4.O, null, 0, new C4091f91(j, null, mayaForegroundService4), 3);
        }
        return ug2;
    }
}
