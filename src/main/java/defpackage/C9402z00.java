package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: z00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C9402z00 extends AbstractC2706a0 {
    public final Iterator Q;
    public final InterfaceC0139Bi0 R;
    public final HashSet S;

    public C9402z00(Iterator it) {
        C5395k22 c5395k22 = C5395k22.Z;
        this.Q = it;
        this.R = c5395k22;
        this.S = new HashSet();
    }

    @Override // defpackage.AbstractC2706a0
    public final void a() {
        Object next;
        do {
            Iterator it = this.Q;
            if (!it.hasNext()) {
                this.O = 3;
                return;
            } else {
                next = it.next();
            }
        } while (!this.S.add(this.R.k(next)));
        this.P = next;
        this.O = 1;
    }
}
