package defpackage;

/* JADX INFO: renamed from: Qf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1685Qf extends AbstractC1789Rf {
    public final String a;

    public C1685Qf(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1685Qf) && AbstractC2894ag3.b(this.a, ((C1685Qf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Sent(app="), this.a, ")");
    }
}
