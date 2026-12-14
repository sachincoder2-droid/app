package defpackage;

import java.io.OutputStream;

/* JADX INFO: renamed from: hM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4679hM0 extends OutputStream {
    public final /* synthetic */ int O;
    public long P;

    @Override // java.io.OutputStream
    public final void write(int i) {
        switch (this.O) {
            case 0:
                this.P++;
                break;
            case 1:
                this.P++;
                break;
            default:
                this.P++;
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.O) {
            case 0:
                this.P += (long) bArr.length;
                break;
            case 1:
                this.P += (long) bArr.length;
                break;
            default:
                this.P += (long) bArr.length;
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3;
        int length;
        int i4;
        int length2;
        int i5;
        switch (this.O) {
            case 0:
                if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0) {
                    this.P += (long) i2;
                    return;
                }
                throw new IndexOutOfBoundsException();
            case 1:
                if (i >= 0 && i <= (length = bArr.length) && i2 >= 0 && (i4 = i + i2) <= length && i4 >= 0) {
                    this.P += (long) i2;
                    return;
                }
                throw new IndexOutOfBoundsException();
            default:
                if (i >= 0 && i <= (length2 = bArr.length) && i2 >= 0 && (i5 = i + i2) <= length2 && i5 >= 0) {
                    this.P += (long) i2;
                    return;
                }
                throw new IndexOutOfBoundsException();
        }
    }
}
