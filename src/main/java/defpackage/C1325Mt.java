package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: Mt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1325Mt {
    public final int a;
    public final int b;
    public final ByteBuffer c;
    public long d;

    public C1325Mt(ByteBuffer byteBuffer, C8000tl c8000tl, int i, int i2) {
        byteBuffer.rewind();
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        if (iLimit != c8000tl.a) {
            StringBuilder sbH = AbstractC6079mb1.h("Byte buffer size is not match with packet info: ", iLimit, " != ");
            sbH.append(c8000tl.a);
            throw new IllegalStateException(sbH.toString());
        }
        this.a = i;
        this.b = i2;
        this.c = byteBuffer;
        this.d = c8000tl.b;
    }

    public final C8000tl a(ByteBuffer byteBuffer) {
        int iRemaining;
        long j = this.d;
        ByteBuffer byteBuffer2 = this.c;
        int iPosition = byteBuffer2.position();
        int iPosition2 = byteBuffer.position();
        if (byteBuffer2.remaining() > byteBuffer.remaining()) {
            iRemaining = byteBuffer.remaining();
            this.d += AbstractC2874ac3.d(this.b, AbstractC2874ac3.f(this.a, iRemaining));
            ByteBuffer byteBufferDuplicate = byteBuffer2.duplicate();
            byteBufferDuplicate.position(iPosition).limit(iPosition + iRemaining);
            byteBuffer.put(byteBufferDuplicate).limit(iPosition2 + iRemaining).position(iPosition2);
        } else {
            iRemaining = byteBuffer2.remaining();
            byteBuffer.put(byteBuffer2).limit(iPosition2 + iRemaining).position(iPosition2);
        }
        byteBuffer2.position(iPosition + iRemaining);
        return new C8000tl(iRemaining, j);
    }
}
