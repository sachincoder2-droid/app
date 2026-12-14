package defpackage;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class Hg3 {
    public static C6986pz0 a;

    public static long a(String str) {
        int i = PV2.l;
        long j = -3750763034362895579L;
        for (byte b : str.getBytes(SD.a)) {
            j = (j ^ (((long) b) & 255)) * 1099511628211L;
        }
        return j;
    }

    public static PV2 b(File file) {
        Object nu1;
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(AbstractC3946ed0.k(file)).order(ByteOrder.LITTLE_ENDIAN);
            byte[] bArr = new byte[4];
            byteBufferOrder.get(bArr);
            if (!new String(bArr, SD.b).equals("HLM1")) {
                return null;
            }
            byteBufferOrder.getInt();
            float f = byteBufferOrder.getFloat();
            float f2 = byteBufferOrder.getFloat();
            float f3 = byteBufferOrder.getFloat();
            float f4 = byteBufferOrder.getFloat();
            int i = byteBufferOrder.getInt();
            int i2 = byteBufferOrder.getInt();
            int i3 = byteBufferOrder.getInt();
            byteBufferOrder.getDouble();
            C5911ly1 c5911ly1C = c(byteBufferOrder, i);
            long[] jArr = (long[]) c5911ly1C.O;
            byte[] bArr2 = (byte[]) c5911ly1C.P;
            C5911ly1 c5911ly1C2 = c(byteBufferOrder, i2);
            long[] jArr2 = (long[]) c5911ly1C2.O;
            byte[] bArr3 = (byte[]) c5911ly1C2.P;
            C5911ly1 c5911ly1C3 = c(byteBufferOrder, i3);
            nu1 = new PV2(f, f2, f3, f4, jArr, bArr2, jArr2, bArr3, (long[]) c5911ly1C3.O, (byte[]) c5911ly1C3.P);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (PV2) (nu1 instanceof NU1 ? null : nu1);
    }

    public static final C5911ly1 c(ByteBuffer byteBuffer, int i) {
        long[] jArr = new long[i];
        byteBuffer.asLongBuffer().get(jArr);
        byteBuffer.position((i * 8) + byteBuffer.position());
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return new C5911ly1(jArr, bArr);
    }
}
