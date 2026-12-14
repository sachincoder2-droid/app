package defpackage;

/* JADX INFO: renamed from: qz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7254qz0 {
    public final C6986pz0 a;
    public final int b;

    public C7254qz0(C6986pz0 c6986pz0, int i) {
        this.a = c6986pz0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7254qz0)) {
            return false;
        }
        C7254qz0 c7254qz0 = (C7254qz0) obj;
        return AbstractC2894ag3.b(this.a, c7254qz0.a) && this.b == c7254qz0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageVectorEntry(imageVector=");
        sb.append(this.a);
        sb.append(", configFlags=");
        return AbstractC3708dj.k(sb, this.b, ')');
    }
}
