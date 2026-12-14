package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: kX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5527kX2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5527kX2(InterfaceC4174fU interfaceC4174fU, Context context, boolean z) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5527kX2 c5527kX2 = (C5527kX2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5527kX2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5527kX2 c5527kX2 = new C5527kX2(interfaceC4174fU, this.T, this.U);
        c5527kX2.S = obj;
        return c5527kX2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            C2203Ve1 c2203Ve1E = C2203Ve1.o.e(this.T);
            c2203Ve1E.a.getSharedPreferences("memory_v3", 0).edit().putBoolean("auto_extract", this.U).apply();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
