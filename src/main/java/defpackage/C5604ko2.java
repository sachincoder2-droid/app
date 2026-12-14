package defpackage;

/* JADX INFO: renamed from: ko2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5604ko2 {
    public final int a;
    public final String b;

    public /* synthetic */ C5604ko2(int i) {
        this(i, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5604ko2)) {
            return false;
        }
        C5604ko2 c5604ko2 = (C5604ko2) obj;
        return this.a == c5604ko2.a && AbstractC2894ag3.b(this.b, c5604ko2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(verdict=");
        sb.append(AbstractC2868ab2.i(this.a));
        sb.append(", evidence=");
        return NK.h(sb, this.b, ")");
    }

    public C5604ko2(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
