package defpackage;

/* JADX INFO: renamed from: l90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5696l90 {
    public final EnumC5964m90 a;
    public final String b;
    public final String c;
    public final long d;

    public C5696l90(EnumC5964m90 enumC5964m90, String str, String str2, long j) {
        this.a = enumC5964m90;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5696l90)) {
            return false;
        }
        C5696l90 c5696l90 = (C5696l90) obj;
        return this.a == c5696l90.a && AbstractC2894ag3.b(this.b, c5696l90.b) && AbstractC2894ag3.b(this.c, c5696l90.c) && this.d == c5696l90.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ended(outcome=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", role=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
