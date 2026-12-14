package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: n92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6234n92 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ List S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6234n92(ArrayList arrayList, boolean z, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = arrayList;
        this.T = z;
        this.U = context;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6234n92 c6234n92 = (C6234n92) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6234n92.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6234n92((ArrayList) this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        if (this.S.isEmpty() && this.T) {
            InterfaceC6123mk1 interfaceC6123mk1 = this.V;
            if (!((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                interfaceC6123mk1.setValue(Boolean.TRUE);
                C2544Yl2 c2544Yl2 = C9106xt1.a;
                C9106xt1.a(this.U, EnumC9642zt1.T, 0, null, 12);
            }
        }
        return UG2.a;
    }
}
