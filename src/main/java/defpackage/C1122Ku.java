package defpackage;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: Ku, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1122Ku extends FilterOutputStream {
    public final /* synthetic */ int O;
    public final OutputStream P;
    public ByteOrder Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1122Ku(OutputStream outputStream, ByteOrder byteOrder, int i) {
        super(outputStream);
        this.O = i;
        this.P = outputStream;
        this.Q = byteOrder;
    }

    public void c(int i) throws IOException {
        this.P.write(i);
    }

    public final void d(int i) throws IOException {
        switch (this.O) {
            case 0:
                ByteOrder byteOrder = this.Q;
                ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                OutputStream outputStream = this.P;
                if (byteOrder == byteOrder2) {
                    outputStream.write(i & 255);
                    outputStream.write((i >>> 8) & 255);
                    outputStream.write((i >>> 16) & 255);
                    outputStream.write((i >>> 24) & 255);
                } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                    outputStream.write((i >>> 24) & 255);
                    outputStream.write((i >>> 16) & 255);
                    outputStream.write((i >>> 8) & 255);
                    outputStream.write(i & 255);
                }
                break;
            default:
                ByteOrder byteOrder3 = this.Q;
                ByteOrder byteOrder4 = ByteOrder.LITTLE_ENDIAN;
                OutputStream outputStream2 = this.P;
                if (byteOrder3 == byteOrder4) {
                    outputStream2.write(i & 255);
                    outputStream2.write((i >>> 8) & 255);
                    outputStream2.write((i >>> 16) & 255);
                    outputStream2.write((i >>> 24) & 255);
                } else if (byteOrder3 == ByteOrder.BIG_ENDIAN) {
                    outputStream2.write((i >>> 24) & 255);
                    outputStream2.write((i >>> 16) & 255);
                    outputStream2.write((i >>> 8) & 255);
                    outputStream2.write(i & 255);
                }
                break;
        }
    }

    public final void g(short s) throws IOException {
        switch (this.O) {
            case 0:
                ByteOrder byteOrder = this.Q;
                ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                OutputStream outputStream = this.P;
                if (byteOrder == byteOrder2) {
                    outputStream.write(s & 255);
                    outputStream.write((s >>> 8) & 255);
                } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                    outputStream.write((s >>> 8) & 255);
                    outputStream.write(s & 255);
                }
                break;
            default:
                ByteOrder byteOrder3 = this.Q;
                ByteOrder byteOrder4 = ByteOrder.LITTLE_ENDIAN;
                OutputStream outputStream2 = this.P;
                if (byteOrder3 == byteOrder4) {
                    outputStream2.write(s & 255);
                    outputStream2.write((s >>> 8) & 255);
                } else if (byteOrder3 == ByteOrder.BIG_ENDIAN) {
                    outputStream2.write((s >>> 8) & 255);
                    outputStream2.write(s & 255);
                }
                break;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        switch (this.O) {
            case 0:
                this.P.write(bArr);
                break;
            default:
                this.P.write(bArr);
                break;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        switch (this.O) {
            case 0:
                this.P.write(bArr, i, i2);
                break;
            default:
                this.P.write(bArr, i, i2);
                break;
        }
    }
}
