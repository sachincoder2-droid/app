package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: Nx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1448Nx2 {
    public final String a;
    public final long b;
    public final String c;

    public C1448Nx2(String str, long j, String str2) {
        this.a = str;
        this.b = j;
        this.c = str2;
    }

    public final ArrayList a() {
        String str = this.c;
        return AbstractC0450Ei.A(new C5911ly1[]{str != null ? new C5911ly1(EnumC1552Ox2.O, str) : null, new C5911ly1(EnumC1552Ox2.P, this.a)});
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1448Nx2)) {
            return false;
        }
        C1448Nx2 c1448Nx2 = (C1448Nx2) obj;
        return AbstractC2894ag3.b(this.a, c1448Nx2.a) && this.b == c1448Nx2.b && AbstractC2894ag3.b(this.c, c1448Nx2.c);
    }

    public final int hashCode() {
        int iB = PU1.b(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Asset(url=");
        sb.append(this.a);
        sb.append(", size=");
        sb.append(this.b);
        sb.append(", apiUrl=");
        return NK.h(sb, this.c, ")");
    }
}
