package defpackage;

/* JADX INFO: renamed from: mv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6168mv2 {
    public final boolean a() {
        return (this instanceof C5632kv2) || (this instanceof C4026ev2) || (this instanceof C5364jv2);
    }

    public final String b() {
        if (equals(C4830hv2.a)) {
            return "idle";
        }
        if (this instanceof C5096iv2) {
            return "preparing";
        }
        if (this instanceof C5900lv2) {
            return "waiting_tap";
        }
        if (this instanceof C5632kv2) {
            return "waiting_accept";
        }
        if (this instanceof C4026ev2) {
            return "connecting";
        }
        if (this instanceof C5364jv2) {
            return "sending";
        }
        if (this instanceof C4294fv2) {
            return "done";
        }
        if (this instanceof C4562gv2) {
            return "failed";
        }
        throw new C6288nN();
    }

    public final boolean c() {
        return (this instanceof C4294fv2) || (this instanceof C4562gv2);
    }
}
