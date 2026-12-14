package defpackage;

/* JADX INFO: renamed from: q70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7026q70 {
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final String i;
    public final String j;

    public C7026q70(int i, int i2, boolean z, boolean z2, String str, boolean z3, boolean z4, String str2, String str3, String str4) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
        this.e = str;
        this.f = z3;
        this.g = z4;
        this.h = str2;
        this.i = str3;
        this.j = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7026q70)) {
            return false;
        }
        C7026q70 c7026q70 = (C7026q70) obj;
        return this.a == c7026q70.a && this.b == c7026q70.b && this.c == c7026q70.c && this.d == c7026q70.d && AbstractC2894ag3.b(this.e, c7026q70.e) && this.f == c7026q70.f && this.g == c7026q70.g && AbstractC2894ag3.b(this.h, c7026q70.h) && AbstractC2894ag3.b(this.i, c7026q70.i) && AbstractC2894ag3.b(this.j, c7026q70.j);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d), this.e, 31), 31, this.f), 31, this.g);
        String str = this.h;
        int iD = AbstractC9355yo2.d((i + (str == null ? 0 : str.hashCode())) * 31, this.i, 31);
        String str2 = this.j;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EpisodeContext(hourOfDay=");
        sb.append(this.a);
        sb.append(", dayOfWeek=");
        sb.append(this.b);
        sb.append(", isWeekend=");
        sb.append(this.c);
        sb.append(", charging=");
        sb.append(this.d);
        sb.append(", networkType=");
        sb.append(this.e);
        sb.append(", headphonesConnected=");
        sb.append(this.f);
        sb.append(", screenOn=");
        sb.append(this.g);
        sb.append(", foregroundApp=");
        sb.append(this.h);
        sb.append(", regime=");
        sb.append(this.i);
        sb.append(", locationLabel=");
        return NK.h(sb, this.j, ")");
    }
}
