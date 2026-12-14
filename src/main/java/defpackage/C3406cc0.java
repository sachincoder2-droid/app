package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: cc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3406cc0 {
    public static final Set d = B52.i("needs_input", "needs_permission", "blocked_by_os", "blocked_by_policy", "ambiguous", "nothing_to_do", "unlicensed");
    public static final List e = AbstractC6820pM.i("CONFIRM_REQUIRED", "DRAFT_READY");
    public final long a = 180000;
    public final HashMap b = new HashMap();
    public long c = Long.MIN_VALUE;

    public static C3139bc0 a(C3406cc0 c3406cc0, long j, String str, long j2) {
        C3139bc0 c3139bc0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (c3406cc0.b) {
            c3406cc0.b(j, jCurrentTimeMillis);
            C2871ac0 c2871ac0 = (C2871ac0) c3406cc0.b.get(str);
            c3139bc0 = null;
            if (c2871ac0 != null) {
                if (c2871ac0.a >= (AbstractC6552oM.B(d, c2871ac0.b) ? 1 : 2)) {
                    if (!c2871ac0.e || j2 <= c2871ac0.f) {
                        c3139bc0 = new C3139bc0(c2871ac0.b, c2871ac0.a, c2871ac0.c);
                    }
                }
            }
        }
        return c3139bc0;
    }

    public final void b(long j, long j2) {
        long j3 = this.c;
        HashMap map = this.b;
        if (j != j3) {
            map.clear();
            this.c = j;
        }
        AbstractC8159uM.v(map.entrySet(), new C3252c20(j2, this, 2), true);
    }
}
