package defpackage;

/* JADX INFO: renamed from: Pf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1581Pf extends AbstractC1789Rf {
    public final String a;

    public C1581Pf(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1581Pf) && AbstractC2894ag3.b(this.a, ((C1581Pf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotSent(app="), this.a, ")");
    }
}
