package defpackage;

import java.io.Writer;

/* JADX INFO: renamed from: lR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5769lR0 extends Writer {
    public final StringBuilder O = new StringBuilder(128);

    public final void c() {
        StringBuilder sb = this.O;
        if (sb.length() > 0) {
            sb.toString();
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        c();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                c();
            } else {
                this.O.append(c);
            }
        }
    }
}
