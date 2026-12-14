package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: Un1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2135Un1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2135Un1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C2135Un1 c2135Un1 = (C2135Un1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c2135Un1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2135Un1(interfaceC4174fU, this.T, this.U, this.V, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        if (((Boolean) this.T.getValue()).booleanValue()) {
            this.U.setValue(Boolean.TRUE);
            GD0 gd0 = MayaForegroundService.T5;
            GD0.e(this.S);
        } else {
            this.V.setValue(Boolean.TRUE);
        }
        return UG2.a;
    }
}
