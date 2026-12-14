package defpackage;

/* JADX INFO: renamed from: cj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3440cj {
    public final String a;
    public final int b;

    public C3440cj(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3440cj)) {
            return false;
        }
        C3440cj c3440cj = (C3440cj) obj;
        return AbstractC2894ag3.b(this.a, c3440cj.a) && this.b == c3440cj.b;
    }

    public final int hashCode() {
        String str = this.a;
        return AbstractC0094Ax.C(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "Read(text=" + this.a + ", source=" + AbstractC3708dj.s(this.b) + ")";
    }
}
