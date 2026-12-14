package defpackage;

/* JADX INFO: renamed from: Zj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2640Zj2 {
    public final float a;
    public final float b;
    public final boolean c;

    public C2640Zj2(float f, float f2, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2640Zj2)) {
            return false;
        }
        C2640Zj2 c2640Zj2 = (C2640Zj2) obj;
        return Float.compare(this.a, c2640Zj2.a) == 0 && Float.compare(this.b, c2640Zj2.b) == 0 && this.c == c2640Zj2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Verdict(voicedSeconds=");
        sb.append(this.a);
        sb.append(", voicedFraction=");
        sb.append(this.b);
        sb.append(", modelUsed=");
        return PU1.e(sb, this.c, ")");
    }
}
