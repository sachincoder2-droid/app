package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class JA0 {
    public final MediaCodec a;
    public final int b;
    public final ByteBuffer c;
    public final C4031ex d;
    public final C3229bx e;
    public final AtomicBoolean f = new AtomicBoolean(false);
    public long g = 0;
    public boolean h = false;

    public JA0(MediaCodec mediaCodec, int i) {
        mediaCodec.getClass();
        this.a = mediaCodec;
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        this.b = i;
        this.c = mediaCodec.getInputBuffer(i);
        AtomicReference atomicReference = new AtomicReference();
        this.d = Kf3.i(new C0806Ht(atomicReference, 4));
        C3229bx c3229bx = (C3229bx) atomicReference.get();
        c3229bx.getClass();
        this.e = c3229bx;
    }

    public final void a() {
        C3229bx c3229bx = this.e;
        if (this.f.getAndSet(true)) {
            return;
        }
        try {
            this.a.queueInputBuffer(this.b, 0, 0, 0L, 0);
            c3229bx.b(null);
        } catch (IllegalStateException e) {
            c3229bx.c(e);
        }
    }

    public final void b() {
        C3229bx c3229bx = this.e;
        ByteBuffer byteBuffer = this.c;
        if (this.f.getAndSet(true)) {
            return;
        }
        try {
            this.a.queueInputBuffer(this.b, byteBuffer.position(), byteBuffer.limit(), this.g, this.h ? 4 : 0);
            c3229bx.b(null);
        } catch (IllegalStateException e) {
            c3229bx.c(e);
        }
    }
}
