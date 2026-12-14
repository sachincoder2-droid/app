package defpackage;

/* JADX INFO: renamed from: Kf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1062Kf extends AbstractC1789Rf {
    public final String a;

    public C1062Kf(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1062Kf) && AbstractC2894ag3.b(this.a, ((C1062Kf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NoAccessibility(app="), this.a, ")");
    }
}
