package defpackage;

import android.util.Log;
import android.util.Size;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class SX {
    public static final Size k = new Size(0, 0);
    public static final AtomicInteger l = new AtomicInteger(0);
    public static final AtomicInteger m = new AtomicInteger(0);
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public C3229bx d;
    public final C4031ex e;
    public C3229bx f;
    public final C4031ex g;
    public final Size h;
    public final int i;
    public Class j;

    public SX(Size size, int i) {
        this.h = size;
        this.i = i;
        final int i2 = 0;
        C4031ex c4031exI = Kf3.i(new InterfaceC3496cx(this) { // from class: PX
            public final /* synthetic */ SX P;

            {
                this.P = this;
            }

            @Override // defpackage.InterfaceC3496cx
            public final Object s(C3229bx c3229bx) {
                switch (i2) {
                    case 0:
                        SX sx = this.P;
                        synchronized (sx.a) {
                            sx.d = c3229bx;
                            break;
                        }
                        return "DeferrableSurface-termination(" + sx + ")";
                    default:
                        SX sx2 = this.P;
                        synchronized (sx2.a) {
                            sx2.f = c3229bx;
                            break;
                        }
                        return "DeferrableSurface-close(" + sx2 + ")";
                }
            }
        });
        this.e = c4031exI;
        final int i3 = 1;
        this.g = Kf3.i(new InterfaceC3496cx(this) { // from class: PX
            public final /* synthetic */ SX P;

            {
                this.P = this;
            }

            @Override // defpackage.InterfaceC3496cx
            public final Object s(C3229bx c3229bx) {
                switch (i3) {
                    case 0:
                        SX sx = this.P;
                        synchronized (sx.a) {
                            sx.d = c3229bx;
                            break;
                        }
                        return "DeferrableSurface-termination(" + sx + ")";
                    default:
                        SX sx2 = this.P;
                        synchronized (sx2.a) {
                            sx2.f = c3229bx;
                            break;
                        }
                        return "DeferrableSurface-close(" + sx2 + ")";
                }
            }
        });
        if (AbstractC5045ii3.a(3, "DeferrableSurface")) {
            m.incrementAndGet();
            l.get();
            toString();
            c4031exI.P.a(new QX(this, Log.getStackTraceString(new Exception())), AbstractC3162bg3.b());
        }
    }

    public final void a() {
        C3229bx c3229bx;
        synchronized (this.a) {
            try {
                if (this.c) {
                    c3229bx = null;
                } else {
                    this.c = true;
                    this.f.b(null);
                    if (this.b == 0) {
                        c3229bx = this.d;
                        this.d = null;
                    } else {
                        c3229bx = null;
                    }
                    if (AbstractC5045ii3.a(3, "DeferrableSurface")) {
                        toString();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c3229bx != null) {
            c3229bx.b(null);
        }
    }

    public final void b() {
        C3229bx c3229bx;
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i2 = i - 1;
                this.b = i2;
                if (i2 == 0 && this.c) {
                    c3229bx = this.d;
                    this.d = null;
                } else {
                    c3229bx = null;
                }
                if (AbstractC5045ii3.a(3, "DeferrableSurface")) {
                    toString();
                    if (this.b == 0) {
                        m.get();
                        l.decrementAndGet();
                        toString();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c3229bx != null) {
            c3229bx.b(null);
        }
    }

    public final InterfaceFutureC7364rO0 c() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return new C0831Hz0(new RX(this, "DeferrableSurface already closed."), 1);
                }
                return e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0 && this.c) {
                    throw new RX(this, "Cannot begin use on a closed surface.");
                }
                this.b = i + 1;
                if (AbstractC5045ii3.a(3, "DeferrableSurface")) {
                    if (this.b == 1) {
                        m.get();
                        l.incrementAndGet();
                        toString();
                    }
                    toString();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract InterfaceFutureC7364rO0 e();
}
