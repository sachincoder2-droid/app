package defpackage;

/* JADX INFO: renamed from: o40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6475o40 {
    public final int a = 20;
    public final float b = 8.0f;
    public final float c = 0.97f;
    public final float d = 2.0f;
    public final float e = 20.0f;
    public final int f = 2;
    public final int g = 300;
    public final float h = 100.0f;
    public final float i = 7000.0f;
    public final int j = -20;
    public final int k = 250;
    public final int l = 5;
    public final int m = 40;
    public final int n = 600;
    public final float o = 20.0f;
    public final float p = 0.8f;
    public final float q = 0.0f;
    public final float r = 1.2f;
    public final float s = -1.0f;
    public final float t = 2.0f;
    public final float u = 30.0f;
    public final float v = 10.0f;
    public final float w = -45.0f;
    public final int x = 300;
    public final int y = 50;
    public final int z = 50;
    public final int A = 15;
    public final int B = 1;
    public final float C = 6.0f;
    public final float D = 2.0f;
    public final float E = -8.0f;
    public final int F = 200;
    public final int G = 3000;
    public final float H = 3.0f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6475o40)) {
            return false;
        }
        C6475o40 c6475o40 = (C6475o40) obj;
        return this.a == c6475o40.a && Float.compare(this.b, c6475o40.b) == 0 && Float.compare(this.c, c6475o40.c) == 0 && Float.compare(this.d, c6475o40.d) == 0 && Float.compare(this.e, c6475o40.e) == 0 && this.f == c6475o40.f && this.g == c6475o40.g && Float.compare(this.h, c6475o40.h) == 0 && Float.compare(this.i, c6475o40.i) == 0 && this.j == c6475o40.j && this.k == c6475o40.k && this.l == c6475o40.l && this.m == c6475o40.m && this.n == c6475o40.n && Float.compare(this.o, c6475o40.o) == 0 && Float.compare(this.p, c6475o40.p) == 0 && Float.compare(this.q, c6475o40.q) == 0 && Float.compare(this.r, c6475o40.r) == 0 && Float.compare(this.s, c6475o40.s) == 0 && Float.compare(this.t, c6475o40.t) == 0 && Float.compare(this.u, c6475o40.u) == 0 && Float.compare(this.v, c6475o40.v) == 0 && Float.compare(this.w, c6475o40.w) == 0 && this.x == c6475o40.x && this.y == c6475o40.y && this.z == c6475o40.z && this.A == c6475o40.A && this.B == c6475o40.B && Float.compare(this.C, c6475o40.C) == 0 && Float.compare(this.D, c6475o40.D) == 0 && Float.compare(this.E, c6475o40.E) == 0 && this.F == c6475o40.F && this.G == c6475o40.G && Float.compare(this.H, c6475o40.H) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.H) + AbstractC0707Gu0.q(this.G, AbstractC0707Gu0.q(this.F, AbstractC1258Mc0.g(this.E, AbstractC1258Mc0.g(this.D, AbstractC1258Mc0.g(this.C, AbstractC0707Gu0.q(this.B, AbstractC0707Gu0.q(this.A, AbstractC0707Gu0.q(this.z, AbstractC0707Gu0.q(this.y, AbstractC0707Gu0.q(this.x, AbstractC1258Mc0.g(this.w, AbstractC1258Mc0.g(this.v, AbstractC1258Mc0.g(this.u, AbstractC1258Mc0.g(this.t, AbstractC1258Mc0.g(this.s, AbstractC1258Mc0.g(this.r, AbstractC1258Mc0.g(this.q, AbstractC1258Mc0.g(this.p, AbstractC1258Mc0.g(this.o, AbstractC0707Gu0.q(this.n, AbstractC0707Gu0.q(this.m, AbstractC0707Gu0.q(this.l, AbstractC0707Gu0.q(this.k, AbstractC0707Gu0.q(this.j, AbstractC1258Mc0.g(this.i, AbstractC1258Mc0.g(this.h, AbstractC0707Gu0.q(this.g, AbstractC0707Gu0.q(this.f, AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "EchoBandConfig(bands=" + this.a + ", overDb=" + this.b + ", bandQuantile=" + this.c + ", bandMarginDb=" + this.d + ", maxBandBarDb=" + this.e + ", quietMaxBands=" + this.f + ", barWarmupFrames=" + this.g + ", lowHz=" + this.h + ", highHz=" + this.i + ", delayMinMs=" + this.j + ", delayMaxMs=" + this.k + ", lockedDilationMs=" + this.l + ", resumeDilationMs=" + this.m + ", resumeWideMs=" + this.n + ", smoothMs=" + this.o + ", priorSlope=" + this.p + ", slopeMin=" + this.q + ", slopeMax=" + this.r + ", levelSlopeMin=" + this.s + ", levelSlopeMax=" + this.t + ", slopePriorFrames=" + this.u + ", priorGainDb=" + this.v + ", priorRefDb=" + this.w + ", memoryFrames=" + this.x + ", fastAdaptFrames=" + this.y + ", calibratingFrames=" + this.z + ", restoredCalibratingFrames=" + this.A + ", soloMaxBands=" + this.B + ", loudDb=" + this.C + ", tailDecayDbPer10ms=" + this.D + ", tailStartDb=" + this.E + ", pauseLatencyMs=" + this.F + ", pauseExpiryMs=" + this.G + ", continuityMs=" + this.H + ")";
    }
}
