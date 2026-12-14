package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Hs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0803Hs0 extends AbstractC0595Fs0 {
    public final C5354jt0 R;
    public long S;
    public boolean T;
    public final /* synthetic */ C5561kf U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0803Hs0(C5561kf c5561kf, C5354jt0 c5354jt0) {
        super(c5561kf);
        this.U = c5561kf;
        this.R = c5354jt0;
        this.S = -1L;
        this.T = true;
    }

    @Override // defpackage.AbstractC0595Fs0, defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount < 0: ").toString());
        }
        if (!(!this.P)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!this.T) {
            return -1L;
        }
        long j2 = this.S;
        C5561kf c5561kf = this.U;
        if (j2 == 0 || j2 == -1) {
            if (j2 != -1) {
                ((InterfaceC2469Xt) c5561kf.d).B();
            }
            try {
                this.S = ((InterfaceC2469Xt) c5561kf.d).p0();
                String string = AbstractC5868ln2.s0(((InterfaceC2469Xt) c5561kf.d).B()).toString();
                if (this.S < 0 || (string.length() > 0 && !AbstractC8011tn2.u(string, ";", false))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.S + string + '\"');
                }
                if (this.S == 0) {
                    this.T = false;
                    AbstractC4552gt0.b(((C4273fq1) c5561kf.b).X, this.R, ((C1704Qj2) c5561kf.f).f());
                    c();
                }
                if (!this.T) {
                    return -1L;
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }
        long jX = super.X(c0702Gt, Math.min(j, this.S));
        if (jX != -1) {
            this.S -= jX;
            return jX;
        }
        ((C5490kO1) c5561kf.c).k();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        c();
        throw protocolException;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zU;
        if (this.P) {
            return;
        }
        if (this.T) {
            try {
                zU = AbstractC5471kJ2.u(this, 100, TimeUnit.MILLISECONDS);
            } catch (IOException unused) {
                zU = false;
            }
            if (!zU) {
                ((C5490kO1) this.U.c).k();
                c();
            }
        }
        this.P = true;
    }
}
