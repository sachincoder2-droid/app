package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NR2 {
    public final String a;
    public final String b;
    public final String c;
    public final C6986pz0 d;

    public NR2(String str, String str2, String str3, C6986pz0 c6986pz0) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = c6986pz0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NR2)) {
            return false;
        }
        NR2 nr2 = (NR2) obj;
        return AbstractC2894ag3.b(this.a, nr2.a) && AbstractC2894ag3.b(this.b, nr2.b) && AbstractC2894ag3.b(this.c, nr2.c) && AbstractC2894ag3.b(this.d, nr2.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return this.d.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "WeatherInfo(temp=" + this.a + ", condition=" + this.b + ", humidity=" + this.c + ", icon=" + this.d + ")";
    }
}
