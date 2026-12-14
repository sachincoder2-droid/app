package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;
import java.util.List;

/* JADX INFO: renamed from: Qn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1719Qn1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1719Qn1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1719Qn1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1719Qn1(interfaceC4174fU, this.T, this.S);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Context context = this.S;
        boolean z = false;
        if (AbstractC1123Ku0.g((List) this.T.getValue())) {
            if (C7191qj1.U) {
                z = true;
            } else {
                boolean z2 = HunterSttNative.INSTANCE.getAvailable() && C0083Au0.o.g(context);
                if (z2) {
                    C7191qj1.U = true;
                }
                if (z2) {
                    z = true;
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
