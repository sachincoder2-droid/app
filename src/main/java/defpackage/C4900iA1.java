package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: iA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4900iA1 extends FilterInputStream {
    public final /* synthetic */ C5498kQ1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4900iA1(InputStream inputStream, C5498kQ1 c5498kQ1) {
        super(inputStream);
        this.O = c5498kQ1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = super.read(bArr, i, i2);
        if (i3 > 0) {
            this.O.O += (long) i3;
        }
        return i3;
    }
}
