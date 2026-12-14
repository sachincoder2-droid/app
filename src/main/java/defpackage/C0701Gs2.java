package defpackage;

/* JADX INFO: renamed from: Gs2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0701Gs2 {
    public final float a;
    public final float b;
    public final boolean c;

    public C0701Gs2(float f, float f2, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0701Gs2)) {
            return false;
        }
        C0701Gs2 c0701Gs2 = (C0701Gs2) obj;
        return Float.compare(this.a, c0701Gs2.a) == 0 && Float.compare(this.b, c0701Gs2.b) == 0 && this.c == c0701Gs2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenPoint(x=");
        sb.append(this.a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", inside=");
        return PU1.e(sb, this.c, ")");
    }
}
