package defpackage;

import android.util.Size;

/* JADX INFO: renamed from: Al, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0046Al {
    public AbstractC4839hy a = new C7307rA();
    public C0935Iz0 b;
    public final Size c;
    public final int d;
    public final int e;
    public final boolean f;
    public final C8082u40 g;
    public final C8082u40 h;

    public C0046Al(Size size, int i, int i2, boolean z, C8082u40 c8082u40, C8082u40 c8082u41) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.c = size;
        this.d = i;
        this.e = i2;
        this.f = z;
        this.g = c8082u40;
        this.h = c8082u41;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0046Al)) {
            return false;
        }
        C0046Al c0046Al = (C0046Al) obj;
        return this.c.equals(c0046Al.c) && this.d == c0046Al.d && this.e == c0046Al.e && this.f == c0046Al.f && this.g.equals(c0046Al.g) && this.h.equals(c0046Al.h);
    }

    public final int hashCode() {
        return ((((((((((this.c.hashCode() ^ 1000003) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003) ^ (this.f ? 1231 : 1237)) * (-721379959)) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode();
    }

    public final String toString() {
        return "In{size=" + this.c + ", inputFormat=" + this.d + ", outputFormat=" + this.e + ", virtualCamera=" + this.f + ", imageReaderProxyProvider=null, requestEdge=" + this.g + ", errorEdge=" + this.h + "}";
    }
}
