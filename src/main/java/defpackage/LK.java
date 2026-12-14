package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class LK {
    public final List a;
    public final List b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final YJ g;
    public final String h;

    public LK(List list, List list2, String str, String str2, int i, String str3, YJ yj, String str4) {
        this.a = list;
        this.b = list2;
        this.c = str;
        this.d = str2;
        this.e = i;
        this.f = str3;
        this.g = yj;
        this.h = str4;
    }

    public static LK a(LK lk, ArrayList arrayList, ArrayList arrayList2, String str, String str2, int i, String str3, YJ yj, String str4, int i2) {
        List list = (i2 & 1) != 0 ? lk.a : arrayList;
        List list2 = (i2 & 2) != 0 ? lk.b : arrayList2;
        String str5 = (i2 & 4) != 0 ? lk.c : str;
        String str6 = (i2 & 8) != 0 ? lk.d : str2;
        int i3 = (i2 & 16) != 0 ? lk.e : i;
        String str7 = (i2 & 32) != 0 ? lk.f : str3;
        YJ yj2 = (i2 & 64) != 0 ? lk.g : yj;
        String str8 = (i2 & 128) != 0 ? lk.h : str4;
        lk.getClass();
        return new LK(list, list2, str5, str6, i3, str7, yj2, str8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LK)) {
            return false;
        }
        LK lk = (LK) obj;
        return AbstractC2894ag3.b(this.a, lk.a) && AbstractC2894ag3.b(this.b, lk.b) && AbstractC2894ag3.b(this.c, lk.c) && AbstractC2894ag3.b(this.d, lk.d) && this.e == lk.e && AbstractC2894ag3.b(this.f, lk.f) && AbstractC2894ag3.b(this.g, lk.g) && AbstractC2894ag3.b(this.h, lk.h);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC0707Gu0.q(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31), 31), this.f, 31);
        YJ yj = this.g;
        return this.h.hashCode() + ((iD + (yj == null ? 0 : yj.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(notes=");
        sb.append(this.a);
        sb.append(", events=");
        sb.append(this.b);
        sb.append(", resumeHint=");
        sb.append(this.c);
        sb.append(", lastRequest=");
        sb.append(this.d);
        sb.append(", runs=");
        sb.append(this.e);
        sb.append(", pendingAsk=");
        sb.append(this.f);
        sb.append(", plan=");
        sb.append(this.g);
        sb.append(", stoppedBy=");
        return NK.h(sb, this.h, ")");
    }
}
