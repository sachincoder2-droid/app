package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: fv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4293fv1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C4561gv1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4293fv1(C4561gv1 c4561gv1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c4561gv1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4293fv1 c4293fv1 = (C4293fv1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4293fv1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4293fv1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C4561gv1 c4561gv1 = this.S;
        Gg3.i(obj);
        while (true) {
            try {
                String strV = c4561gv1.v(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                if (strV.length() == 0) {
                    break;
                }
                c4561gv1.x(strV);
            } catch (Throwable th) {
                ((AtomicBoolean) c4561gv1.e).set(false);
                if (!((ConcurrentLinkedQueue) c4561gv1.c).isEmpty()) {
                    c4561gv1.i();
                }
                throw th;
            }
        }
        ((AtomicBoolean) c4561gv1.e).set(false);
        if (!((ConcurrentLinkedQueue) c4561gv1.c).isEmpty()) {
            c4561gv1.i();
        }
        return UG2.a;
    }
}
