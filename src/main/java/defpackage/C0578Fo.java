package defpackage;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: renamed from: Fo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0578Fo extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Uri U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0578Fo(Context context, Uri uri, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = uri;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0578Fo) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0578Fo c0578Fo = new C0578Fo(this.T, this.U, interfaceC4174fU);
        c0578Fo.S = obj;
        return c0578Fo;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        try {
            nu1 = AbstractC8765wc3.c(this.T, this.U);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
