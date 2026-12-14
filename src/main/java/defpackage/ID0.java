package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class ID0 extends VD0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater T = AtomicIntegerFieldUpdater.newUpdater(ID0.class, "_invoked$volatile");
    public final InterfaceC7584sC0 S;
    private volatile /* synthetic */ int _invoked$volatile;

    public ID0(InterfaceC7584sC0 interfaceC7584sC0) {
        this.S = interfaceC7584sC0;
    }

    @Override // defpackage.InterfaceC7584sC0
    public final void b(Throwable th) {
        if (T.compareAndSet(this, 0, 1)) {
            this.S.b(th);
        }
    }
}
