package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: gS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4434gS {
    public final C6595oW2 a;
    public final Context b;
    public final Object c = new Object();
    public final LinkedHashSet d = new LinkedHashSet();
    public Object e;

    public AbstractC4434gS(Context context, C6595oW2 c6595oW2) {
        this.a = c6595oW2;
        this.b = context.getApplicationContext();
    }

    public abstract Object a();

    public final void b(Object obj) {
        synchronized (this.c) {
            Object obj2 = this.e;
            if (obj2 == null || !obj2.equals(obj)) {
                this.e = obj;
                this.a.d.execute(new M7(21, AbstractC6552oM.q0(this.d), this));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
