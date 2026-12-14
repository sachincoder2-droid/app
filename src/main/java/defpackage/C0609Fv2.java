package defpackage;

import com.getmaya.android.tapsend.TapSendActivity;
import java.io.File;
import java.security.SecureRandom;

/* JADX INFO: renamed from: Fv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0609Fv2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1852Ru2 T;
    public final /* synthetic */ File U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0609Fv2(C1852Ru2 c1852Ru2, File file, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1852Ru2;
        this.U = file;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0609Fv2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0609Fv2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                SecureRandom secureRandom = C0713Gv2.a;
                AbstractC3946ed0.h(this.U);
                return UG2.a;
            }
            Gg3.i(obj);
            ZN1 zn1 = this.T.c;
            C0401Dv2 c0401Dv2 = new C0401Dv2(2, null);
            this.S = 1;
            if (AbstractC7301r83.e(zn1, c0401Dv2, this) == xu) {
                return xu;
            }
            AbstractC3946ed0.h(this.U);
        } catch (Throwable unused) {
        }
        ZN1 zn2 = TapSendActivity.p0;
        C0505Ev2 c0505Ev2 = new C0505Ev2(2, null);
        this.S = 2;
        if (AbstractC7301r83.e(zn2, c0505Ev2, this) == xu) {
            return xu;
        }
        SecureRandom secureRandom2 = C0713Gv2.a;
        return UG2.a;
    }
}
