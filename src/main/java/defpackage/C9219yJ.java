package defpackage;

/* JADX INFO: renamed from: yJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9219yJ {
    public final boolean a;
    public final String b;
    public final String c;

    public C9219yJ(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9219yJ)) {
            return false;
        }
        C9219yJ c9219yJ = (C9219yJ) obj;
        return this.a == c9219yJ.a && AbstractC2894ag3.b(this.b, c9219yJ.b) && AbstractC2894ag3.b(this.c, c9219yJ.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Verdict(mayFinish=");
        sb.append(this.a);
        sb.append(", pushBack=");
        sb.append(this.b);
        sb.append(", caveat=");
        return NK.h(sb, this.c, ")");
    }
}
