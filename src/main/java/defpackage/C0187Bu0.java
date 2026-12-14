package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;
import java.util.List;

/* JADX INFO: renamed from: Bu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0187Bu0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0187Bu0(Context context, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0187Bu0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0187Bu0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        boolean z = HunterSttNative.INSTANCE.getAvailable() && C0083Au0.o.g(this.S);
        if (z) {
            C7191qj1.U = true;
        }
        return Boolean.valueOf(z);
    }
}
