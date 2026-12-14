package defpackage;

/* JADX INFO: renamed from: Gs1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0700Gs1 implements InterfaceC0804Hs1 {
    public final int a;
    public final String b;

    public C0700Gs1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0700Gs1)) {
            return false;
        }
        C0700Gs1 c0700Gs1 = (C0700Gs1) obj;
        return this.a == c0700Gs1.a && AbstractC2894ag3.b(this.b, c0700Gs1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Failed(why=");
        int i = this.a;
        if (i == 1) {
            str = "NOT_WHOLE";
        } else if (i == 2) {
            str = "NO_SPACE";
        } else if (i == 3) {
            str = "UNREADABLE";
        } else if (i != 4) {
            str = i != 5 ? "null" : "IO";
        } else {
            str = "CHANGED";
        }
        sb.append(str);
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}
