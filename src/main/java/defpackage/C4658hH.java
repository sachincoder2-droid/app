package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: hH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4658hH implements AutoCloseable {
    public final C5166jA1 O;
    public InputStream P;
    public long Q;

    public C4658hH(C5166jA1 c5166jA1) {
        this.O = c5166jA1;
    }

    public final byte[] c(int i, long j) {
        try {
            InputStream inputStream = this.P;
            if (inputStream == null || j < this.Q) {
                if (inputStream != null) {
                    inputStream.close();
                }
                C5166jA1 c5166jA1 = this.O;
                InputStream inputStreamY = ((C5434kA1) c5166jA1.e).y((KA1) c5166jA1.d);
                if (inputStreamY == null) {
                    throw new IOException("source gone");
                }
                this.P = inputStreamY;
                this.Q = 0L;
            }
            InputStream inputStream2 = this.P;
            while (true) {
                long j2 = this.Q;
                if (j2 >= j) {
                    byte[] bArr = new byte[i];
                    int i2 = 0;
                    while (i2 < i) {
                        int i3 = inputStream2.read(bArr, i2, i - i2);
                        if (i3 < 0) {
                            break;
                        }
                        i2 += i3;
                    }
                    this.Q += (long) i2;
                    if (i2 == i) {
                        return bArr;
                    }
                    return null;
                }
                long jSkip = inputStream2.skip(j - j2);
                if (jSkip > 0) {
                    this.Q += jSkip;
                } else {
                    if (inputStream2.read() < 0) {
                        return null;
                    }
                    this.Q++;
                }
            }
        } catch (IOException | SecurityException unused) {
            return null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        try {
            InputStream inputStream = this.P;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable unused) {
        }
        this.P = null;
    }
}
