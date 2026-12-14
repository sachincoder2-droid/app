package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: Pi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1594Pi0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1594Pi0(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1594Pi0 c1594Pi0 = (C1594Pi0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1594Pi0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1594Pi0 c1594Pi0 = new C1594Pi0(interfaceC4174fU, this.T, this.U);
        c1594Pi0.S = obj;
        return c1594Pi0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        String str = this.U;
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.b(this.T);
            AbstractC3806e6.c(str);
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
