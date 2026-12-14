package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: rp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC7481rp0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ CallableC7481rp0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                ((Runnable) this.b).run();
                return null;
            case 1:
                C3682dd3 c3682dd3 = (C3682dd3) this.b;
                c3682dd3.getClass();
                return C6821pM0.c.a(c3682dd3.g);
            case 2:
                Ag3 ag3 = (Ag3) this.b;
                ag3.getClass();
                return C6821pM0.c.a(ag3.a);
            default:
                Ei3 ei3 = (Ei3) this.b;
                ei3.getClass();
                return C6821pM0.c.a(ei3.g);
        }
    }
}
