package defpackage;

/* JADX INFO: renamed from: dM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3607dM implements InterfaceC3874eM {
    public final String a;

    public C3607dM(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3607dM) && AbstractC2894ag3.b(this.a, ((C3607dM) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unreadable(why="), this.a, ")");
    }
}
