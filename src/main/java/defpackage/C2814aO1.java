package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: aO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2814aO1 extends OutputStream {
    public final /* synthetic */ C3082bO1 O;

    public C2814aO1(C3082bO1 c3082bO1) {
        this.O = c3082bO1;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.O.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        C3082bO1 c3082bO1 = this.O;
        if (c3082bO1.Q) {
            return;
        }
        c3082bO1.flush();
    }

    public final String toString() {
        return this.O + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        C3082bO1 c3082bO1 = this.O;
        if (c3082bO1.Q) {
            throw new IOException("closed");
        }
        c3082bO1.P.f0((byte) i);
        c3082bO1.T();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        C3082bO1 c3082bO1 = this.O;
        if (!c3082bO1.Q) {
            c3082bO1.P.c0(bArr, i, i2);
            c3082bO1.T();
            return;
        }
        throw new IOException("closed");
    }
}
