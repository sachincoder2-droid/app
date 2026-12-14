package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class A51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ C0835Ia0 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A51(MayaForegroundService mayaForegroundService, C0835Ia0 c0835Ia0, String str, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
        this.V = c0835Ia0;
        this.W = str;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((A51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        A51 a51 = new A51(this.U, this.V, this.W, this.X, interfaceC4174fU);
        a51.T = obj;
        return a51;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:25:0x0097  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        Object nu1;
        WU wu;
        C8068u11 c8068u11;
        MayaForegroundService mayaForegroundService;
        String str;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            if (i != 0) {
                if (i == 1) {
                    wu = (WU) this.T;
                    Gg3.i(obj);
                } else {
                    if (i == 2) {
                        Gg3.i(obj);
                        c8068u11 = (C8068u11) obj;
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("HELLO check stage=" + c8068u11.a);
                        if (c8068u11.a == EnumC1651Pw1.R) {
                            this.V.a.edit().putString("hello_day", this.W).apply();
                            if (this.V.a.getBoolean("hello_talk", true)) {
                                mayaForegroundService = this.U;
                                if (mayaForegroundService.P != null && !mayaForegroundService.n2()) {
                                    MayaForegroundService mayaForegroundService2 = this.U;
                                    int i2 = this.X;
                                    if (4 <= i2 && i2 < 12) {
                                        str = "subah";
                                    } else if (12 > i2 || i2 >= 17) {
                                        str = (17 > i2 || i2 >= 21) ? "raat" : "shaam";
                                    } else {
                                        str = "dopahar";
                                    }
                                    mayaForegroundService2.b3 = AbstractC6079mb1.e("[SYSTEM EVENT — Boss ne nahi bheja] Boss ne aaj pehli baar phone unlock kiya aur front camera ne unka chehra pehchana. Unhe naam se pyaar se ", str, " ka greeting do — ek-do chhoti line, jaise dost din shuru hone pe bolti hai. Tool mat chalao, sirf bolo, fir sun-ne lago.");
                                    MayaForegroundService.G3(this.U, false, false, 3);
                                }
                            }
                            S72 s72D = S72.g.d(this.U.getApplicationContext());
                            this.T = null;
                            this.S = 3;
                            obj = AbstractC7301r83.d(s72D.f, this);
                            if (obj == xu) {
                                return xu;
                            }
                        }
                        return ug2;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                nu1 = ((C4205fb1) obj).h;
                if (nu1 instanceof NU1) {
                    nu1 = "";
                }
                MayaForegroundService mayaForegroundService3 = this.U;
                GD0 gd0 = MayaForegroundService.T5;
                P70 p70M2 = mayaForegroundService3.m2();
                C0985Jl2 c0985Jl2 = AbstractC6128ml2.a;
                C5592kl2 c5592kl2D = AbstractC6128ml2.d(this.X, (String) nu1);
                p70M2.getClass();
                p70M2.f(Collections.singletonList(c5592kl2D), 4000L);
                return ug2;
            }
            Gg3.i(obj);
            wu = (WU) this.T;
            this.T = wu;
            this.S = 1;
            if (R03.b(1200L, this) == xu) {
                return xu;
            }
            MayaForegroundService mayaForegroundService4 = this.U;
            this.T = wu;
            this.S = 2;
            GD0 gd1 = MayaForegroundService.T5;
            obj = mayaForegroundService4.R2("Maya · good morning", false, 7000L, this);
            if (obj == xu) {
                return xu;
            }
            c8068u11 = (C8068u11) obj;
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("HELLO check stage=" + c8068u11.a);
            if (c8068u11.a == EnumC1651Pw1.R) {
                this.V.a.edit().putString("hello_day", this.W).apply();
                if (this.V.a.getBoolean("hello_talk", true)) {
                    mayaForegroundService = this.U;
                    if (mayaForegroundService.P != null) {
                    }
                }
                S72 s72D2 = S72.g.d(this.U.getApplicationContext());
                this.T = null;
                this.S = 3;
                obj = AbstractC7301r83.d(s72D2.f, this);
                if (obj == xu) {
                    return xu;
                }
                nu1 = ((C4205fb1) obj).h;
                if (nu1 instanceof NU1) {
                    nu1 = "";
                }
                MayaForegroundService mayaForegroundService5 = this.U;
                GD0 gd2 = MayaForegroundService.T5;
                P70 p70M3 = mayaForegroundService5.m2();
                C0985Jl2 c0985Jl3 = AbstractC6128ml2.a;
                C5592kl2 c5592kl2D2 = AbstractC6128ml2.d(this.X, (String) nu1);
                p70M3.getClass();
                p70M3.f(Collections.singletonList(c5592kl2D2), 4000L);
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return ug2;
    }
}
