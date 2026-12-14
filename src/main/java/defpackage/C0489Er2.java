package defpackage;

/* JADX INFO: renamed from: Er2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0489Er2 {
    public final float a;
    public final float b;
    public final float c;

    public C0489Er2(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0489Er2)) {
            return false;
        }
        C0489Er2 c0489Er2 = (C0489Er2) obj;
        return K10.a(this.a, c0489Er2.a) && K10.a(this.b, c0489Er2.b) && K10.a(this.c, c0489Er2.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabPosition(left=");
        float f = this.a;
        sb.append((Object) K10.b(f));
        sb.append(", right=");
        float f2 = this.b;
        sb.append((Object) K10.b(f + f2));
        sb.append(", width=");
        sb.append((Object) K10.b(f2));
        sb.append(", contentWidth=");
        sb.append((Object) K10.b(this.c));
        sb.append(')');
        return sb.toString();
    }
}
