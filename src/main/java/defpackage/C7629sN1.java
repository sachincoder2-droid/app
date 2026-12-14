package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: sN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7629sN1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ List T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7629sN1(Context context, List list, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = list;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7629sN1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7629sN1(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        boolean z = this.T.size() > 1;
        Context context = this.S;
        return AbstractC6637of3.b(context.getPackageName(), Ki3.x(context, this.U, z));
    }
}
