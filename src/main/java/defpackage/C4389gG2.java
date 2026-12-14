package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: gG2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4389gG2 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final C6956pr2 b;
    public volatile int c = 0;

    public C4389gG2(C6956pr2 c6956pr2, int i) {
        this.b = c6956pr2;
        this.a = i;
    }

    public final int a(int i) {
        C2519Yf1 c2519Yf1C = c();
        int iA = c2519Yf1C.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) c2519Yf1C.R;
        int i2 = iA + c2519Yf1C.O;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final int b() {
        C2519Yf1 c2519Yf1C = c();
        int iA = c2519Yf1C.a(16);
        if (iA == 0) {
            return 0;
        }
        int i = iA + c2519Yf1C.O;
        return ((ByteBuffer) c2519Yf1C.R).getInt(((ByteBuffer) c2519Yf1C.R).getInt(i) + i);
    }

    public final C2519Yf1 c() {
        ThreadLocal threadLocal = d;
        C2519Yf1 c2519Yf1 = (C2519Yf1) threadLocal.get();
        if (c2519Yf1 == null) {
            c2519Yf1 = new C2519Yf1(2);
            threadLocal.set(c2519Yf1);
        }
        C2623Zf1 c2623Zf1 = (C2623Zf1) this.b.P;
        int iA = c2623Zf1.a(6);
        if (iA != 0) {
            int i = iA + c2623Zf1.O;
            int i2 = (this.a * 4) + ((ByteBuffer) c2623Zf1.R).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) c2623Zf1.R).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) c2623Zf1.R;
            c2519Yf1.R = byteBuffer;
            if (byteBuffer != null) {
                c2519Yf1.O = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                c2519Yf1.P = i4;
                c2519Yf1.Q = ((ByteBuffer) c2519Yf1.R).getShort(i4);
            } else {
                c2519Yf1.O = 0;
                c2519Yf1.P = 0;
                c2519Yf1.Q = 0;
            }
        }
        return c2519Yf1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C2519Yf1 c2519Yf1C = c();
        int iA = c2519Yf1C.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) c2519Yf1C.R).getInt(iA + c2519Yf1C.O) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i = 0; i < iB; i++) {
            sb.append(Integer.toHexString(a(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
