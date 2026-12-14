package defpackage;

import android.util.LruCache;

/* JADX INFO: renamed from: xH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8943xH extends LruCache {
    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        C6613ob c6613ob = ((C8675wH) obj2).a;
        return c6613ob.a.getHeight() * c6613ob.a.getWidth() * 4;
    }
}
