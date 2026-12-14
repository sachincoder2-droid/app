package defpackage;

/* JADX INFO: renamed from: Mq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1315Mq1 implements InterfaceC2043Tq1 {
    public final String a;

    public C1315Mq1(String str) {
        this.a = str;
    }

    @Override // defpackage.InterfaceC2043Tq1
    public final C7095qN2 a() {
        return Y73.e(this);
    }

    @Override // defpackage.InterfaceC2043Tq1
    public final String b() {
        return Y73.c(this);
    }

    @Override // defpackage.InterfaceC2043Tq1
    public final String c() {
        return Y73.b(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1315Mq1) && AbstractC2894ag3.b(this.a, ((C1315Mq1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("EngineFailed(detail="), this.a, ")");
    }
}
