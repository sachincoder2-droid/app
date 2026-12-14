package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class G70 implements Runnable, Comparable, InterfaceC8062u00 {
    public long O;
    public int P = -1;
    private volatile Object _heap;

    public G70(long j) {
        this.O = j;
    }

    @Override // defpackage.InterfaceC8062u00
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                C2659Zo1 c2659Zo1 = E03.a;
                if (obj == c2659Zo1) {
                    return;
                }
                H70 h70 = obj instanceof H70 ? (H70) obj : null;
                if (h70 != null) {
                    synchronized (h70) {
                        if (b() != null) {
                            h70.b(this.P);
                        }
                    }
                }
                this._heap = c2659Zo1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C7047qB2 b() {
        Object obj = this._heap;
        if (obj instanceof C7047qB2) {
            return (C7047qB2) obj;
        }
        return null;
    }

    public final int c(long j, H70 h70, I70 i70) {
        synchronized (this) {
            if (this._heap == E03.a) {
                return 2;
            }
            synchronized (h70) {
                try {
                    G70[] g70Arr = h70.a;
                    G70 g70 = g70Arr != null ? g70Arr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = I70.T;
                    i70.getClass();
                    if (I70.V.get(i70) != 0) {
                        return 1;
                    }
                    if (g70 == null) {
                        h70.c = j;
                    } else {
                        long j2 = g70.O;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - h70.c > 0) {
                            h70.c = j;
                        }
                    }
                    long j3 = this.O;
                    long j4 = h70.c;
                    if (j3 - j4 < 0) {
                        this.O = j4;
                    }
                    h70.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.O - ((G70) obj).O;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void e(H70 h70) {
        if (this._heap == E03.a) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this._heap = h70;
    }

    public String toString() {
        return "Delayed[nanos=" + this.O + ']';
    }
}
