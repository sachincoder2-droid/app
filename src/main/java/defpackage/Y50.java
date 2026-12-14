package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class Y50 implements X50 {
    public final MediaCodec O;
    public final MediaCodec.BufferInfo P;
    public final int Q;
    public final ByteBuffer R;
    public final C4031ex S;
    public final C3229bx T;
    public final AtomicBoolean U = new AtomicBoolean(false);

    public Y50(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        mediaCodec.getClass();
        this.O = mediaCodec;
        this.Q = i;
        this.R = mediaCodec.getOutputBuffer(i);
        this.P = bufferInfo;
        AtomicReference atomicReference = new AtomicReference();
        this.S = Kf3.i(new C0806Ht(atomicReference, 1));
        C3229bx c3229bx = (C3229bx) atomicReference.get();
        c3229bx.getClass();
        this.T = c3229bx;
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
        C3229bx c3229bx = this.T;
        if (this.U.getAndSet(true)) {
            return;
        }
        try {
            this.O.releaseOutputBuffer(this.Q, false);
            c3229bx.b(null);
        } catch (IllegalStateException e) {
            c3229bx.c(e);
        }
    }

    @Override // defpackage.X50
    public final boolean e0() {
        return (this.P.flags & 1) != 0;
    }

    @Override // defpackage.X50
    public final ByteBuffer s() {
        if (this.U.get()) {
            throw new IllegalStateException("encoded data is closed.");
        }
        MediaCodec.BufferInfo bufferInfo = this.P;
        int i = bufferInfo.offset;
        ByteBuffer byteBuffer = this.R;
        byteBuffer.position(i);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        return byteBuffer;
    }

    @Override // defpackage.X50
    public final long size() {
        return this.P.size;
    }
}
