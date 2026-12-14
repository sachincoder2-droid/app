package defpackage;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class ZK2 extends AbstractC4839hy {
    public boolean a = true;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ C3229bx c;
    public final /* synthetic */ C5946m52 d;

    public ZK2(AtomicBoolean atomicBoolean, C3229bx c3229bx, C5946m52 c5946m52) {
        this.b = atomicBoolean;
        this.c = c3229bx;
        this.d = c5946m52;
    }

    @Override // defpackage.AbstractC4839hy
    public final void b(InterfaceC5909ly interfaceC5909ly) {
        Object obj;
        if (this.a) {
            this.a = false;
            interfaceC5909ly.d();
            SystemClock.uptimeMillis();
            SystemClock.elapsedRealtime();
        }
        AtomicBoolean atomicBoolean = this.b;
        if (atomicBoolean.get() || (obj = interfaceC5909ly.c().a.get("androidx.camera.video.VideoCapture.streamUpdate")) == null) {
            return;
        }
        int iIntValue = ((Integer) obj).intValue();
        C3229bx c3229bx = this.c;
        if (iIntValue == c3229bx.hashCode() && c3229bx.b(null) && !atomicBoolean.getAndSet(true)) {
            AbstractC3162bg3.g().execute(new PO1(12, this, this.d));
        }
    }
}
