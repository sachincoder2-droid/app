package defpackage;

/* JADX INFO: renamed from: Ii2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0869Ii2 {
    public final boolean a;
    public final String b;
    public final String c;

    public /* synthetic */ C0869Ii2(String str) {
        this(str, null, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0869Ii2)) {
            return false;
        }
        C0869Ii2 c0869Ii2 = (C0869Ii2) obj;
        return this.a == c0869Ii2.a && AbstractC2894ag3.b(this.b, c0869Ii2.b) && AbstractC2894ag3.b(this.c, c0869Ii2.c);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SosResult(ok=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", reason=");
        return NK.h(sb, this.c, ")");
    }

    public C0869Ii2(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }
}
