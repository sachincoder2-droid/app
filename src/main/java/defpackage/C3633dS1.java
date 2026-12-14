package defpackage;

/* JADX INFO: renamed from: dS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3633dS1 extends AbstractC5506kS1 {
    public final String a;

    public C3633dS1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3633dS1) && AbstractC2894ag3.b(this.a, ((C3633dS1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotConfigured(why="), this.a, ")");
    }
}
