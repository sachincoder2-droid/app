package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: sl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7733sl0 {
    public static final Set e = B52.i("find_tool", "run_tool", "get_current_time", "go_to_sleep");
    public int a;
    public long b;
    public boolean c;
    public Boolean d;

    public final synchronized C8001tl0 a(long j, boolean z, boolean z2) {
        long j2 = this.b;
        boolean zB = AbstractC2894ag3.b(this.d, Boolean.TRUE);
        this.b = 0L;
        this.c = false;
        this.d = null;
        if (j2 == 0) {
            return null;
        }
        if ((!z || z2) && !zB) {
            return null;
        }
        return new C8001tl0(AbstractC9316yf3.j(j - j2, 0L, 900000L), zB);
    }

    public final synchronized void b(long j) {
        try {
            if (this.b == 0) {
                this.b = AbstractC9316yf3.c(j, 1L);
                this.a++;
                this.c = false;
                this.d = null;
            } else if (!this.c) {
                this.b = AbstractC9316yf3.c(j, 1L);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(int i, String str, boolean z, boolean z2) {
        if (this.b != 0 && i == this.a) {
            this.c = true;
            if (e.contains(str)) {
                return;
            }
            this.d = Boolean.valueOf(z && !z2);
        }
    }
}
