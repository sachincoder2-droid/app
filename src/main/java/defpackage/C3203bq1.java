package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: bq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3203bq1 {
    public final OutputStream a;
    public final int b;
    public int c;
    public final ArrayList d = new ArrayList();
    public int e;
    public int f;
    public long g;

    public C3203bq1(FileOutputStream fileOutputStream, int i, int i2) throws IOException {
        this.a = fileOutputStream;
        this.b = i;
        int[] iArr = AbstractC3470cq1.a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(19);
        Charset charset = SD.b;
        byteArrayOutputStream.write("OpusHead".getBytes(charset));
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(i2 & 255);
        byteArrayOutputStream.write((i2 >>> 8) & 255);
        AbstractC3470cq1.c(byteArrayOutputStream, 24000);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        b(2, 0L, Collections.singletonList(byteArrayOutputStream.toByteArray()));
        byte[] bytes = "maya".getBytes(SD.a);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(bytes.length + 16);
        byteArrayOutputStream2.write("OpusTags".getBytes(charset));
        AbstractC3470cq1.c(byteArrayOutputStream2, bytes.length);
        byteArrayOutputStream2.write(bytes);
        AbstractC3470cq1.c(byteArrayOutputStream2, 0L);
        b(0, 0L, Collections.singletonList(byteArrayOutputStream2.toByteArray()));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0009  */
    public final boolean a(byte[] bArr) throws IOException {
        int i;
        int i2;
        int i3;
        int[] iArr = AbstractC3470cq1.a;
        if (bArr.length == 0) {
            i3 = 0;
        } else {
            byte b = bArr[0];
            int i4 = (b & 255) >>> 3;
            if (i4 < 12) {
                i = new int[]{480, 960, 1920, 2880}[i4 & 3];
            } else {
                i = i4 < 16 ? new int[]{480, 960}[i4 & 1] : new int[]{120, 240, 480, 960}[i4 & 3];
            }
            int i5 = b & 3;
            if (i5 != 0) {
                i2 = 2;
                if (i5 != 1 && i5 != 2) {
                    if (bArr.length < 2) {
                        i3 = 0;
                    } else {
                        i2 = bArr[1] & 63;
                    }
                }
            } else {
                i2 = 1;
            }
            i3 = i * i2;
            if (1 > i3 || i3 >= 5761) {
                i3 = 0;
            }
        }
        if (i3 == 0) {
            return false;
        }
        int length = (bArr.length / 255) + 1;
        int i6 = this.e + length;
        ArrayList arrayList = this.d;
        if ((i6 > 255 || this.f >= 48000) && !arrayList.isEmpty()) {
            b(0, this.g, AbstractC6552oM.q0(arrayList));
            arrayList.clear();
            this.e = 0;
            this.f = 0;
        }
        arrayList.add(bArr);
        this.e += length;
        this.f += i3;
        this.g += (long) i3;
        return true;
    }

    public final void b(int i, long j, List list) throws IOException {
        int[] iArr = AbstractC3470cq1.a;
        int i2 = this.c;
        this.c = i2 + 1;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            int length2 = bArr.length;
            while (length2 >= 255) {
                byteArrayOutputStream.write(255);
                length2 -= 255;
            }
            byteArrayOutputStream.write(length2);
            length += bArr.length;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length > 255) {
            throw new IllegalArgumentException("too many segments for one page".toString());
        }
        byte[] bArr2 = new byte[byteArray.length + 27 + length];
        AbstractC0450Ei.p("OggS".getBytes(SD.b), bArr2, 0, 0, 0, 12);
        bArr2[4] = 0;
        bArr2[5] = (byte) i;
        for (int i3 = 0; i3 < 8; i3++) {
            bArr2[6 + i3] = (byte) ((j >>> (i3 * 8)) & 255);
        }
        AbstractC3470cq1.e(bArr2, ((long) this.b) & 4294967295L, 14);
        AbstractC3470cq1.e(bArr2, ((long) i2) & 4294967295L, 18);
        bArr2[26] = (byte) byteArray.length;
        AbstractC0450Ei.p(byteArray, bArr2, 27, 0, 0, 12);
        int length3 = byteArray.length + 27;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            byte[] bArr3 = (byte[]) it2.next();
            AbstractC0450Ei.p(bArr3, bArr2, length3, 0, 0, 12);
            length3 += bArr3.length;
        }
        AbstractC3470cq1.e(bArr2, ((long) AbstractC3470cq1.a(bArr2)) & 4294967295L, 22);
        this.a.write(bArr2);
    }
}
