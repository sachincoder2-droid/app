package defpackage;

/* JADX INFO: renamed from: Tj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2016Tj2 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final float e;

    public C2016Tj2(long j, boolean z, boolean z2, String str, float f) {
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = str;
        this.e = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2016Tj2)) {
            return false;
        }
        C2016Tj2 c2016Tj2 = (C2016Tj2) obj;
        return this.a == c2016Tj2.a && this.b == c2016Tj2.b && this.c == c2016Tj2.c && AbstractC2894ag3.b(this.d, c2016Tj2.d) && Float.compare(this.e, c2016Tj2.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC7055qD2.i(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), this.d, 31);
    }

    public final String toString() {
        return "SpeakerVerdict(hash=" + this.a + ", isOwner=" + this.b + ", known=" + this.c + ", name=" + this.d + ", similarity=" + this.e + ")";
    }
}
