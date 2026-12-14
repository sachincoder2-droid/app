package defpackage;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: renamed from: q80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7031q80 extends MediaDataSource {
    public long O;
    public final /* synthetic */ C7298r80 P;

    public C7031q80(C7298r80 c7298r80) {
        this.P = c7298r80;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j2 = this.O;
            C7298r80 c7298r80 = this.P;
            if (j2 != j) {
                if (j2 >= 0 && j >= j2 + ((long) c7298r80.O.available())) {
                    return -1;
                }
                c7298r80.c(j);
                this.O = j;
            }
            if (i2 > c7298r80.O.available()) {
                i2 = c7298r80.O.available();
            }
            int i3 = c7298r80.read(bArr, i, i2);
            if (i3 >= 0) {
                this.O += (long) i3;
                return i3;
            }
        } catch (IOException unused) {
        }
        this.O = -1L;
        return -1;
    }
}
