package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* JADX INFO: renamed from: jM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5212jM {
    public int O;
    public int P;
    public int Q;
    public Object R;

    public AbstractC5212jM(int i) {
        switch (i) {
            case 2:
                if (C7781sx0.O == null) {
                    C7781sx0.O = new C7781sx0();
                }
                break;
            default:
                this.P = 100;
                this.Q = Reader.READ_DONE;
                break;
        }
    }

    public abstract long A();

    public abstract boolean B(int i);

    public int a(int i) {
        if (i < this.Q) {
            return ((ByteBuffer) this.R).getShort(this.P + i);
        }
        return 0;
    }

    public void b() {
        if (((FU0) this.R).V != this.Q) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract void c(int i);

    public abstract int d();

    public void e() {
        while (true) {
            int i = this.O;
            FU0 fu0 = (FU0) this.R;
            if (i >= fu0.T || fu0.Q[i] >= 0) {
                return;
            } else {
                this.O = i + 1;
            }
        }
    }

    public abstract boolean f();

    public abstract void h(int i);

    public boolean hasNext() {
        return this.O < ((FU0) this.R).T;
    }

    public abstract int i(int i);

    public abstract boolean j();

    public abstract C1745Qu k();

    public abstract double l();

    public abstract int m();

    public abstract int n();

    public abstract long o();

    public abstract float p();

    public abstract int q();

    public abstract long r();

    public void remove() {
        b();
        if (this.P == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        }
        FU0 fu0 = (FU0) this.R;
        fu0.c();
        fu0.j(this.P);
        this.P = -1;
        this.Q = fu0.V;
    }

    public abstract int s();

    public abstract long t();

    public abstract int u();

    public abstract long v();

    public abstract String w();

    public abstract String x();

    public abstract int y();

    public abstract int z();
}
