package defpackage;

/* JADX INFO: renamed from: zS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9525zS1 extends AbstractC6642og3 {
    public final String a;

    public C9525zS1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9525zS1) && AbstractC2894ag3.b(this.a, ((C9525zS1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("WorkItOut(said="), this.a, ")");
    }
}
