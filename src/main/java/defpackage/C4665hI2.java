package defpackage;

/* JADX INFO: renamed from: hI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4665hI2 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final long g;

    public C4665hI2(int i, String str, String str2, String str3, String str4, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = jCurrentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4665hI2)) {
            return false;
        }
        C4665hI2 c4665hI2 = (C4665hI2) obj;
        return this.a == c4665hI2.a && AbstractC2894ag3.b(this.b, c4665hI2.b) && AbstractC2894ag3.b(this.c, c4665hI2.c) && AbstractC2894ag3.b(this.d, c4665hI2.d) && AbstractC2894ag3.b(this.e, c4665hI2.e) && this.f == c4665hI2.f && this.g == c4665hI2.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdateInfo(versionCode=");
        sb.append(this.a);
        sb.append(", versionName=");
        sb.append(this.b);
        sb.append(", releaseNotes=");
        sb.append(this.c);
        sb.append(", apkUrl=");
        sb.append(this.d);
        sb.append(", apkSha256=");
        sb.append(this.e);
        sb.append(", mandatory=");
        sb.append(this.f);
        sb.append(", fetchedAt=");
        return AbstractC3708dj.i(this.g, ")", sb);
    }
}
