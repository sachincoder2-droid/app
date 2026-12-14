package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ME0 extends OE0 {
    public static final LE0 Z = new LE0();
    public static final GE0 a0 = new GE0("closed");
    public final ArrayList W;
    public String X;
    public BE0 Y;

    public ME0() {
        super(Z);
        this.W = new ArrayList();
        this.Y = DE0.O;
    }

    @Override // defpackage.OE0
    public final void C(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.W.isEmpty() || this.X != null) {
            throw new IllegalStateException();
        }
        if (!(f0() instanceof EE0)) {
            throw new IllegalStateException();
        }
        this.X = str;
    }

    @Override // defpackage.OE0
    public final OE0 F() {
        g0(DE0.O);
        return this;
    }

    @Override // defpackage.OE0
    public final void O(long j) {
        g0(new GE0(Long.valueOf(j)));
    }

    @Override // defpackage.OE0
    public final void Q(Boolean bool) {
        if (bool == null) {
            g0(DE0.O);
        } else {
            g0(new GE0(bool));
        }
    }

    @Override // defpackage.OE0
    public final void U(Number number) {
        if (number == null) {
            g0(DE0.O);
            return;
        }
        if (!this.S) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        g0(new GE0(number));
    }

    @Override // defpackage.OE0
    public final void V(String str) {
        if (str == null) {
            g0(DE0.O);
        } else {
            g0(new GE0(str));
        }
    }

    @Override // defpackage.OE0
    public final void W(boolean z) {
        g0(new GE0(Boolean.valueOf(z)));
    }

    @Override // defpackage.OE0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.W;
        if (!arrayList.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList.add(a0);
    }

    @Override // defpackage.OE0
    public final void d() {
        C8664wE0 c8664wE0 = new C8664wE0();
        g0(c8664wE0);
        this.W.add(c8664wE0);
    }

    public final BE0 f0() {
        return (BE0) AbstractC1329Mu.d(this.W, 1);
    }

    @Override // defpackage.OE0, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.OE0
    public final void g() {
        EE0 ee0 = new EE0();
        g0(ee0);
        this.W.add(ee0);
    }

    public final void g0(BE0 be0) {
        if (this.X != null) {
            if (!(be0 instanceof DE0) || this.U) {
                ((EE0) f0()).m(this.X, be0);
            }
            this.X = null;
            return;
        }
        if (this.W.isEmpty()) {
            this.Y = be0;
            return;
        }
        BE0 be0F0 = f0();
        if (!(be0F0 instanceof C8664wE0)) {
            throw new IllegalStateException();
        }
        ((C8664wE0) be0F0).m(be0);
    }

    @Override // defpackage.OE0
    public final void w() {
        ArrayList arrayList = this.W;
        if (arrayList.isEmpty() || this.X != null) {
            throw new IllegalStateException();
        }
        if (!(f0() instanceof C8664wE0)) {
            throw new IllegalStateException();
        }
        NK.k(arrayList, 1);
    }

    @Override // defpackage.OE0
    public final void y() {
        ArrayList arrayList = this.W;
        if (arrayList.isEmpty() || this.X != null) {
            throw new IllegalStateException();
        }
        if (!(f0() instanceof EE0)) {
            throw new IllegalStateException();
        }
        NK.k(arrayList, 1);
    }
}
