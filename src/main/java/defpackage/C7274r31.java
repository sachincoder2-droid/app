package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: r31, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7274r31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ C1404Nm2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7274r31(Context context, C1404Nm2 c1404Nm2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = c1404Nm2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7274r31) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7274r31(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        String str = this.T.a;
        Context context = this.S;
        List listE = AbstractC2983b13.e(context, str);
        C5582kj0 c5582kj0 = C5582kj0.a;
        return new C5911ly1(listE, new Integer(C5582kj0.d(context)));
    }
}
