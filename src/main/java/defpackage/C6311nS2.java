package defpackage;

/* JADX INFO: renamed from: nS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6311nS2 extends AbstractC7382rS2 {
    public final String a;

    public C6311nS2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6311nS2) && AbstractC2894ag3.b(this.a, ((C6311nS2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Blocked(why="), this.a, ")");
    }
}
