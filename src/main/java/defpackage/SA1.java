package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class SA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5434kA1 S;
    public final /* synthetic */ Uri T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SA1(C5434kA1 c5434kA1, Uri uri, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5434kA1;
        this.T = uri;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((SA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new SA1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return this.S.k(this.T);
    }
}
