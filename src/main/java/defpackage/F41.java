package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class F41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ J7 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F41(MayaForegroundService mayaForegroundService, J7 j7, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = j7;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((F41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new F41(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        Gg3.i(obj);
        boolean z = this.S.o2;
        UG2 ug2 = UG2.a;
        if (!z && !this.S.e0) {
            MayaForegroundService mayaForegroundService = this.S;
            if (mayaForegroundService.P != null && mayaForegroundService.m3.length() != 0) {
                if (this.T == J7.S) {
                    File file = AbstractC3806e6.a;
                    String strP0 = AbstractC5868ln2.p0(80, this.U);
                    C8933xE1 c8933xE1 = C8933xE1.a;
                    AbstractC3806e6.c("AGENTIC stood down why=PLAN detail=" + strP0 + " plan=" + C8933xE1.h().i() + " - to Normal mode");
                    this.S.x1();
                    return ug2;
                }
                K7 k7 = K7.d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                k7.c = this.T;
                k7.b = jCurrentTimeMillis + k7.a;
                File file2 = AbstractC3806e6.a;
                AbstractC3806e6.c("AGENTIC stood down why=" + this.T + " detail=" + AbstractC5868ln2.p0(80, this.U) + " hold_min=15");
                int iOrdinal = this.T.ordinal();
                if (iOrdinal == 0) {
                    str = "LLM ki key ya model me dikkat hai — Settings → Voice engine me theek karo";
                } else if (iOrdinal == 1) {
                    str = "LLM server baar-baar fail ho raha hai";
                } else if (iOrdinal == 2) {
                    str = "speech-to-text nahi chal raha";
                } else if (iOrdinal == 3) {
                    str = "awaaz wala server nahi chal raha";
                } else {
                    if (iOrdinal != 4) {
                        throw new C6288nN();
                    }
                    str = "Agentic plan ne mana kar diya";
                }
                this.S.X2(new C3307cE(AbstractC6079mb1.e("[info] Advanced Agentic Mode abhi ruk gaya (", str, "). 15 minute normal mode chalega, phir ye dobara try hoga."), true, false));
                this.S.x1();
            }
        }
        return ug2;
    }
}
