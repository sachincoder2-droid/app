package defpackage;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: n80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6227n80 implements Enumeration {
    public final Enumeration a;

    public C6227n80(C6495o80 c6495o80) {
        this.a = Collections.enumeration(c6495o80.a);
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.a.hasMoreElements();
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        return new HashMap((Map) this.a.nextElement());
    }
}
