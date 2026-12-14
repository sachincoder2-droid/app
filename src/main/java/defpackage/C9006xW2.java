package defpackage;

import androidx.security.crypto.MasterKey;
import androidx.work.OverwritingInputMerger;

/* JADX INFO: renamed from: xW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9006xW2 {
    public final String a;
    public int b;
    public final String c;
    public final String d;
    public final C4182fW e;
    public final C4182fW f;
    public long g;
    public long h;
    public long i;
    public C5504kS j;
    public final int k;
    public final int l;
    public final long m;
    public long n;
    public final long o;
    public final long p;
    public boolean q;
    public final int r;
    public final int s;
    public final int t;
    public final long u;
    public final int v;
    public final int w;

    static {
        Ki3.U("WorkSpec");
    }

    public C9006xW2(String str, int i, String str2, String str3, C4182fW c4182fW, C4182fW c4182fW2, long j, long j2, long j3, C5504kS c5504kS, int i2, int i3, long j4, long j5, long j6, long j7, boolean z, int i4, int i5, int i6, long j8, int i7, int i8) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = c4182fW;
        this.f = c4182fW2;
        this.g = j;
        this.h = j2;
        this.i = j3;
        this.j = c5504kS;
        this.k = i2;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = j6;
        this.p = j7;
        this.q = z;
        this.r = i4;
        this.s = i5;
        this.t = i6;
        this.u = j8;
        this.v = i7;
        this.w = i8;
    }

    public final long a() {
        long jF;
        boolean z = this.b == 1 && this.k > 0;
        long j = this.n;
        boolean zC = c();
        long j2 = this.g;
        long j3 = this.i;
        long j4 = this.h;
        long j5 = this.u;
        int i = this.s;
        if (j5 != Long.MAX_VALUE && zC) {
            return i == 0 ? j5 : AbstractC9316yf3.c(j5, j + 900000);
        }
        if (z) {
            int i2 = this.k;
            int i3 = this.l;
            long j6 = this.m;
            jF = AbstractC9316yf3.f(i3 == 2 ? j6 * ((long) i2) : (long) Math.scalb(j6, i2 - 1), 18000000L) + j;
        } else if (zC) {
            long j7 = i == 0 ? j + j2 : j + j4;
            jF = (j3 == j4 || i != 0) ? j7 : (j4 - j3) + j7;
        } else {
            jF = j == -1 ? Long.MAX_VALUE : j + j2;
        }
        return jF;
    }

    public final boolean b() {
        return !C5504kS.i.equals(this.j);
    }

    public final boolean c() {
        return this.h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9006xW2)) {
            return false;
        }
        C9006xW2 c9006xW2 = (C9006xW2) obj;
        return AbstractC2894ag3.b(this.a, c9006xW2.a) && this.b == c9006xW2.b && AbstractC2894ag3.b(this.c, c9006xW2.c) && AbstractC2894ag3.b(this.d, c9006xW2.d) && AbstractC2894ag3.b(this.e, c9006xW2.e) && AbstractC2894ag3.b(this.f, c9006xW2.f) && this.g == c9006xW2.g && this.h == c9006xW2.h && this.i == c9006xW2.i && AbstractC2894ag3.b(this.j, c9006xW2.j) && this.k == c9006xW2.k && this.l == c9006xW2.l && this.m == c9006xW2.m && this.n == c9006xW2.n && this.o == c9006xW2.o && this.p == c9006xW2.p && this.q == c9006xW2.q && this.r == c9006xW2.r && this.s == c9006xW2.s && this.t == c9006xW2.t && this.u == c9006xW2.u && this.v == c9006xW2.v && this.w == c9006xW2.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20, types: [int] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    public final int hashCode() {
        int iB = PU1.b(this.p, PU1.b(this.o, PU1.b(this.n, PU1.b(this.m, AbstractC0707Gu0.j(this.l, AbstractC0707Gu0.q(this.k, (this.j.hashCode() + PU1.b(this.i, PU1.b(this.h, PU1.b(this.g, (this.f.hashCode() + ((this.e.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31)) * 31)) * 31, 31), 31), 31)) * 31, 31), 31), 31), 31), 31), 31);
        boolean z = this.q;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return Integer.hashCode(this.w) + AbstractC0707Gu0.q(this.v, PU1.b(this.u, AbstractC0707Gu0.q(this.t, AbstractC0707Gu0.q(this.s, AbstractC0707Gu0.j(this.r, (iB + r2) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return AbstractC6079mb1.g(new StringBuilder("{WorkSpec: "), this.a, '}');
    }

    public /* synthetic */ C9006xW2(String str, int i, String str2, String str3, C4182fW c4182fW, C4182fW c4182fW2, long j, long j2, long j3, C5504kS c5504kS, int i2, int i3, long j4, long j5, long j6, long j7, boolean z, int i4, int i5, long j8, int i6, int i7, int i8) {
        this(str, (i8 & 2) != 0 ? 1 : i, str2, (i8 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i8 & 16) != 0 ? C4182fW.b : c4182fW, (i8 & 32) != 0 ? C4182fW.b : c4182fW2, (i8 & 64) != 0 ? 0L : j, (i8 & 128) != 0 ? 0L : j2, (i8 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0L : j3, (i8 & 512) != 0 ? C5504kS.i : c5504kS, (i8 & 1024) != 0 ? 0 : i2, (i8 & 2048) != 0 ? 1 : i3, (i8 & 4096) != 0 ? 30000L : j4, (i8 & 8192) != 0 ? -1L : j5, (i8 & 16384) != 0 ? 0L : j6, (32768 & i8) != 0 ? -1L : j7, (65536 & i8) != 0 ? false : z, (131072 & i8) == 0 ? i4 : 1, (262144 & i8) != 0 ? 0 : i5, 0, (1048576 & i8) != 0 ? Long.MAX_VALUE : j8, (2097152 & i8) != 0 ? 0 : i6, (i8 & 4194304) != 0 ? -256 : i7);
    }
}
