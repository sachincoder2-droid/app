package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: t60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7824t60 extends MediaCodec.Callback {
    public final C3036bD a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;
    public long e = 0;
    public long f = 0;
    public boolean g = false;
    public boolean h = false;
    public boolean i = false;
    public final /* synthetic */ C8360v60 j;

    public C7824t60(C8360v60 c8360v60) {
        this.j = c8360v60;
        if (!c8360v60.c) {
            this.a = null;
            return;
        }
        int i = BZ.a.d(C0726Gz.class) == null ? c8360v60.B : 0;
        C6718oz0 c6718oz0 = c8360v60.p;
        C3036bD c3036bD = new C3036bD();
        c3036bD.b = -1L;
        c3036bD.c = c6718oz0;
        c3036bD.a = i;
        this.a = c3036bD;
    }

    public final void a(Y50 y50, InterfaceC4075f60 interfaceC4075f60, Executor executor) {
        C8360v60 c8360v60 = this.j;
        c8360v60.n.add(y50);
        Z03.a(Z03.h(y50.S), new C7131qW2(this, y50, false, 6), c8360v60.h);
        try {
            executor.execute(new RunnableC6485o60(6, interfaceC4075f60, y50));
        } catch (RejectedExecutionException unused) {
            y50.close();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        this.j.h.execute(new RunnableC6485o60(3, this, codecException));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        this.j.h.execute(new RunnableC6092me(this, i, 2));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        this.j.h.execute(new RunnableC5413k60(this, bufferInfo, mediaCodec, i));
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        this.j.h.execute(new RunnableC6485o60(4, this, mediaFormat));
    }
}
