package defpackage;

import java.util.List;

/* JADX INFO: renamed from: i9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4893i9 {
    public final String a;
    public final String b;
    public final List c;

    public C4893i9(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4893i9)) {
            return false;
        }
        C4893i9 c4893i9 = (C4893i9) obj;
        return AbstractC2894ag3.b(this.a, c4893i9.a) && AbstractC2894ag3.b(this.b, c4893i9.b) && AbstractC2894ag3.b(this.c, c4893i9.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnalysisFinding(angle=");
        sb.append(this.a);
        sb.append(", summary=");
        sb.append(this.b);
        sb.append(", sources=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
