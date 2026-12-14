package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes2.dex */
public final class X70 implements InterfaceC1564Pa2 {
    public final InterfaceC1564Pa2 O;
    public final long P;
    public boolean Q;
    public long R;
    public boolean S;
    public final /* synthetic */ Z70 T;

    public X70(Z70 z70, InterfaceC1564Pa2 interfaceC1564Pa2, long j) {
        this.T = z70;
        this.O = interfaceC1564Pa2;
        this.P = j;
    }

    public final void c() {
        this.O.close();
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.S) {
            return;
        }
        this.S = true;
        long j = this.P;
        if (j != -1 && this.R != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            c();
            d(null);
        } catch (IOException e) {
            throw d(e);
        }
    }

    public final IOException d(IOException iOException) {
        if (this.Q) {
            return iOException;
        }
        this.Q = true;
        return this.T.a(false, true, iOException);
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final PB2 f() {
        return this.O.f();
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Flushable
    public final void flush() throws IOException {
        try {
            g();
        } catch (IOException e) {
            throw d(e);
        }
    }

    public final void g() {
        this.O.flush();
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final void j(C0702Gt c0702Gt, long j) throws IOException {
        if (!(!this.S)) {
            throw new IllegalStateException("closed".toString());
        }
        long j2 = this.P;
        if (j2 != -1 && this.R + j > j2) {
            StringBuilder sbA = AbstractC2868ab2.a(j2, "expected ", " bytes but received ");
            sbA.append(this.R + j);
            throw new ProtocolException(sbA.toString());
        }
        try {
            this.O.j(c0702Gt, j);
            this.R += j;
        } catch (IOException e) {
            throw d(e);
        }
    }

    public final String toString() {
        return X70.class.getSimpleName() + '(' + this.O + ')';
    }
}
