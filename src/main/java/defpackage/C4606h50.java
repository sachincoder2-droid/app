package defpackage;

import com.getmaya.android.data.memory.search.MemEmbedNative;

/* JADX INFO: renamed from: h50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4606h50 implements InterfaceC2799aK2 {
    public final C0459Ek0 O;
    public long P;
    public final String Q;

    public C4606h50(C0459Ek0 c0459Ek0, long j, String str) {
        this.O = c0459Ek0;
        this.P = j;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC2799aK2
    public final float[] P(String str) {
        float[] fArrC = c("title: none | text: ".concat(str));
        if (fArrC != null) {
            return AbstractC6136mn2.c(fArrC);
        }
        return null;
    }

    public final synchronized float[] c(String str) {
        long j = this.P;
        if (j == 0) {
            return null;
        }
        return MemEmbedNative.nativeEmbed(j, C0459Ek0.c(this.O, str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        long j = this.P;
        this.P = 0L;
        if (j != 0) {
            MemEmbedNative.nativeClose(j);
        }
    }

    @Override // defpackage.InterfaceC2799aK2
    public final String getTag() {
        return this.Q;
    }

    @Override // defpackage.InterfaceC2799aK2
    public final float[] o0(String str) {
        float[] fArrC = c("task: search result | query: ".concat(str));
        if (fArrC != null) {
            return AbstractC6136mn2.c(fArrC);
        }
        return null;
    }
}
