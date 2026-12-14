package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: tw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8045tw0 extends AbstractC5572kh0 {
    public final /* synthetic */ int R = 1;
    public final Object S;

    public C8045tw0(InterfaceC1446Nx0 interfaceC1446Nx0) {
        super(interfaceC1446Nx0);
        this.S = new AtomicBoolean(false);
    }

    @Override // defpackage.AbstractC5572kh0, java.lang.AutoCloseable
    public void close() throws Exception {
        switch (this.R) {
            case 1:
                if (!((AtomicBoolean) this.S).getAndSet(true)) {
                    super.close();
                }
                break;
            default:
                super.close();
                break;
        }
    }

    public C8045tw0(InterfaceC1446Nx0 interfaceC1446Nx0, C8313uw0 c8313uw0) {
        super(interfaceC1446Nx0);
        this.S = new WeakReference(c8313uw0);
        c(new C7777sw0(this, 0));
    }
}
