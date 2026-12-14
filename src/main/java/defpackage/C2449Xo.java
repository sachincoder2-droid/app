package defpackage;

/* JADX INFO: renamed from: Xo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2449Xo {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int a;
    public final int b;
    public final int c;
    public final float d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;
    public final boolean m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final float t;
    public final float u;
    public final long v;
    public final long w;
    public final int x;
    public final int y;
    public final int z;

    public C2449Xo(int i, int i2, int i3, float f, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f2, boolean z, int i11, int i12, int i13, int i14, int i15, int i16, float f3, float f4, long j, long j2, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = i10;
        this.l = f2;
        this.m = z;
        this.n = i11;
        this.o = i12;
        this.p = i13;
        this.q = i14;
        this.r = i15;
        this.s = i16;
        this.t = f3;
        this.u = f4;
        this.v = j;
        this.w = j2;
        this.x = i17;
        this.y = i18;
        this.z = i19;
        this.A = i20;
        this.B = i21;
        this.C = i22;
        this.D = i23;
        this.E = i24;
        this.F = i25;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2449Xo)) {
            return false;
        }
        C2449Xo c2449Xo = (C2449Xo) obj;
        return this.a == c2449Xo.a && this.b == c2449Xo.b && this.c == c2449Xo.c && Float.compare(this.d, c2449Xo.d) == 0 && this.e == c2449Xo.e && this.f == c2449Xo.f && this.g == c2449Xo.g && this.h == c2449Xo.h && this.i == c2449Xo.i && this.j == c2449Xo.j && this.k == c2449Xo.k && Float.compare(this.l, c2449Xo.l) == 0 && this.m == c2449Xo.m && this.n == c2449Xo.n && this.o == c2449Xo.o && this.p == c2449Xo.p && this.q == c2449Xo.q && this.r == c2449Xo.r && this.s == c2449Xo.s && Float.compare(this.t, c2449Xo.t) == 0 && Float.compare(this.u, c2449Xo.u) == 0 && this.v == c2449Xo.v && this.w == c2449Xo.w && this.x == c2449Xo.x && this.y == c2449Xo.y && this.z == c2449Xo.z && this.A == c2449Xo.A && this.B == c2449Xo.B && this.C == c2449Xo.C && this.D == c2449Xo.D && this.E == c2449Xo.E && this.F == c2449Xo.F;
    }

    public final int hashCode() {
        return Integer.hashCode(this.F) + AbstractC0707Gu0.q(this.E, AbstractC0707Gu0.q(this.D, AbstractC0707Gu0.q(this.C, AbstractC0707Gu0.q(this.B, AbstractC0707Gu0.q(this.A, AbstractC0707Gu0.q(this.z, AbstractC0707Gu0.q(this.y, AbstractC0707Gu0.q(this.x, PU1.b(this.w, PU1.b(this.v, AbstractC1258Mc0.g(this.u, AbstractC1258Mc0.g(this.t, AbstractC0707Gu0.q(this.s, AbstractC0707Gu0.q(this.r, AbstractC0707Gu0.q(this.q, AbstractC0707Gu0.q(this.p, AbstractC0707Gu0.q(this.o, AbstractC0707Gu0.q(this.n, AbstractC7055qD2.i(AbstractC1258Mc0.g(this.l, AbstractC0707Gu0.q(this.k, AbstractC0707Gu0.q(this.j, AbstractC0707Gu0.q(this.i, AbstractC0707Gu0.q(this.h, AbstractC0707Gu0.q(this.g, AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC1258Mc0.g(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.m), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BargeDeciderConfig(voteBands=");
        sb.append(this.a);
        sb.append(", voteWindowMs=");
        sb.append(this.b);
        sb.append(", voteFrames=");
        sb.append(this.c);
        sb.append(", pauseSpeechProb=");
        sb.append(this.d);
        sb.append(", onsetBands=");
        sb.append(this.e);
        sb.append(", onsetGapMs=");
        sb.append(this.f);
        sb.append(", backdateMaxMs=");
        sb.append(this.g);
        sb.append(", outputLatencyMs=");
        sb.append(this.h);
        sb.append(", cleanMarginMs=");
        sb.append(this.i);
        sb.append(", earlyCleanMs=");
        sb.append(this.j);
        sb.append(", cleanBands=");
        sb.append(this.k);
        sb.append(", cleanSpeechProb=");
        sb.append(this.l);
        sb.append(", cleanNeedsBands=");
        sb.append(this.m);
        sb.append(", cleanConfirmMs=");
        sb.append(this.n);
        sb.append(", commitSpeechMs=");
        sb.append(this.o);
        sb.append(", endHangMs=");
        sb.append(this.p);
        sb.append(", cleanObserveMs=");
        sb.append(this.q);
        sb.append(", endBeforeStopMs=");
        sb.append(this.r);
        sb.append(", earliestStopMs=");
        sb.append(this.s);
        sb.append(", strongRunBands=");
        sb.append(this.t);
        sb.append(", minRunFill=");
        sb.append(this.u);
        sb.append(", maxPausedMs=");
        sb.append(this.v);
        sb.append(", decideMarginMs=");
        sb.append(this.w);
        sb.append(", rearmMs=");
        sb.append(this.x);
        sb.append(", falseAlarmStepBands=");
        sb.append(this.y);
        sb.append(", falseAlarmMaxExtraBands=");
        sb.append(this.z);
        sb.append(", herGapMs=");
        sb.append(this.A);
        sb.append(", newTurnGapMs=");
        sb.append(this.B);
        sb.append(", committedMaxMs=");
        sb.append(this.C);
        sb.append(", sameClockSlackMs=");
        sb.append(this.D);
        sb.append(", assumedLagMs=");
        sb.append(this.E);
        sb.append(", frameMs=");
        return AbstractC3708dj.l(sb, this.F, ")");
    }
}
