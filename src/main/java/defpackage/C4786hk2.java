package defpackage;

/* JADX INFO: renamed from: hk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4786hk2 {
    public static final C4786hk2 h = new C4786hk2(0, false, false, false, 0.0f, 0.0f, 0.0f);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final float e;
    public final float f;
    public final float g;

    public C4786hk2(int i, boolean z, boolean z2, boolean z3, float f, float f2, float f3) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = f;
        this.f = f2;
        this.g = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4786hk2)) {
            return false;
        }
        C4786hk2 c4786hk2 = (C4786hk2) obj;
        return this.a == c4786hk2.a && this.b == c4786hk2.b && this.c == c4786hk2.c && this.d == c4786hk2.d && Float.compare(this.e, c4786hk2.e) == 0 && Float.compare(this.f, c4786hk2.f) == 0 && Float.compare(this.g, c4786hk2.g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + AbstractC1258Mc0.g(this.f, AbstractC1258Mc0.g(this.e, AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31);
    }

    public final String toString() {
        return "SpeechSpan(voicedFrames=" + this.a + ", leading=" + this.b + ", single=" + this.c + ", endsVoiced=" + this.d + ", from=" + this.e + ", to=" + this.f + ", longestPause=" + this.g + ")";
    }
}
