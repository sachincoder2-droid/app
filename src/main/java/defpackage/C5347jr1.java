package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: jr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5347jr1 {
    public byte[] a = new byte[8192];
    public int b;

    public void a(byte[] bArr, int i, int i2) {
        if (i2 <= 0) {
            return;
        }
        int i3 = this.b;
        int i4 = i3 + i2;
        byte[] bArr2 = this.a;
        if (i4 > bArr2.length) {
            this.a = Arrays.copyOf(bArr2, Math.max(bArr2.length * 2, i3 + i2));
        }
        System.arraycopy(bArr, i, this.a, this.b, i2);
        this.b += i2;
    }
}
