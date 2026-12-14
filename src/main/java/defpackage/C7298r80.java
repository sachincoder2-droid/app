package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: r80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7298r80 extends InputStream implements DataInput {
    public static final ByteOrder S = ByteOrder.LITTLE_ENDIAN;
    public static final ByteOrder T = ByteOrder.BIG_ENDIAN;
    public final DataInputStream O;
    public ByteOrder P;
    public final int Q;
    public int R;

    public C7298r80(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.O.available();
    }

    public final void c(long j) throws IOException {
        int i = this.R;
        if (i > j) {
            this.R = 0;
            DataInputStream dataInputStream = this.O;
            dataInputStream.reset();
            dataInputStream.mark(this.Q);
        } else {
            j -= (long) i;
        }
        int i2 = (int) j;
        if (skipBytes(i2) != i2) {
            throw new IOException("Couldn't seek up to the byteCount");
        }
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        this.O.mark(i);
    }

    @Override // java.io.InputStream
    public final int read() {
        this.R++;
        return this.O.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.R++;
        return this.O.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        int i = this.R + 1;
        this.R = i;
        if (i > this.Q) {
            throw new EOFException();
        }
        int i2 = this.O.read();
        if (i2 >= 0) {
            return (byte) i2;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.R += 2;
        return this.O.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.R + i2;
        this.R = i3;
        if (i3 > this.Q) {
            throw new EOFException();
        }
        if (this.O.read(bArr, i, i2) != i2) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        int i = this.R + 4;
        this.R = i;
        if (i > this.Q) {
            throw new EOFException();
        }
        DataInputStream dataInputStream = this.O;
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        if ((i2 | i3 | i4 | i5) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.P;
        if (byteOrder == S) {
            return (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
        }
        if (byteOrder == T) {
            return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
        }
        throw new IOException("Invalid byte order: " + this.P);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        int i = this.R + 8;
        this.R = i;
        if (i > this.Q) {
            throw new EOFException();
        }
        DataInputStream dataInputStream = this.O;
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        int i6 = dataInputStream.read();
        int i7 = dataInputStream.read();
        int i8 = dataInputStream.read();
        int i9 = dataInputStream.read();
        if ((i2 | i3 | i4 | i5 | i6 | i7 | i8 | i9) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.P;
        if (byteOrder == S) {
            return (((long) i9) << 56) + (((long) i8) << 48) + (((long) i7) << 40) + (((long) i6) << 32) + (((long) i5) << 24) + (((long) i4) << 16) + (((long) i3) << 8) + ((long) i2);
        }
        if (byteOrder == T) {
            return (((long) i2) << 56) + (((long) i3) << 48) + (((long) i4) << 40) + (((long) i5) << 32) + (((long) i6) << 24) + (((long) i7) << 16) + (((long) i8) << 8) + ((long) i9);
        }
        throw new IOException("Invalid byte order: " + this.P);
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        int i = this.R + 2;
        this.R = i;
        if (i > this.Q) {
            throw new EOFException();
        }
        DataInputStream dataInputStream = this.O;
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        if ((i2 | i3) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.P;
        if (byteOrder == S) {
            return (short) ((i3 << 8) + i2);
        }
        if (byteOrder == T) {
            return (short) ((i2 << 8) + i3);
        }
        throw new IOException("Invalid byte order: " + this.P);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.R += 2;
        return this.O.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.R++;
        return this.O.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        int i = this.R + 2;
        this.R = i;
        if (i > this.Q) {
            throw new EOFException();
        }
        DataInputStream dataInputStream = this.O;
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        if ((i2 | i3) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.P;
        if (byteOrder == S) {
            return (i3 << 8) + i2;
        }
        if (byteOrder == T) {
            return (i2 << 8) + i3;
        }
        throw new IOException("Invalid byte order: " + this.P);
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i) {
        int iMin = Math.min(i, this.Q - this.R);
        int iSkipBytes = 0;
        while (iSkipBytes < iMin) {
            iSkipBytes += this.O.skipBytes(iMin - iSkipBytes);
        }
        this.R += iSkipBytes;
        return iSkipBytes;
    }

    public C7298r80(InputStream inputStream, ByteOrder byteOrder) throws IOException {
        this.P = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.O = dataInputStream;
        int iAvailable = dataInputStream.available();
        this.Q = iAvailable;
        this.R = 0;
        dataInputStream.mark(iAvailable);
        this.P = byteOrder;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.O.read(bArr, i, i2);
        this.R += i3;
        return i3;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        int length = this.R + bArr.length;
        this.R = length;
        if (length <= this.Q) {
            if (this.O.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
            return;
        }
        throw new EOFException();
    }

    public C7298r80(byte[] bArr) {
        this(new ByteArrayInputStream(bArr));
    }
}
