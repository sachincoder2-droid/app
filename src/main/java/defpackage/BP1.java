package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Collections;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class BP1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ EnumC2778aF1 T;
    public final /* synthetic */ IP1 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BP1(EnumC2778aF1 enumC2778aF1, IP1 ip1, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = enumC2778aF1;
        this.U = ip1;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BP1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BP1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            File file = AbstractC3806e6.a;
            EnumC2778aF1 enumC2778aF1 = this.T;
            String lowerCase = enumC2778aF1.name().toLowerCase(Locale.ROOT);
            IP1 ip1 = this.U;
            AbstractC3806e6.c("SOCIAL reel editor-only " + lowerCase + " mime=" + ip1.c);
            ZP1 zp1 = new ZP1(this.V.getApplicationContext(), Collections.singletonList(enumC2778aF1), ip1);
            C8977xP1 c8977xP1 = C8977xP1.h;
            C8977xP1 c8977xP1E = Zf3.e(enumC2778aF1);
            this.S = 1;
            obj = zp1.e(c8977xP1E, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
