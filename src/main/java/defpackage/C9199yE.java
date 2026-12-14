package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: yE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9199yE extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9199yE(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C9199yE c9199yE = (C9199yE) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c9199yE.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9199yE(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C9126xy1 c9126xy1 = AbstractC8931xE.a;
        Context context = this.S;
        AbstractC8931xE.a(context);
        C7190qj0 c7190qj0 = C7190qj0.a;
        C7190qj0.a(context);
        return UG2.a;
    }
}
