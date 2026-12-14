package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: Ft, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0598Ft extends InputStream {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC2469Xt P;

    public /* synthetic */ C0598Ft(InterfaceC2469Xt interfaceC2469Xt, int i) {
        this.O = i;
        this.P = interfaceC2469Xt;
    }

    private final void c() {
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        switch (this.O) {
            case 0:
                return (int) Math.min(((C0702Gt) this.P).P, Reader.READ_DONE);
            default:
                C3349cO1 c3349cO1 = (C3349cO1) this.P;
                if (c3349cO1.Q) {
                    throw new IOException("closed");
                }
                return (int) Math.min(c3349cO1.P.P, Reader.READ_DONE);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.O) {
            case 0:
                break;
            default:
                ((C3349cO1) this.P).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        switch (this.O) {
            case 0:
                C0702Gt c0702Gt = (C0702Gt) this.P;
                if (c0702Gt.P > 0) {
                    return c0702Gt.readByte() & 255;
                }
                return -1;
            default:
                C3349cO1 c3349cO1 = (C3349cO1) this.P;
                if (c3349cO1.Q) {
                    throw new IOException("closed");
                }
                C0702Gt c0702Gt2 = c3349cO1.P;
                if (c0702Gt2.P == 0 && c3349cO1.O.X(c0702Gt2, 8192L) == -1) {
                    return -1;
                }
                return c0702Gt2.readByte() & 255;
        }
    }

    public final String toString() {
        switch (this.O) {
            case 0:
                return ((C0702Gt) this.P) + ".inputStream()";
            default:
                return ((C3349cO1) this.P) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        switch (this.O) {
            case 0:
                return ((C0702Gt) this.P).C(bArr, i, i2);
            default:
                C3349cO1 c3349cO1 = (C3349cO1) this.P;
                if (!c3349cO1.Q) {
                    AbstractC0762Hi.i(bArr.length, i, i2);
                    C0702Gt c0702Gt = c3349cO1.P;
                    if (c0702Gt.P == 0 && c3349cO1.O.X(c0702Gt, 8192L) == -1) {
                        return -1;
                    }
                    return c0702Gt.C(bArr, i, i2);
                }
                throw new IOException("closed");
        }
    }
}
