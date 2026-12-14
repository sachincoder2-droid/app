package defpackage;

import java.util.Enumeration;
import java.util.HashMap;

/* JADX INFO: renamed from: m80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5959m80 implements Enumeration {
    public final /* synthetic */ int a;
    public int b;

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        switch (this.a) {
            case 0:
                int i = this.b;
                C8906x80[] c8906x80Arr = C6763p80.c;
                return i < 4;
            default:
                int i2 = this.b;
                C8906x80[] c8906x80Arr2 = C6763p80.c;
                return i2 < 4;
        }
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        switch (this.a) {
            case 0:
                HashMap map = new HashMap();
                for (C8906x80 c8906x80 : C6763p80.d[this.b]) {
                    map.put(c8906x80.b, c8906x80);
                }
                this.b++;
                return map;
            default:
                this.b++;
                return new HashMap();
        }
    }
}
