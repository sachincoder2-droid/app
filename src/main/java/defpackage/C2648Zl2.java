package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Zl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2648Zl2 extends AbstractC9133y0 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.AbstractC9133y0
    public final boolean a(AbstractC8865x0 abstractC8865x0) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(U63.a);
        return true;
    }

    @Override // defpackage.AbstractC9133y0
    public final InterfaceC4174fU[] b(AbstractC8865x0 abstractC8865x0) {
        this.a.set(null);
        return XV.a;
    }
}
