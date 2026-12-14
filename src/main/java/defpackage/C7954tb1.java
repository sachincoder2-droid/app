package defpackage;

import java.util.List;

/* JADX INFO: renamed from: tb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7954tb1 {
    public final String a;
    public final String b;
    public final List c;
    public final int d;
    public final G03 e;
    public final int f;
    public final String g;
    public final Boolean h;

    public /* synthetic */ C7954tb1(String str, String str2, List list, int i, G03 g03, int i2, String str3, int i3) {
        this(str, str2, list, i, g03, (i3 & 32) != 0 ? 1 : i2, (i3 & 64) != 0 ? null : str3, (Boolean) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7954tb1)) {
            return false;
        }
        C7954tb1 c7954tb1 = (C7954tb1) obj;
        return AbstractC2894ag3.b(this.a, c7954tb1.a) && AbstractC2894ag3.b(this.b, c7954tb1.b) && AbstractC2894ag3.b(this.c, c7954tb1.c) && this.d == c7954tb1.d && AbstractC2894ag3.b(this.e, c7954tb1.e) && this.f == c7954tb1.f && AbstractC2894ag3.b(this.g, c7954tb1.g) && AbstractC2894ag3.b(this.h, c7954tb1.h);
    }

    public final int hashCode() {
        int iJ = AbstractC0707Gu0.j(this.f, (this.e.hashCode() + AbstractC0707Gu0.j(this.d, AbstractC9355yo2.e(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31)) * 31, 31);
        String str = this.g;
        int iHashCode = (iJ + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.h;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Spec(key=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", words=");
        sb.append(this.c);
        sb.append(", kind=");
        int i = this.d;
        if (i == 1) {
            str = "SWITCH";
        } else if (i != 2) {
            str = i != 3 ? "null" : "TEXT";
        } else {
            str = "CHOICE";
        }
        sb.append(str);
        sb.append(", gate=");
        sb.append(this.e);
        sb.append(", applies=");
        int i2 = this.f;
        if (i2 == 1) {
            str2 = "NOW";
        } else if (i2 != 2) {
            str2 = i2 != 3 ? "null" : "NEXT_BOOT";
        } else {
            str2 = "NEXT_SESSION";
        }
        sb.append(str2);
        sb.append(", page=");
        sb.append(this.g);
        sb.append(", loosensGuardianWhen=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public C7954tb1(String str, String str2, List list, int i, G03 g03, int i2, String str3, Boolean bool) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = i;
        this.e = g03;
        this.f = i2;
        this.g = str3;
        this.h = bool;
    }
}
