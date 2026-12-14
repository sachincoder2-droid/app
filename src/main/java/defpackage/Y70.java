package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes2.dex */
public final class Y70 extends AbstractC6108mh0 {
    public final long P;
    public long Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public final /* synthetic */ Z70 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y70(Z70 z70, InterfaceC6656oj2 interfaceC6656oj2, long j) {
        super(interfaceC6656oj2);
        this.U = z70;
        this.P = j;
        this.R = true;
        if (j == 0) {
            c(null);
        }
    }

    @Override // defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) throws IOException {
        if (!(!this.T)) {
            throw new IllegalStateException("closed".toString());
        }
        try {
            long jX = this.O.X(c0702Gt, j);
            if (this.R) {
                this.R = false;
                ((C8289uq0) this.U.e).getClass();
            }
            if (jX == -1) {
                c(null);
                return -1L;
            }
            long j2 = this.Q + jX;
            long j3 = this.P;
            if (j3 == -1 || j2 <= j3) {
                this.Q = j2;
                if (j2 == j3) {
                    c(null);
                }
                return jX;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            throw c(e);
        }
    }

    public final IOException c(IOException iOException) {
        if (this.S) {
            return iOException;
        }
        this.S = true;
        Z70 z70 = this.U;
        if (iOException == null && this.R) {
            this.R = false;
            ((C8289uq0) z70.e).getClass();
        }
        return z70.a(true, false, iOException);
    }

    @Override // defpackage.AbstractC6108mh0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.T) {
            return;
        }
        this.T = true;
        try {
            super.close();
            c(null);
        } catch (IOException e) {
            throw c(e);
        }
    }
}
