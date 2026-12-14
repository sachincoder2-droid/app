package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: It, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0910It implements X50 {
    public final ByteBuffer O;
    public final MediaCodec.BufferInfo P;
    public final C3229bx Q;

    public C0910It(X50 x50) {
        MediaCodec.BufferInfo bufferInfoZ = x50.Z();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.set(0, bufferInfoZ.size, bufferInfoZ.presentationTimeUs, bufferInfoZ.flags);
        this.P = bufferInfo;
        ByteBuffer byteBufferS = x50.s();
        MediaCodec.BufferInfo bufferInfoZ2 = x50.Z();
        byteBufferS.position(bufferInfoZ2.offset);
        byteBufferS.limit(bufferInfoZ2.offset + bufferInfoZ2.size);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bufferInfoZ2.size);
        byteBufferAllocate.order(byteBufferS.order());
        byteBufferAllocate.put(byteBufferS);
        byteBufferAllocate.flip();
        this.O = byteBufferAllocate;
        AtomicReference atomicReference = new AtomicReference();
        Kf3.i(new C0806Ht(atomicReference, 0));
        C3229bx c3229bx = (C3229bx) atomicReference.get();
        c3229bx.getClass();
        this.Q = c3229bx;
    }

    @Override // defpackage.X50
    public final long K() {
        return this.P.presentationTimeUs;
    }

    @Override // defpackage.X50
    public final MediaCodec.BufferInfo Z() {
        return this.P;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.Q.b(null);
    }

    @Override // defpackage.X50
    public final boolean e0() {
        return (this.P.flags & 1) != 0;
    }

    @Override // defpackage.X50
    public final ByteBuffer s() {
        return this.O;
    }

    @Override // defpackage.X50
    public final long size() {
        return this.P.size;
    }
}
