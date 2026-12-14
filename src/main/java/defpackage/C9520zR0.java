package defpackage;

/* JADX INFO: renamed from: zR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9520zR0 extends DR0 {
    public final String a;

    public C9520zR0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9520zR0) && AbstractC2894ag3.b(this.a, ((C9520zR0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Missed(detail="), this.a, ")");
    }
}
