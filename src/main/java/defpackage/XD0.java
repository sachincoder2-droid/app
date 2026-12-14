package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public class XD0 extends C5181jE0 implements InterfaceC4950iN {
    public final boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:27:0x0043  */
    public XD0(SD0 sd0) {
        super(true);
        boolean z = true;
        c0(sd0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5181jE0.P;
        XG xg = (XG) atomicReferenceFieldUpdater.get(this);
        YG yg = xg instanceof YG ? (YG) xg : null;
        if (yg == null) {
            z = false;
            break;
        }
        C5181jE0 c5181jE0 = yg.R;
        c5181jE0 = c5181jE0 == null ? null : c5181jE0;
        if (c5181jE0 == null) {
            z = false;
            break;
        }
        while (!c5181jE0.T()) {
            XG xg2 = (XG) atomicReferenceFieldUpdater.get(c5181jE0);
            YG yg2 = xg2 instanceof YG ? (YG) xg2 : null;
            if (yg2 != null) {
                c5181jE0 = yg2.R;
                if (c5181jE0 == null) {
                    c5181jE0 = null;
                }
                if (c5181jE0 == null) {
                }
            }
            z = false;
        }
        this.Q = z;
    }

    @Override // defpackage.C5181jE0
    public final boolean T() {
        return this.Q;
    }

    @Override // defpackage.C5181jE0
    public final boolean X() {
        return true;
    }
}
