package defpackage;

/* JADX INFO: renamed from: oN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6558oN1 extends AbstractC7094qN1 {
    public final String a;

    public C6558oN1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6558oN1) && AbstractC2894ag3.b(this.a, ((C6558oN1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Shown(label="), this.a, ")");
    }
}
