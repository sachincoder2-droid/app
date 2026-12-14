package defpackage;

/* JADX INFO: renamed from: bu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3219bu1 {
    public final String a;
    public final String b;

    public C3219bu1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3219bu1)) {
            return false;
        }
        C3219bu1 c3219bu1 = (C3219bu1) obj;
        return AbstractC2894ag3.b(this.a, c3219bu1.a) && AbstractC2894ag3.b(this.b, c3219bu1.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Event(audio=");
        sb.append(this.a);
        sb.append(", error=");
        return NK.h(sb, this.b, ")");
    }
}
