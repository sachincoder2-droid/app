package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class C52 extends Z {
    public final boolean j(Object obj) {
        if (obj == null) {
            obj = Z.U;
        }
        if (!Z.T.c(this, null, obj)) {
            return false;
        }
        Z.c(this);
        return true;
    }

    public final boolean k(Throwable th) {
        if (!Z.T.c(this, null, new T(th))) {
            return false;
        }
        Z.c(this);
        return true;
    }

    public final boolean l(InterfaceFutureC7364rO0 interfaceFutureC7364rO0) {
        T t;
        interfaceFutureC7364rO0.getClass();
        Object obj = this.O;
        if (obj == null) {
            if (interfaceFutureC7364rO0.isDone()) {
                if (!Z.T.c(this, null, Z.f(interfaceFutureC7364rO0))) {
                    return false;
                }
                Z.c(this);
            } else {
                W w = new W(this, interfaceFutureC7364rO0);
                if (Z.T.c(this, null, w)) {
                    try {
                        interfaceFutureC7364rO0.a(w, EnumC3242c00.O);
                    } catch (Throwable th) {
                        try {
                            t = new T(th);
                        } catch (Throwable unused) {
                            t = T.b;
                        }
                        Z.T.c(this, w, t);
                    }
                } else {
                    obj = this.O;
                }
            }
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        interfaceFutureC7364rO0.cancel(((Q) obj).a);
        return false;
    }
}
