package defpackage;

/* JADX INFO: renamed from: Wk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2332Wk2 extends AbstractC2644Zk2 {
    public final String a;

    public C2332Wk2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2332Wk2) && AbstractC2894ag3.b(this.a, ((C2332Wk2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Heard(text="), this.a, ")");
    }
}
