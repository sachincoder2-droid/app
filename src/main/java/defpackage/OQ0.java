package defpackage;

import android.location.Location;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class OQ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ QQ0 S;
    public final /* synthetic */ Location T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OQ0(QQ0 qq0, Location location, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = qq0;
        this.T = location;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((OQ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new OQ0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        AtomicBoolean atomicBoolean = QQ0.c;
        QQ0 qq0 = this.S;
        String strN = qq0.n(this.T);
        if (strN == null) {
            return null;
        }
        qq0.l(strN);
        return strN;
    }
}
