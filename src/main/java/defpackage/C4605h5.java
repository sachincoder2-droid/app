package defpackage;

/* JADX INFO: renamed from: h5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4605h5 {
    public static final C4605h5 D = new C4605h5();
    public final int a = 20;
    public final float b = 100.0f;
    public final float c = 7000.0f;
    public final float d = 12.0f;
    public final int e = 100;
    public final int f = 300;
    public final float g = 10.0f;
    public final float h = 20.0f;
    public final int i = 0;
    public final int j = -2;
    public final int k = 79;
    public final int l = 60;
    public final float m = -55.0f;
    public final int n = 100;
    public final int o = 10;
    public final int p = 50;
    public final int q = 30;
    public final int r = 1500;
    public final float s = 0.05f;
    public final int t = 200;
    public final int u = 3000;
    public final int v = 50;
    public final float w = -40.0f;
    public final float x = 4000.0f;
    public final int y = 300;
    public final boolean z = true;
    public final int A = 400;
    public final int B = 20;
    public final boolean C = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4605h5)) {
            return false;
        }
        C4605h5 c4605h5 = (C4605h5) obj;
        return this.a == c4605h5.a && Float.compare(this.b, c4605h5.b) == 0 && Float.compare(this.c, c4605h5.c) == 0 && Float.compare(this.d, c4605h5.d) == 0 && this.e == c4605h5.e && this.f == c4605h5.f && Float.compare(this.g, c4605h5.g) == 0 && Float.compare(this.h, c4605h5.h) == 0 && this.i == c4605h5.i && this.j == c4605h5.j && this.k == c4605h5.k && this.l == c4605h5.l && Float.compare(this.m, c4605h5.m) == 0 && this.n == c4605h5.n && this.o == c4605h5.o && this.p == c4605h5.p && this.q == c4605h5.q && this.r == c4605h5.r && Float.compare(this.s, c4605h5.s) == 0 && this.t == c4605h5.t && this.u == c4605h5.u && this.v == c4605h5.v && Float.compare(this.w, c4605h5.w) == 0 && Float.compare(this.x, c4605h5.x) == 0 && this.y == c4605h5.y && this.z == c4605h5.z && this.A == c4605h5.A && this.B == c4605h5.B && this.C == c4605h5.C;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.C) + AbstractC0707Gu0.q(this.B, AbstractC0707Gu0.q(this.A, AbstractC7055qD2.i(AbstractC0707Gu0.q(this.y, AbstractC1258Mc0.g(this.x, AbstractC1258Mc0.g(this.w, AbstractC0707Gu0.q(this.v, AbstractC0707Gu0.q(this.u, AbstractC0707Gu0.q(this.t, AbstractC1258Mc0.g(this.s, AbstractC0707Gu0.q(this.r, AbstractC0707Gu0.q(this.q, AbstractC0707Gu0.q(this.p, AbstractC0707Gu0.q(this.o, AbstractC0707Gu0.q(this.n, AbstractC1258Mc0.g(this.m, AbstractC0707Gu0.q(this.l, AbstractC0707Gu0.q(this.k, AbstractC0707Gu0.q(this.j, AbstractC0707Gu0.q(this.i, AbstractC1258Mc0.g(this.h, AbstractC1258Mc0.g(this.g, AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.z), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Aec3FrontConfig(bands=");
        sb.append(this.a);
        sb.append(", lowHz=");
        sb.append(this.b);
        sb.append(", highHz=");
        sb.append(this.c);
        sb.append(", gateDb=");
        sb.append(this.d);
        sb.append(", gateMs=");
        sb.append(this.e);
        sb.append(", roomQuietMs=");
        sb.append(this.f);
        sb.append(", overDb=");
        sb.append(this.g);
        sb.append(", smoothMs=");
        sb.append(this.h);
        sb.append(", refShiftMs=");
        sb.append(this.i);
        sb.append(", streamDelayMs=");
        sb.append(this.j);
        sb.append(", echoDelayMs=");
        sb.append(this.k);
        sb.append(", refTailMs=");
        sb.append(this.l);
        sb.append(", refOnDb=");
        sb.append(this.m);
        sb.append(", calibratingFrames=");
        sb.append(this.n);
        sb.append(", flushCalibratingFrames=");
        sb.append(this.o);
        sb.append(", outputCalibratingFrames=");
        sb.append(this.p);
        sb.append(", floorFrames=");
        sb.append(this.q);
        sb.append(", floorWindowMs=");
        sb.append(this.r);
        sb.append(", floorRate=");
        sb.append(this.s);
        sb.append(", pauseLatencyMs=");
        sb.append(this.t);
        sb.append(", pauseExpiryMs=");
        sb.append(this.u);
        sb.append(", metricsEveryFrames=");
        sb.append(this.v);
        sb.append(", absGateDbfs=");
        sb.append(this.w);
        sb.append(", maxBlockUs=");
        sb.append(this.x);
        sb.append(", slowAfterFrames=");
        sb.append(this.y);
        sb.append(", idleBypass=");
        sb.append(this.z);
        sb.append(", idleTailMs=");
        sb.append(this.A);
        sb.append(", warmFrames=");
        sb.append(this.B);
        sb.append(", echoTrack=");
        return PU1.e(sb, this.C, ")");
    }
}
