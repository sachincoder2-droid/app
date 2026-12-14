package defpackage;

/* JADX INFO: renamed from: Gq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0692Gq1 extends W73 {
    public final String a;

    public C0692Gq1(String str) {
        this.a = str;
    }

    @Override // defpackage.W73
    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0692Gq1) && AbstractC2894ag3.b(this.a, ((C0692Gq1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Rewritten(text="), this.a, ")");
    }
}
