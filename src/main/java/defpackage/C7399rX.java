package defpackage;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: rX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7399rX implements InterfaceC8557vq0, InterfaceC8825wq0 {
    public final LM1 a;
    public final Context b;
    public final LM1 c;
    public final Set d;
    public final Executor e;

    public C7399rX(Context context, String str, Set set, LM1 lm1, Executor executor) {
        this.a = new HN(1, context, str);
        this.d = set;
        this.e = executor;
        this.c = lm1;
        this.b = context;
    }

    public final C8795wi3 a() {
        if (!WI2.a(this.b)) {
            return W83.k("");
        }
        return W83.f(this.e, new CallableC7132qX(this, 1));
    }

    public final void b() {
        if (this.d.size() <= 0) {
            W83.k(null);
        } else if (!WI2.a(this.b)) {
            W83.k(null);
        } else {
            W83.f(this.e, new CallableC7132qX(this, 0));
        }
    }
}
