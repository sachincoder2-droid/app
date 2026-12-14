package androidx.work.impl;

import defpackage.AW2;
import defpackage.C0991Jn0;
import defpackage.C2659Zo1;
import defpackage.C6956pr2;
import defpackage.C7131qW2;
import defpackage.C7398rW2;
import defpackage.C8247ug1;
import defpackage.C8819wo2;
import defpackage.C9274yW2;
import defpackage.DD0;
import defpackage.InterfaceC1828Ro2;
import defpackage.NY;
import defpackage.QW;
import defpackage.UN1;
import defpackage.YJ1;
import defpackage.YV2;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile C9274yW2 k;
    public volatile NY l;
    public volatile AW2 m;
    public volatile C6956pr2 n;
    public volatile C7131qW2 o;
    public volatile C7398rW2 p;
    public volatile YJ1 q;

    @Override // androidx.work.impl.WorkDatabase
    public final DD0 d() {
        return new DD0(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.work.impl.WorkDatabase
    public final InterfaceC1828Ro2 e(QW qw) {
        return qw.c.k(new C8819wo2(qw.a, qw.b, new C0991Jn0(qw, new C2659Zo1(this, 12)), false, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final NY f() {
        NY ny;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            try {
                if (this.l == null) {
                    this.l = new NY(this);
                }
                ny = this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ny;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final List g() {
        return Arrays.asList(new C8247ug1(13, 14, 10), new YV2(0), new C8247ug1(16, 17, 11), new C8247ug1(17, 18, 12), new C8247ug1(18, 19, 13), new YV2(1));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final Set i() {
        return new HashSet();
    }

    @Override // androidx.work.impl.WorkDatabase
    public final Map j() {
        HashMap map = new HashMap();
        map.put(C9274yW2.class, Collections.emptyList());
        map.put(NY.class, Collections.emptyList());
        map.put(AW2.class, Collections.emptyList());
        map.put(C6956pr2.class, Collections.emptyList());
        map.put(C7131qW2.class, Collections.emptyList());
        map.put(C7398rW2.class, Collections.emptyList());
        map.put(YJ1.class, Collections.emptyList());
        map.put(UN1.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final YJ1 m() {
        YJ1 yj1;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new YJ1(this);
                }
                yj1 = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return yj1;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final C6956pr2 q() {
        C6956pr2 c6956pr2;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    this.n = new C6956pr2(this);
                }
                c6956pr2 = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6956pr2;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final C7131qW2 s() {
        C7131qW2 c7131qW2;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            try {
                if (this.o == null) {
                    this.o = new C7131qW2(this);
                }
                c7131qW2 = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c7131qW2;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final C7398rW2 t() {
        C7398rW2 c7398rW2;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            try {
                if (this.p == null) {
                    this.p = new C7398rW2(this);
                }
                c7398rW2 = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c7398rW2;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final C9274yW2 u() {
        C9274yW2 c9274yW2;
        if (this.k != null) {
            return this.k;
        }
        synchronized (this) {
            try {
                if (this.k == null) {
                    this.k = new C9274yW2(this);
                }
                c9274yW2 = this.k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c9274yW2;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final AW2 v() {
        AW2 aw2;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            try {
                if (this.m == null) {
                    this.m = new AW2(this);
                }
                aw2 = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aw2;
    }
}
