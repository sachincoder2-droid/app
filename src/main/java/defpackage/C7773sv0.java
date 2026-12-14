package defpackage;

/* JADX INFO: renamed from: sv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7773sv0 {
    public final EnumC8041tv0 a;
    public final String b;
    public final int c;
    public final String d;
    public final Float e;
    public final boolean f;

    public C7773sv0(EnumC8041tv0 enumC8041tv0, String str, int i, String str2, Float f, boolean z) {
        this.a = enumC8041tv0;
        this.b = str;
        this.c = i;
        this.d = str2;
        this.e = f;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7773sv0)) {
            return false;
        }
        C7773sv0 c7773sv0 = (C7773sv0) obj;
        return this.a == c7773sv0.a && AbstractC2894ag3.b(this.b, c7773sv0.b) && this.c == c7773sv0.c && AbstractC2894ag3.b(this.d, c7773sv0.d) && AbstractC2894ag3.b(this.e, c7773sv0.e) && this.f == c7773sv0.f;
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC0707Gu0.j(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31);
        Float f = this.e;
        return Boolean.hashCode(this.f) + ((iD + (f == null ? 0 : f.hashCode())) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Row(state=");
        sb.append(this.a);
        sb.append(", line=");
        sb.append(this.b);
        sb.append(", action=");
        switch (this.c) {
            case 1:
                str = "NONE";
                break;
            case 2:
                str = "DOWNLOAD";
                break;
            case 3:
                str = "CANCEL";
                break;
            case 4:
                str = "RESUME";
                break;
            case 5:
                str = "REPAIR";
                break;
            case 6:
                str = "RETRY_DOWNLOAD";
                break;
            case 7:
                str = "CHECK";
                break;
            case 8:
                str = "CHECK_AGAIN";
                break;
            case 9:
                str = "PRO_MAX";
                break;
            case 10:
                str = "ASK_AGAIN";
                break;
            case 11:
                str = "RENEW_PLAN";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", button=");
        sb.append(this.d);
        sb.append(", progress=");
        sb.append(this.e);
        sb.append(", late=");
        return PU1.e(sb, this.f, ")");
    }

    public /* synthetic */ C7773sv0(EnumC8041tv0 enumC8041tv0, String str, int i, String str2, Float f, boolean z, int i2) {
        this(enumC8041tv0, str, i, str2, (i2 & 16) != 0 ? null : f, (i2 & 32) != 0 ? false : z);
    }
}
