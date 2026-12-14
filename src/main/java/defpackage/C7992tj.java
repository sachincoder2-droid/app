package defpackage;

/* JADX INFO: renamed from: tj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7992tj extends AbstractC8528vj {
    public final String a;
    public final String b;

    public C7992tj(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7992tj)) {
            return false;
        }
        C7992tj c7992tj = (C7992tj) obj;
        return AbstractC2894ag3.b(this.a, c7992tj.a) && AbstractC2894ag3.b(this.b, c7992tj.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Supported(geminiMime=");
        sb.append(this.a);
        sb.append(", label=");
        return NK.h(sb, this.b, ")");
    }
}
