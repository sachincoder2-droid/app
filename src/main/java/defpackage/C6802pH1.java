package defpackage;

/* JADX INFO: renamed from: pH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6802pH1 extends AbstractC3944ec3 {
    public final String a;

    public C6802pH1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6802pH1) && AbstractC2894ag3.b(this.a, ((C6802pH1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("FriendRemoved(id="), this.a, ")");
    }
}
