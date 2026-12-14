package defpackage;

/* JADX INFO: renamed from: gh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4504gh2 extends V03 {
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public C4504gh2(String str, String str2, String str3, String str4, String str5) {
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4504gh2)) {
            return false;
        }
        C4504gh2 c4504gh2 = (C4504gh2) obj;
        return AbstractC2894ag3.b(this.d, c4504gh2.d) && AbstractC2894ag3.b(this.e, c4504gh2.e) && AbstractC2894ag3.b(this.f, c4504gh2.f) && AbstractC2894ag3.b(this.g, c4504gh2.g) && AbstractC2894ag3.b(this.h, c4504gh2.h);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.d.hashCode() * 31, this.e, 31), this.f, 31), this.g, 31);
        String str = this.h;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Do(action=");
        sb.append(this.d);
        sb.append(", username=");
        sb.append(this.e);
        sb.append(", query=");
        sb.append(this.f);
        sb.append(", text=");
        sb.append(this.g);
        sb.append(", inferred=");
        return NK.h(sb, this.h, ")");
    }

    public /* synthetic */ C4504gh2(int i, String str, String str2, String str3, String str4, String str5) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? null : str5);
    }
}
