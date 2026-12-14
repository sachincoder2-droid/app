package defpackage;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class DW2 {
    public final LS1 a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final Object d = new Object();

    static {
        Ki3.U("WorkTimer");
    }

    public DW2(LS1 ls1) {
        this.a = ls1;
    }

    public final void a(C3382cW2 c3382cW2) {
        synchronized (this.d) {
            try {
                if (((CW2) this.b.remove(c3382cW2)) != null) {
                    Ki3 ki3W = Ki3.w();
                    Objects.toString(c3382cW2);
                    ki3W.getClass();
                    this.c.remove(c3382cW2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
