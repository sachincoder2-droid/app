package defpackage;

import android.os.Build;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class YO1 implements AutoCloseable {
    public final AtomicBoolean O;
    public final VO1 P;
    public final long Q;
    public final P63 R;
    public final LW1 S;

    public YO1(VO1 vo1, long j, P63 p63, boolean z) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.O = atomicBoolean;
        LW1 lw1 = Build.VERSION.SDK_INT >= 30 ? new LW1(new C7072qI(), 16) : new LW1(new C0675Gm0(23), 16);
        this.S = lw1;
        this.P = vo1;
        this.Q = j;
        this.R = p63;
        if (z) {
            atomicBoolean.set(true);
        } else {
            ((InterfaceC7339rI) lw1.P).d("stop");
        }
    }

    public final void c(final int i, final RuntimeException runtimeException) {
        ((InterfaceC7339rI) this.S.P).close();
        if (this.O.getAndSet(true)) {
            return;
        }
        final VO1 vo1 = this.P;
        synchronized (vo1.f) {
            try {
                if (!VO1.o(this, vo1.l) && !VO1.o(this, vo1.k)) {
                    Objects.toString(this.R);
                    return;
                }
                C6397nm c6397nm = null;
                switch (vo1.h.ordinal()) {
                    case 0:
                    case 3:
                        throw new IllegalStateException("Calling stop() while idling or initializing is invalid.");
                    case 1:
                    case 2:
                        Re3.f(null, VO1.o(this, vo1.l));
                        C6397nm c6397nm2 = vo1.l;
                        vo1.l = null;
                        vo1.w();
                        c6397nm = c6397nm2;
                        break;
                    case 4:
                    case 5:
                        vo1.z(UO1.U);
                        final long micros = TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
                        final C6397nm c6397nm3 = vo1.k;
                        vo1.c.execute(new Runnable() { // from class: LO1
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                vo1.D(c6397nm3, micros, i, (Exception) runtimeException);
                            }
                        });
                        break;
                    case 6:
                    case 7:
                        Re3.f(null, VO1.o(this, vo1.k));
                        break;
                }
                if (c6397nm != null) {
                    new RuntimeException("Recording was stopped before any data could be produced.", runtimeException);
                    vo1.i(c6397nm, 8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        c(0, null);
    }

    public final void finalize() throws Throwable {
        try {
            ((InterfaceC7339rI) this.S.P).a();
            c(10, new RuntimeException("Recording stopped due to being garbage collected."));
        } finally {
            super.finalize();
        }
    }
}
