package defpackage;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: w80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8638w80 extends FilterOutputStream {
    public static final byte[] U = "Exif\u0000\u0000".getBytes(C5691l80.d);
    public final C6763p80 O;
    public final byte[] P;
    public final ByteBuffer Q;
    public int R;
    public int S;
    public int T;

    public C8638w80(ByteArrayOutputStream byteArrayOutputStream, C6763p80 c6763p80) {
        super(new BufferedOutputStream(byteArrayOutputStream, 65536));
        this.P = new byte[1];
        this.Q = ByteBuffer.allocate(4);
        this.R = 0;
        this.O = c6763p80;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        C6763p80 c6763p80;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 1;
        int i7 = i;
        int i8 = i2;
        while (true) {
            int i9 = this.S;
            if ((i9 <= 0 && this.T <= 0 && this.R == 2) || i8 <= 0) {
                break;
            }
            if (i9 > 0) {
                int iMin = Math.min(i8, i9);
                i8 -= iMin;
                this.S -= iMin;
                i7 += iMin;
            }
            int i10 = this.T;
            if (i10 > 0) {
                int iMin2 = Math.min(i8, i10);
                ((FilterOutputStream) this).out.write(bArr, i7, iMin2);
                i8 -= iMin2;
                this.T -= iMin2;
                i7 += iMin2;
            }
            if (i8 == 0) {
                return;
            }
            int i11 = this.R;
            int i12 = 4;
            ByteBuffer byteBuffer = this.Q;
            if (i11 != 0) {
                if (i11 == i6) {
                    int iMin3 = Math.min(i8, 4 - byteBuffer.position());
                    byteBuffer.put(bArr, i7, iMin3);
                    i7 += iMin3;
                    i8 -= iMin3;
                    if (byteBuffer.position() == 2 && byteBuffer.getShort() == -39) {
                        ((FilterOutputStream) this).out.write(byteBuffer.array(), i5, 2);
                        byteBuffer.rewind();
                    }
                    if (byteBuffer.position() < 4) {
                        return;
                    }
                    byteBuffer.rewind();
                    short s = byteBuffer.getShort();
                    if (s == -31) {
                        this.S = (byteBuffer.getShort() & 65535) - 2;
                        this.R = 2;
                    } else if (s < -64 || s > -49 || s == -60 || s == -56 || s == -52) {
                        ((FilterOutputStream) this).out.write(byteBuffer.array(), i5, 4);
                        this.T = (byteBuffer.getShort() & 65535) - 2;
                    } else {
                        ((FilterOutputStream) this).out.write(byteBuffer.array(), i5, 4);
                        this.R = 2;
                    }
                    byteBuffer.rewind();
                }
                i4 = i5;
                i3 = i6;
            } else {
                int iMin4 = Math.min(i8, 2 - byteBuffer.position());
                byteBuffer.put(bArr, i7, iMin4);
                i7 += iMin4;
                i8 -= iMin4;
                if (byteBuffer.position() < 2) {
                    return;
                }
                byteBuffer.rewind();
                if (byteBuffer.getShort() != -40) {
                    throw new IOException("Not a valid jpeg image, cannot write exif");
                }
                ((FilterOutputStream) this).out.write(byteBuffer.array(), i5, 2);
                this.R = i6;
                byteBuffer.rewind();
                C1122Ku c1122Ku = new C1122Ku(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN, i5);
                c1122Ku.g((short) -31);
                int[] iArr = new int[4];
                int[] iArr2 = new int[4];
                C8906x80[] c8906x80Arr = C6763p80.c;
                int i13 = i5;
                while (true) {
                    c6763p80 = this.O;
                    if (i13 >= i12) {
                        break;
                    }
                    C8906x80 c8906x80 = c8906x80Arr[i13];
                    int i14 = i5;
                    while (true) {
                        C8906x80[] c8906x80Arr2 = C6763p80.c;
                        if (i14 < i12) {
                            c6763p80.a(i14).remove(c8906x80.b);
                            i14 += i6;
                            i12 = 4;
                        }
                    }
                    i13 += i6;
                    i12 = 4;
                }
                boolean zIsEmpty = c6763p80.a(i6).isEmpty();
                ByteOrder byteOrder = c6763p80.b;
                if (!zIsEmpty) {
                    c6763p80.a(i5).put(C6763p80.c[i6].b, C5691l80.a(0L, byteOrder));
                }
                if (!c6763p80.a(2).isEmpty()) {
                    c6763p80.a(i5).put(C6763p80.c[2].b, C5691l80.a(0L, byteOrder));
                }
                if (!c6763p80.a(3).isEmpty()) {
                    c6763p80.a(i6).put(C6763p80.c[3].b, C5691l80.a(0L, byteOrder));
                }
                int i15 = i5;
                while (true) {
                    C8906x80[] c8906x80Arr3 = C6763p80.c;
                    if (i15 >= 4) {
                        break;
                    }
                    Iterator it = c6763p80.a(i15).entrySet().iterator();
                    int i16 = i5;
                    while (it.hasNext()) {
                        C5691l80 c5691l80 = (C5691l80) ((Map.Entry) it.next()).getValue();
                        int i17 = C5691l80.f[c5691l80.a] * c5691l80.b;
                        if (i17 > 4) {
                            i16 += i17;
                        }
                    }
                    iArr2[i15] = iArr2[i15] + i16;
                    i15 += i6;
                    i5 = 0;
                }
                int i18 = 0;
                int size = 8;
                while (true) {
                    C8906x80[] c8906x80Arr4 = C6763p80.c;
                    if (i18 >= 4) {
                        break;
                    }
                    if (!c6763p80.a(i18).isEmpty()) {
                        iArr[i18] = size;
                        size += (c6763p80.a(i18).size() * 12) + 6 + iArr2[i18];
                    }
                    i18 += i6;
                }
                int i19 = size + 8;
                if (!c6763p80.a(i6).isEmpty()) {
                    c6763p80.a(0).put(C6763p80.c[i6].b, C5691l80.a(iArr[i6], byteOrder));
                }
                if (!c6763p80.a(2).isEmpty()) {
                    c6763p80.a(0).put(C6763p80.c[2].b, C5691l80.a(iArr[2], byteOrder));
                }
                if (!c6763p80.a(3).isEmpty()) {
                    c6763p80.a(i6).put(C6763p80.c[3].b, C5691l80.a(iArr[3], byteOrder));
                }
                c1122Ku.g((short) i19);
                c1122Ku.write(U);
                c1122Ku.g(byteOrder == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
                c1122Ku.Q = byteOrder;
                c1122Ku.g((short) 42);
                c1122Ku.d((int) 8);
                int i20 = 0;
                while (true) {
                    C8906x80[] c8906x80Arr5 = C6763p80.c;
                    if (i20 >= 4) {
                        break;
                    }
                    if (!c6763p80.a(i20).isEmpty()) {
                        c1122Ku.g((short) c6763p80.a(i20).size());
                        int size2 = (c6763p80.a(i20).size() * 12) + iArr[i20] + 2 + 4;
                        for (Map.Entry entry : c6763p80.a(i20).entrySet()) {
                            C8906x80 c8906x81 = (C8906x80) ((HashMap) C6495o80.f.get(i20)).get(entry.getKey());
                            Re3.e(c8906x81, "Tag not supported: " + ((String) entry.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.");
                            C5691l80 c5691l81 = (C5691l80) entry.getValue();
                            int i21 = C5691l80.f[c5691l81.a];
                            int i22 = c5691l81.b;
                            int i23 = i21 * i22;
                            c1122Ku.g((short) c8906x81.a);
                            c1122Ku.g((short) c5691l81.a);
                            c1122Ku.d(i22);
                            if (i23 > 4) {
                                c1122Ku.d(size2);
                                size2 += i23;
                            } else {
                                c1122Ku.write(c5691l81.c);
                                if (i23 < 4) {
                                    for (int i24 = 4; i23 < i24; i24 = 4) {
                                        c1122Ku.P.write(0);
                                        i23++;
                                    }
                                }
                            }
                        }
                        c1122Ku.d((int) 0);
                        Iterator it2 = c6763p80.a(i20).entrySet().iterator();
                        while (it2.hasNext()) {
                            byte[] bArr2 = ((C5691l80) ((Map.Entry) it2.next()).getValue()).c;
                            if (bArr2.length > 4) {
                                c1122Ku.write(bArr2, 0, bArr2.length);
                            }
                        }
                    }
                    i20++;
                    i6 = 1;
                }
                i3 = i6;
                i4 = 0;
                c1122Ku.Q = ByteOrder.BIG_ENDIAN;
            }
            i6 = i3;
            i5 = i4;
        }
        if (i8 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i7, i8);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        byte[] bArr = this.P;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
