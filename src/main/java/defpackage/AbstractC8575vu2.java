package defpackage;

/* JADX INFO: renamed from: vu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8575vu2 {
    public final boolean a() {
        return (this instanceof C7771su2) || (this instanceof C8307uu2) || (this instanceof C8039tu2);
    }

    public final String b() {
        if (equals(C7236qu2.a)) {
            return "idle";
        }
        if (this instanceof C7503ru2) {
            return "offered";
        }
        if (this instanceof C7771su2) {
            return "preparing";
        }
        if (this instanceof C8307uu2) {
            return "waiting_sender";
        }
        if (this instanceof C8039tu2) {
            return "receiving";
        }
        if (this instanceof C6700ou2) {
            return "done";
        }
        if (this instanceof C6968pu2) {
            return "failed";
        }
        throw new C6288nN();
    }

    public final boolean c() {
        return (this instanceof C6700ou2) || (this instanceof C6968pu2);
    }
}
