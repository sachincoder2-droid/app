package defpackage;

/* JADX INFO: renamed from: je1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5290je1 extends AbstractC6731p13 {
    public final String b;
    public final boolean c;
    public final String d;

    public C5290je1(String str, String str2, boolean z) {
        this.b = str;
        this.c = z;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5290je1)) {
            return false;
        }
        C5290je1 c5290je1 = (C5290je1) obj;
        return AbstractC2894ag3.b(this.b, c5290je1.b) && this.c == c5290je1.c && AbstractC2894ag3.b(this.d, c5290je1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC7055qD2.i(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Blocked(reason=");
        sb.append(this.b);
        sb.append(", credential=");
        sb.append(this.c);
        sb.append(", code=");
        return NK.h(sb, this.d, ")");
    }

    public /* synthetic */ C5290je1(String str, boolean z) {
        this(str, "", z);
    }
}
